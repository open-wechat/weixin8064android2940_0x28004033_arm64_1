package b52;

import android.view.View;
import c75.s0;
import y42.l0;

/* loaded from: classes2.dex */
public interface k {
    static /* synthetic */ void a(k kVar, s0 s0Var, View view, l0 l0Var, boolean z16, di5.a aVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onRealShow");
        }
        if ((i16 & 16) != 0) {
            aVar = null;
        }
        kVar.d(s0Var, view, l0Var, z16, aVar);
    }

    static /* synthetic */ void b(k kVar, s0 s0Var, View view, l0 l0Var, boolean z16, di5.a aVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onRealHide");
        }
        if ((i16 & 16) != 0) {
            aVar = null;
        }
        kVar.c(s0Var, view, l0Var, z16, aVar);
    }

    void c(s0 s0Var, View view, l0 l0Var, boolean z16, di5.a aVar);

    void d(s0 s0Var, View view, l0 l0Var, boolean z16, di5.a aVar);
}
