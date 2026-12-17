public class GameAnalyzer {
    private Game[] games;

    /**
     * Constructs a GameAnalyzer by converting the parallel arrays in KaggleGameData
     * into a single 1D array of Game objects.
     */
    //@ jacob liu
    public GameAnalyzer() {
        // TODO: Instantiate the games array using KaggleGameData.TITLES.length
        // TODO: Loop through the parallel arrays and populate each index with a new Game object
        games = new Game[KaggleGameData.TITLES.length];
        for (int i = 0; i < games.length; i++) {
            games[i] = new Game
            (
                KaggleGameData.TITLES[i],
                KaggleGameData.PUBLISHERS[i],
                KaggleGameData.GENRES[i],
                KaggleGameData.RELEASE_YEARS[i],
                KaggleGameData.GLOBAL_SALES_MILLIONS[i],
                KaggleGameData.CRITIC_SCORES[i]
            );
        }
    }   

    /**
     * Returns the Game with the SECOND highest global sales in the dataset.
     */
    public Game getSecondHighestSales() {
    Game highest = null;
    Game secondHighest = null;

    for (int i = 0; i < games.length; i++) {
        if (games[i] != null) {
            if (highest == null || games[i].getGlobalSales() > highest.getGlobalSales()) {
                secondHighest = highest;
                highest = games[i];
            } else if (secondHighest == null
                    || games[i].getGlobalSales() > secondHighest.getGlobalSales()) {
                secondHighest = games[i];
            }
        }
        return secondHighest;
    }

    /**
     * Counts how many games contain the given keyword in their genre (case-insensitive).
     * Example: keyword "rpg" should match "RPG" and "Action RPG".
     */
    public int countByGenreKeyword(String keyword) {
        int count = 0;
        for (int i = 0; i < games.length; i++) {
            if (games[i].getGenre().indexOf(keyword) != -1) {
                count++;
            }
        }
    }
    return count;
}

    /**
     * Calculates the average critic score for games released in a given decade
     * (e.g., decade = 2010 covers years 2010 through 2019 inclusive).
     * Returns 0.0 if no games were released in that decade.
     */
 public double getAverageScoreByDecade(int decadeStart) {
    double totalScore = 0.0;
    int count = 0;

    for (int i = 0; i < games.length; i++) {
        if (games[i] != null) {
            int year = games[i].getReleaseYear();
            if (year >= decadeStart && year < decadeStart + 10) {
                totalScore += games[i].getCriticScore();
                count++;
            }
        }
    }

    if (count == 0) {
        return 0.0;
    }
    return totalScore / count;
}

    // =========================================================================
    // TODO: STUDENT ANALYTICAL METHODS (Write from scratch below)
    // =========================================================================

    /**
     * Returns a new, exact-sized Game[] of all games with globalSales >= minSales
     * AND criticScore >= minCriticScore.
     */
    public Game[] filterBlockbusters(double minSales, double minCriticScore) {
        // TODO: Implement using a two-pass 1D array pattern (count first, then allocate & fill)
        return new Game[0];
    }

    /**
     * Returns the publisher name with the highest average critic score across all their games.
     */
    public String findMostConsistentPublisher() {
        // TODO: Implement using nested loops over the 1D games array
        return "";
    }

    // TODO: Add your Team Choice analytical method here!
}