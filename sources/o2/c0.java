package o2;

import androidx.compose.ui.platform.e3;
import androidx.compose.ui.platform.f3;

/* loaded from: classes12.dex */
public abstract class c0 {
    public static final Object a(q0 q0Var) {
        kotlin.jvm.internal.o.g(q0Var, "<this>");
        Object objG = q0Var.g();
        d0 d0Var = objG instanceof d0 ? (d0) objG : null;
        if (d0Var != null) {
            return ((b0) d0Var).f315963d;
        }
        return null;
    }

    public static final v1.t b(v1.t tVar, Object layoutId) {
        kotlin.jvm.internal.o.g(tVar, "<this>");
        kotlin.jvm.internal.o.g(layoutId, "layoutId");
        boolean z16 = f3.f6243a;
        return tVar.p(new b0(layoutId, e3.f6234d));
    }
}
