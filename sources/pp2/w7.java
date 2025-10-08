package pp2;

import android.widget.ImageView;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public interface w7 {
    static /* synthetic */ void a(w7 w7Var, String str, ImageView imageView, oe2.o1 o1Var, WeakReference weakReference, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadThumbForSns");
        }
        if ((i16 & 4) != 0) {
            o1Var = oe2.o1.C;
        }
        if ((i16 & 8) != 0) {
            weakReference = null;
        }
        ((b32.l) w7Var).f(str, imageView, o1Var, weakReference);
    }

    static /* synthetic */ void b(w7 w7Var, String str, ImageView imageView, String str2, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadRingtoneBgImage");
        }
        if ((i16 & 4) != 0) {
            str2 = null;
        }
        ((b32.l) w7Var).e(str, imageView, str2);
    }

    static /* synthetic */ void c(w7 w7Var, String str, ImageView imageView, oe2.o1 o1Var, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadImage");
        }
        if ((i16 & 4) != 0) {
            o1Var = oe2.o1.C;
        }
        ((b32.l) w7Var).d(str, imageView, o1Var);
    }
}
