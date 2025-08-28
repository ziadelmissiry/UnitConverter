package com.example.unitconverter

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
 
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Divider
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.unitconverter.ui.theme.UnitConverterTheme
import com.google.android.gms.fitness.data.Value
import kotlin.math.absoluteValue
import kotlin.math.roundToInt

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Makes system bars transparent; we'll pad content using insets.
        enableEdgeToEdge()

        setContent {
            UnitConverterTheme {
                Scaffold(
                    // Tell Scaffold to respect status/navigation bars.
                    contentWindowInsets = WindowInsets.safeDrawing
                ) { innerPadding ->
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                            .consumeWindowInsets(innerPadding)
                            .imePadding()
                    ) {
                        UnitConverter()
                    }
                }
            }
        }
    }
}

@Composable
fun UnitConverter() {

    var inputValue by remember { mutableStateOf("") }
    var outputValue by remember { mutableStateOf("") }
    var inputUnit by remember { mutableStateOf("Meters") }
    var outputUnit by remember { mutableStateOf("Meters") }
    var iExpand by remember { mutableStateOf(false) }
    var oExpand by remember { mutableStateOf(false) }
    var converstionFactor = remember { mutableStateOf(1.00) }
    var oConverstionFactor = remember { mutableStateOf(1.00) }

fun convertUnits() {
    val inputValueDouble = inputValue.toDoubleOrNull() ?: 0.0
    val result = (inputValueDouble * converstionFactor.value *100.0 / oConverstionFactor.value ).roundToInt()/100.00
    outputValue = result.toString()
}

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Unit Converter",
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.SemiBold
        )

        Spacer(Modifier.height(24.dp))

        ElevatedCard(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                OutlinedTextField(
                    value = inputValue,
                    onValueChange = {
                        if (it.isEmpty() || it.matches(Regex("^\\d*\\.?\\d*") )) {
                            inputValue = it
                            convertUnits()
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Enter value") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                )

                Spacer(Modifier.height(16.dp))

                Row {
                    Box {
                        FilledTonalButton(onClick = { iExpand = true }) {
                            Text(text = inputUnit)
                            Icon(
                                imageVector = Icons.Filled.ArrowDropDown,
                                contentDescription = "Arrow down"
                            )
                        }
                        DropdownMenu(expanded = iExpand, onDismissRequest = { iExpand = false }) {
                            DropdownMenuItem(
                                text = { Text("Centimeters") },
                                onClick = {
                                    inputUnit = "Centimeters"
                                    converstionFactor.value = 0.01
                                    iExpand = false
                                    convertUnits()
                                })

                            DropdownMenuItem(
                                text = { Text("Meters") },
                                onClick = {
                                    inputUnit = "Meters"
                                    converstionFactor.value = 1.0
                                    iExpand = false
                                    convertUnits()
                                })

                            DropdownMenuItem(
                                text = { Text("Feet") },
                                onClick = {
                                    inputUnit = "Feet"
                                    converstionFactor.value = 0.3048
                                    iExpand = false
                                    convertUnits()
                                })

                            DropdownMenuItem(
                                text = { Text("Millimeters") },
                                onClick = {
                                    inputUnit = "Millimeters"
                                    converstionFactor.value = 0.001
                                    iExpand = false
                                    convertUnits()
                                })
                        }
                    }
                    Spacer(modifier = Modifier.width(16.dp))

                    Box {
                        FilledTonalButton(onClick = { oExpand = true }) {
                            Text(text = outputUnit)
                            Icon(
                                imageVector = Icons.Filled.ArrowDropDown,
                                contentDescription = "Arrow down"
                            )
                        }
                        DropdownMenu(expanded = oExpand, onDismissRequest = { oExpand = false }) {
                            DropdownMenuItem(
                                text = { Text("Centimeters") },
                                onClick = {
                                    outputUnit = "Centimeters"
                                    oConverstionFactor.value = 0.01
                                    oExpand = false
                                    convertUnits()
                                })

                            DropdownMenuItem(
                                text = { Text("Meters") },
                                onClick = {
                                    outputUnit = "Meters"
                                    oConverstionFactor.value = 1.00
                                    oExpand = false
                                    convertUnits()
                                })

                            DropdownMenuItem(
                                text = { Text("Feet") },
                                onClick = {
                                    outputUnit = "Feet"
                                    oConverstionFactor.value = 0.3048
                                    oExpand = false
                                    convertUnits()
                                })

                            DropdownMenuItem(
                                text = { Text("Millimeters") },
                                onClick = {
                                    outputUnit = "Millimeters"
                                    oConverstionFactor.value = 0.001
                                    oExpand = false
                                    convertUnits()
                                })
                        }
                    }
                }
            }
        }

        Spacer(Modifier.height(24.dp))

        ElevatedCard(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Result",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(Modifier.height(8.dp))
                Divider()
                Spacer(Modifier.height(12.dp))
                Text(
                    text = "$outputValue $outputUnit",
                    style = MaterialTheme.typography.displayLarge
                )
            }
        }
    }


}


@Preview(showBackground = true)
@Composable
fun UnitConverterPreview() {
    UnitConverterTheme {
        UnitConverter()
    }
}
