package com.temorshah.vpn

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF071426)
private val CardBlue = Color(0xFF10243D)
private val Blue = Color(0xFF168BFF)
private val Gold = Color(0xFFFFC857)
private val White = Color(0xFFF4F7FC)
private val Muted = Color(0xFF9AAEC5)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TemorshahApp()
        }
    }
}

@Composable
fun TemorshahApp() {
    var selectedServer by remember { mutableStateOf("Afghanistan") }
    var connected by remember { mutableStateOf(false) }

    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Navy
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(22.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(30.dp))

                Text(
                    text = "TEMORSHAH",
                    color = Gold,
                    fontSize = 27.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "VPN",
                    color = Blue,
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(38.dp))

                Text(
                    text = "Secure Connection",
                    color = White,
                    fontSize = 21.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = if (connected) "Connected" else "Not connected",
                    color = if (connected) Blue else Gold,
                    fontSize = 16.sp
                )

                Spacer(modifier = Modifier.height(35.dp))

                Box(
                    modifier = Modifier
                        .size(170.dp)
                        .border(3.dp, Blue, RoundedCornerShape(100.dp))
                        .background(CardBlue, RoundedCornerShape(100.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "VPN",
                        color = Gold,
                        fontSize = 36.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(35.dp))

                Text(
                    text = "Select Server",
                    color = White,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(12.dp))

                listOf("Afghanistan", "Germany", "Netherlands").forEach { server ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 5.dp)
                            .background(CardBlue, RoundedCornerShape(12.dp))
                            .padding(15.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = selectedServer == server,
                            onClick = { selectedServer = server },
                            colors = RadioButtonDefaults.colors(
                                selectedColor = Blue,
                                unselectedColor = Muted
                            )
                        )
                        Text(
                            text = server,
                            color = White,
                            fontSize = 16.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(22.dp))

                Button(
                    onClick = { connected = false },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Blue
                    ),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text(
                        text = "VPN ENGINE NOT CONFIGURED",
                        color = White,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.weight(1f))

                Text(
                    text = "Developed by Temorshah Ansari",
                    color = Muted,
                    fontSize = 12.sp
                )

                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}
