package v1;

import androidx.compose.ui.platform.e3;
import androidx.compose.ui.platform.f3;
import j1.y0;

/* loaded from: classes12.dex */
public abstract class m {
    public static final t a(t tVar, di5.l inspectorInfo, di5.q factory) {
        kotlin.jvm.internal.o.g(tVar, "<this>");
        kotlin.jvm.internal.o.g(inspectorInfo, "inspectorInfo");
        kotlin.jvm.internal.o.g(factory, "factory");
        return tVar.p(new j(inspectorInfo, factory));
    }

    public static /* synthetic */ t b(t tVar, di5.l lVar, di5.q qVar, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            boolean z16 = f3.f6243a;
            lVar = e3.f6234d;
        }
        return a(tVar, lVar, qVar);
    }

    public static final t c(j1.o oVar, t modifier) {
        kotlin.jvm.internal.o.g(oVar, "<this>");
        kotlin.jvm.internal.o.g(modifier, "modifier");
        if (modifier.m(k.f377769d)) {
            return modifier;
        }
        y0 y0Var = (y0) oVar;
        y0Var.U(1219399079);
        int i16 = t.f377779a1;
        t tVar = (t) modifier.x(p.f377778d, new l(oVar));
        y0Var.o(false);
        return tVar;
    }
}
