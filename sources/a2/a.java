package a2;

import android.graphics.BlendMode;
import android.graphics.PorterDuff;

/* loaded from: classes12.dex */
public abstract class a {
    public static final BlendMode a(int i16) {
        if (i16 == 0) {
            return BlendMode.CLEAR;
        }
        if (i16 == 1) {
            return BlendMode.SRC;
        }
        if (i16 == 2) {
            return BlendMode.DST;
        }
        if (i16 == 3) {
            return BlendMode.SRC_OVER;
        }
        if (i16 == 4) {
            return BlendMode.DST_OVER;
        }
        if (i16 == 5) {
            return BlendMode.SRC_IN;
        }
        if (i16 == 6) {
            return BlendMode.DST_IN;
        }
        if (i16 == 7) {
            return BlendMode.SRC_OUT;
        }
        if (i16 == 8) {
            return BlendMode.DST_OUT;
        }
        if (i16 == 9) {
            return BlendMode.SRC_ATOP;
        }
        if (i16 == 10) {
            return BlendMode.DST_ATOP;
        }
        if (i16 == 11) {
            return BlendMode.XOR;
        }
        if (i16 == 12) {
            return BlendMode.PLUS;
        }
        if (i16 == 13) {
            return BlendMode.MODULATE;
        }
        if (i16 == 14) {
            return BlendMode.SCREEN;
        }
        if (i16 == 15) {
            return BlendMode.OVERLAY;
        }
        if (i16 == 16) {
            return BlendMode.DARKEN;
        }
        if (i16 == 17) {
            return BlendMode.LIGHTEN;
        }
        if (i16 == 18) {
            return BlendMode.COLOR_DODGE;
        }
        if (i16 == 19) {
            return BlendMode.COLOR_BURN;
        }
        if (i16 == 20) {
            return BlendMode.HARD_LIGHT;
        }
        if (i16 == 21) {
            return BlendMode.SOFT_LIGHT;
        }
        if (i16 == 22) {
            return BlendMode.DIFFERENCE;
        }
        if (i16 == 23) {
            return BlendMode.EXCLUSION;
        }
        if (i16 == 24) {
            return BlendMode.MULTIPLY;
        }
        if (i16 == 25) {
            return BlendMode.HUE;
        }
        if (i16 == 26) {
            return BlendMode.SATURATION;
        }
        if (i16 == 27) {
            return BlendMode.COLOR;
        }
        return i16 == 28 ? BlendMode.LUMINOSITY : BlendMode.SRC_OVER;
    }

    public static final PorterDuff.Mode b(int i16) {
        if (i16 == 0) {
            return PorterDuff.Mode.CLEAR;
        }
        if (i16 == 1) {
            return PorterDuff.Mode.SRC;
        }
        if (i16 == 2) {
            return PorterDuff.Mode.DST;
        }
        if (i16 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i16 == 4) {
            return PorterDuff.Mode.DST_OVER;
        }
        if (i16 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i16 == 6) {
            return PorterDuff.Mode.DST_IN;
        }
        if (i16 == 7) {
            return PorterDuff.Mode.SRC_OUT;
        }
        if (i16 == 8) {
            return PorterDuff.Mode.DST_OUT;
        }
        if (i16 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        if (i16 == 10) {
            return PorterDuff.Mode.DST_ATOP;
        }
        if (i16 == 11) {
            return PorterDuff.Mode.XOR;
        }
        if (i16 == 12) {
            return PorterDuff.Mode.ADD;
        }
        if (i16 == 14) {
            return PorterDuff.Mode.SCREEN;
        }
        if (i16 == 15) {
            return PorterDuff.Mode.OVERLAY;
        }
        if (i16 == 16) {
            return PorterDuff.Mode.DARKEN;
        }
        if (i16 == 17) {
            return PorterDuff.Mode.LIGHTEN;
        }
        return i16 == 13 ? PorterDuff.Mode.MULTIPLY : PorterDuff.Mode.SRC_OVER;
    }
}
