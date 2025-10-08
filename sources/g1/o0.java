package g1;

import androidx.compose.ui.platform.m2;
import androidx.compose.ui.platform.q4;
import j1.e4;
import j1.h4;
import j1.h5;
import j1.k3;

/* loaded from: classes12.dex */
public abstract class o0 {
    public static final void a(v1.t tVar, di5.p content, j1.o oVar, int i16, int i17) {
        int i18;
        kotlin.jvm.internal.o.g(content, "content");
        Object obj = j1.e1.f275590a;
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(-2105228848);
        int i19 = i17 & 1;
        if (i19 != 0) {
            i18 = i16 | 6;
        } else if ((i16 & 14) == 0) {
            i18 = (y0Var.e(tVar) ? 4 : 2) | i16;
        } else {
            i18 = i16;
        }
        if ((i17 & 2) != 0) {
            i18 |= 48;
        } else if ((i16 & 112) == 0) {
            i18 |= y0Var.e(content) ? 32 : 16;
        }
        if ((i18 & 91) == 18 && y0Var.v()) {
            y0Var.O();
        } else {
            if (i19 != 0) {
                int i26 = v1.t.f377779a1;
                tVar = v1.p.f377778d;
            }
            m0 m0Var = m0.f234870a;
            y0Var.U(-1323940314);
            i3.f fVar = (i3.f) y0Var.i(m2.f6320e);
            i3.s sVar = (i3.s) y0Var.i(m2.f6326k);
            q4 q4Var = (q4) y0Var.i(m2.f6330o);
            q2.f fVar2 = q2.g.P0;
            fVar2.getClass();
            di5.a aVar = q2.f.f332387b;
            di5.q qVarA = o2.f0.a(tVar);
            int i27 = (((((i18 << 3) & 112) | ((i18 >> 3) & 14)) << 9) & 7168) | 6;
            if (!(y0Var.f275858b instanceof j1.e)) {
                j1.l.a();
                throw null;
            }
            y0Var.X();
            if (y0Var.L) {
                y0Var.j(aVar);
            } else {
                y0Var.i0();
            }
            y0Var.f275881y = false;
            fVar2.getClass();
            h5.a(y0Var, m0Var, q2.f.f332390e);
            fVar2.getClass();
            h5.a(y0Var, fVar, q2.f.f332389d);
            fVar2.getClass();
            h5.a(y0Var, sVar, q2.f.f332391f);
            fVar2.getClass();
            h5.a(y0Var, q4Var, q2.f.f332392g);
            y0Var.n();
            ((q1.h) qVarA).invoke(new h4(y0Var), y0Var, Integer.valueOf((i27 >> 3) & 112));
            y0Var.U(2058660585);
            content.invoke(y0Var, Integer.valueOf((i27 >> 9) & 14));
            y0Var.o(false);
            y0Var.o(true);
            y0Var.o(false);
        }
        e4 e4VarQ = y0Var.q();
        if (e4VarQ == null) {
            return;
        }
        ((k3) e4VarQ).f275697d = new n0(tVar, content, i16, i17);
    }
}
