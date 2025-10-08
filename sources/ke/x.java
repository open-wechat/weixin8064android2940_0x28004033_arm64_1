package ke;

import android.content.Context;

/* loaded from: classes8.dex */
public interface x {
    static /* synthetic */ void g(x xVar, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: switchToSurfaceView");
        }
        if ((i16 & 1) != 0) {
            z16 = false;
        }
        xVar.a(z16);
    }

    static /* synthetic */ void k(x xVar, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: switchToImage");
        }
        if ((i16 & 1) != 0) {
            z16 = false;
        }
        xVar.d(z16);
    }

    void a(boolean z16);

    void b(boolean z16);

    void c();

    void d(boolean z16);

    void e();

    void f(Context context);

    default void h() {
    }

    z i();

    void j(d dVar);

    void setBackgroundColor(int i16);
}
