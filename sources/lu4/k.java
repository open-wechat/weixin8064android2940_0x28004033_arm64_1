package lu4;

import j1.e1;
import j1.e4;
import j1.k3;
import j1.y0;
import k3.f0;
import z0.a3;

/* loaded from: classes12.dex */
public abstract class k {
    public static final void a(v1.t tVar, g playerState, j1.o oVar, int i16, int i17) {
        kotlin.jvm.internal.o.g(playerState, "playerState");
        y0 y0Var = (y0) oVar;
        y0Var.V(1237187396);
        int i18 = i17 & 1;
        v1.p pVar = v1.p.f377778d;
        if (i18 != 0) {
            int i19 = v1.t.f377779a1;
            tVar = pVar;
        }
        Object obj = e1.f275590a;
        h hVar = new h(playerState);
        int i26 = v1.t.f377779a1;
        f0.a(hVar, a3.e(pVar, 0.0f, 1, null).p(tVar), i.f300780d, y0Var, 384, 0);
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new j(tVar, playerState, i16, i17);
        }
    }
}
