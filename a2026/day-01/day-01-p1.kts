val solution = generateSequence(::readlnOrNull)
    .groupingBy { it }.eachCount()
    .map { it.toPair() }
    .sortedBy { -it.second }
    .take(3)
    .fold(1) { acc, item ->
        acc * item.first.toInt()
    }

println(solution)