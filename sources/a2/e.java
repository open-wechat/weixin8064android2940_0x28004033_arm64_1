package a2;

import android.graphics.Bitmap;
import android.os.Build;

/* loaded from: classes12.dex */
public abstract class e {
    public static final Bitmap a(g0 g0Var) {
        kotlin.jvm.internal.o.g(g0Var, "<this>");
        if (g0Var instanceof d) {
            return ((d) g0Var).f693a;
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Bitmap");
    }

    public static final g0 b(Bitmap bitmap) {
        kotlin.jvm.internal.o.g(bitmap, "<this>");
        return new d(bitmap);
    }

    public static final Bitmap.Config c(int i16) {
        if (i16 == 0) {
            return Bitmap.Config.ARGB_8888;
        }
        if (i16 == 1) {
            return Bitmap.Config.ALPHA_8;
        }
        if (i16 == 2) {
            return Bitmap.Config.RGB_565;
        }
        int i17 = Build.VERSION.SDK_INT;
        if (i17 >= 26) {
            if (i16 == 3) {
                return Bitmap.Config.RGBA_F16;
            }
        }
        if (i17 >= 26) {
            if (i16 == 4) {
                return Bitmap.Config.HARDWARE;
            }
        }
        return Bitmap.Config.ARGB_8888;
    }
}
