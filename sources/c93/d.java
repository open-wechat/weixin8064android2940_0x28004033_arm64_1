package c93;

import android.graphics.Bitmap;

/* loaded from: classes9.dex */
public interface d {
    static /* synthetic */ void a(d dVar, int i16, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onAnimationCancel");
        }
        if ((i17 & 1) != 0) {
            i16 = 0;
        }
        dVar.f(i16);
    }

    static /* synthetic */ void b(d dVar, Bitmap bitmap, int i16, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onAnimationEnd");
        }
        if ((i17 & 2) != 0) {
            i16 = 0;
        }
        dVar.c(bitmap, i16);
    }

    static /* synthetic */ void d(d dVar, Bitmap bitmap, boolean z16, int i16, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onAnimationStart");
        }
        if ((i17 & 2) != 0) {
            z16 = false;
        }
        if ((i17 & 4) != 0) {
            i16 = 0;
        }
        dVar.e(bitmap, z16, i16);
    }

    void c(Bitmap bitmap, int i16);

    void e(Bitmap bitmap, boolean z16, int i16);

    void f(int i16);
}
