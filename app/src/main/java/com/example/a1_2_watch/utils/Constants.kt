package com.example.a1_2_watch.utils

import com.example.a1_2_watch.BuildConfig

/**
 * Constants used in the application for the API keys and base URLs for the TMBD API, and
 * Kitsu.
 */
object Constants {
    // The API key for authentication requests to the TMBD API, set at build time (see app/build.gradle.kts).
    const val API_KEY = BuildConfig.TMDB_API_KEY
    // The Base URL for the TMBD API requests.
    const val TMDB_URL= "https://api.themoviedb.org/3/"
    // The Base URL for fetching images from the Kitsu API.
    const val IMAGE_URL = "https://image.tmdb.org/t/p/original"
    // The Base URL for Kitsu API requests.
    const val KITSU_URL = "https://kitsu.io/api/edge/"
}