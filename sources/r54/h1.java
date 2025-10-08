package r54;

import android.view.View;

/* loaded from: classes10.dex */
public interface h1 {
    static /* synthetic */ boolean o(h1 h1Var, String str, b64.f fVar, e64.u0 u0Var, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: update");
        }
        if ((i16 & 4) != 0) {
            u0Var = new e64.u0();
        }
        return h1Var.j(str, fVar, u0Var);
    }

    boolean j(String str, b64.f fVar, e64.u0 u0Var);

    s44.o0 k();

    void l(di5.a aVar);

    m1 m();

    void n(View view);

    void p();

    void q();
}
