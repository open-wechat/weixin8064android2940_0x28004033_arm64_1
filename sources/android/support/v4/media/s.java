package android.support.v4.media;

import android.media.Rating;

/* loaded from: classes11.dex */
public abstract class s {
    public static float a(Rating rating) {
        return rating.getPercentRating();
    }

    public static int b(Rating rating) {
        return rating.getRatingStyle();
    }

    public static float c(Rating rating) {
        return rating.getStarRating();
    }

    public static boolean d(Rating rating) {
        return rating.hasHeart();
    }

    public static boolean e(Rating rating) {
        return rating.isRated();
    }

    public static boolean f(Rating rating) {
        return rating.isThumbUp();
    }

    public static Rating g(boolean z16) {
        return Rating.newHeartRating(z16);
    }

    public static Rating h(float f16) {
        return Rating.newPercentageRating(f16);
    }

    public static Rating i(int i16, float f16) {
        return Rating.newStarRating(i16, f16);
    }

    public static Rating j(boolean z16) {
        return Rating.newThumbRating(z16);
    }

    public static Rating k(int i16) {
        return Rating.newUnratedRating(i16);
    }
}
