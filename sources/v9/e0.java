package v9;

import android.graphics.PorterDuff;

/* loaded from: classes12.dex */
public abstract class e0 {
    public static PorterDuff.Mode a(int i16, PorterDuff.Mode mode) {
        if (i16 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i16 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i16 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i16) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }
}
