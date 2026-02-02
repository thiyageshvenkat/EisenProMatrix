package dev.thiyagesh.eisenpro

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform