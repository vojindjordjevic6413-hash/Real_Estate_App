package com.example.real_estate_app.feature.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.real_estate_app.R
import com.example.real_estate_app.ui.components.TopBar

@Composable
fun ProfileScreen(navController: NavController){
    LazyColumn(modifier = Modifier
        .fillMaxSize()
        .background(colorResource(R.color.lightGrey)),
        contentPadding = PaddingValues(bottom = 100.dp)
    ){
        item { TopBar { navController.navigateUp() } }
    }
}

@Preview(showBackground = true)
@Composable
fun ProfileScreenPreview() {
}