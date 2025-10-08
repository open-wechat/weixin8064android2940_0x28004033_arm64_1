package bs0;

import a1.f1;
import a1.h1;
import androidx.compose.ui.platform.b4;
import androidx.compose.ui.platform.m2;
import androidx.compose.ui.platform.n3;
import androidx.compose.ui.platform.q4;
import com.tencent.mm.R;
import com.tencent.mm.mj_template.sns.compose.widget.l7;
import j1.e1;
import j1.e4;
import j1.h4;
import j1.h5;
import j1.k3;
import j1.r4;
import j1.u2;
import java.util.List;
import w0.q1;
import z0.a2;
import z0.a3;
import z0.e3;
import z0.n2;
import z0.o2;
import z0.q2;

/* loaded from: classes12.dex */
public abstract class a1 {
    public static final void a(di5.a onNextClick, di5.a onBackClick, float f16, float f17, l7 templateState, es0.b1 musicState, boolean z16, kotlinx.coroutines.x0 scope, boolean z17, List imagePathList, h0 reporter, j1.o oVar, int i16, int i17) {
        v1.p pVar;
        b4 b4Var;
        u2 u2Var;
        Object obj;
        boolean z18;
        float f18;
        kotlin.jvm.internal.o.g(onNextClick, "onNextClick");
        kotlin.jvm.internal.o.g(onBackClick, "onBackClick");
        kotlin.jvm.internal.o.g(templateState, "templateState");
        kotlin.jvm.internal.o.g(musicState, "musicState");
        kotlin.jvm.internal.o.g(scope, "scope");
        kotlin.jvm.internal.o.g(imagePathList, "imagePathList");
        kotlin.jvm.internal.o.g(reporter, "reporter");
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(1870850690);
        Object obj2 = e1.f275590a;
        y0Var.U(2003826476);
        Object objY = y0Var.y();
        int i18 = j1.o.f275753a;
        Object obj3 = j1.n.f275719a;
        if (objY == obj3) {
            objY = r4.c(Boolean.FALSE, null, 2, null);
            y0Var.g0(objY);
        }
        u2 u2Var2 = (u2) objY;
        y0Var.o(false);
        y0Var.U(2003826548);
        Object objY2 = y0Var.y();
        if (objY2 == obj3) {
            objY2 = r4.c(0, null, 2, null);
            y0Var.g0(objY2);
        }
        u2 u2Var3 = (u2) objY2;
        y0Var.o(false);
        y0Var.U(2003826619);
        Object objY3 = y0Var.y();
        if (objY3 == obj3) {
            objY3 = r4.c(a.f17579d, null, 2, null);
            y0Var.g0(objY3);
        }
        u2 u2Var4 = (u2) objY3;
        y0Var.o(false);
        f1 f1VarA = h1.a(0, 0, y0Var, 0, 3);
        b4 b4VarA = n3.f6346a.a(y0Var, 0);
        y0Var.U(2003826817);
        v1.p pVar2 = v1.p.f377778d;
        if (z16) {
            pVar = pVar2;
            b4Var = b4VarA;
            u2Var = u2Var4;
            obj = obj3;
            z18 = false;
            f18 = 0.0f;
        } else {
            int i19 = v1.t.f377779a1;
            obj = obj3;
            v1.t tVarE = a3.e(pVar2, 0.0f, 1, null);
            int i26 = a2.y.f778k;
            pVar = pVar2;
            b4Var = b4VarA;
            u2Var = u2Var4;
            z18 = false;
            f18 = 0.0f;
            hs0.m.a(imagePathList, w0.b.c(tVarE, a2.y.f769b, null, 2, null), ((Number) u2Var3.getValue()).intValue(), y0Var, 8, 0);
        }
        y0Var.o(z18);
        Object obj4 = obj;
        u0.o.b((z17 || !((Boolean) u2Var2.getValue()).booleanValue()) ? true : z18, null, u0.q0.a(null, f18, 3, null), u0.q0.b(null, f18, 3, null), null, q1.i.b(y0Var, -1755169446, true, new n0(f17, templateState, f1VarA, u2Var3, f16, onNextClick, onBackClick, musicState, u2Var2, z17, reporter, u2Var)), y0Var, 200064, 18);
        y0Var.U(2003828378);
        u2 u2Var5 = u2Var;
        boolean zE = y0Var.e(u2Var2) | y0Var.e(u2Var5);
        Object objY4 = y0Var.y();
        if (zE || objY4 == obj4) {
            objY4 = new z0(u2Var2, u2Var5);
            y0Var.g0(objY4);
        }
        di5.a aVar = (di5.a) objY4;
        y0Var.o(false);
        boolean z19 = ((Boolean) u2Var2.getValue()).booleanValue() && !z17;
        u0.r0 r0VarC = u0.q0.c(v0.p.d(300, 0, null, 6, null), o0.f17658d);
        u0.t0 t0VarD = u0.q0.d(v0.p.d(300, 0, null, 6, null), p0.f17663d);
        int i27 = v1.t.f377779a1;
        y0Var.U(2003828805);
        Object objY5 = y0Var.y();
        if (objY5 == obj4) {
            objY5 = new y0.p();
            y0Var.g0(objY5);
        }
        y0.o oVar2 = (y0.o) objY5;
        y0Var.o(false);
        y0Var.U(2003828899);
        b4 b4Var2 = b4Var;
        boolean zE2 = y0Var.e(u2Var5) | y0Var.e(aVar) | y0Var.e(b4Var2);
        Object objY6 = y0Var.y();
        if (zE2 || objY6 == obj4) {
            objY6 = new q0(aVar, b4Var2, u2Var5);
            y0Var.g0(objY6);
        }
        y0Var.o(false);
        u0.o.b(z19, w0.d0.c(pVar, oVar2, null, false, null, null, (di5.a) objY6, 28, null), r0VarC, t0VarD, null, q1.i.b(y0Var, 2001350097, true, new x0(f16, z16, scope, aVar, u2Var5, u2Var2, musicState)), y0Var, 200064, 16);
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new y0(onNextClick, onBackClick, f16, f17, templateState, musicState, z16, scope, z17, imagePathList, reporter, i16, i17);
        }
    }

    public static final void b(z0.z zVar, es0.b1 b1Var, boolean z16, di5.a aVar, j1.o oVar, int i16) {
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(-1559169851);
        Object obj = e1.f275590a;
        Boolean boolValueOf = Boolean.valueOf(!z16);
        int i17 = v1.t.f377779a1;
        v1.p pVar = v1.p.f377778d;
        int i18 = v1.d.f377760a;
        u0.c0.a(boolValueOf, zVar.a(pVar, v1.a.f377751d), null, q1.i.b(y0Var, 340111525, true, new i0(b1Var, aVar)), y0Var, 3072, 4);
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new j0(zVar, b1Var, z16, aVar, i16);
        }
    }

    public static final void c(di5.a aVar, di5.a aVar2, j1.o oVar, int i16) {
        int i17;
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(-1981627299);
        if ((i16 & 14) == 0) {
            i17 = (y0Var.e(aVar) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i16 & 112) == 0) {
            i17 |= y0Var.e(aVar2) ? 32 : 16;
        }
        int i18 = i17;
        if ((i18 & 91) == 18 && y0Var.v()) {
            y0Var.O();
        } else {
            Object obj = e1.f275590a;
            int i19 = v1.d.f377760a;
            v1.c cVar = v1.a.f377757j;
            int i26 = v1.t.f377779a1;
            v1.p pVar = v1.p.f377778d;
            float f16 = 8;
            v1.t tVarG = a2.g(a3.f(pVar, 0.0f, 1, null), 2 * f16, 0.0f, 2, null);
            y0Var.U(693286680);
            o2.s0 s0VarA = n2.a(z0.p.f440845b, cVar, y0Var, 48);
            y0Var.U(-1323940314);
            i3.f fVar = (i3.f) y0Var.i(m2.f6320e);
            i3.s sVar = (i3.s) y0Var.i(m2.f6326k);
            q4 q4Var = (q4) y0Var.i(m2.f6330o);
            q2.g.P0.getClass();
            di5.a aVar3 = q2.f.f332387b;
            di5.q qVarA = o2.f0.a(tVarG);
            if (!(y0Var.f275858b instanceof j1.e)) {
                j1.l.a();
                throw null;
            }
            y0Var.X();
            if (y0Var.L) {
                y0Var.j(aVar3);
            } else {
                y0Var.i0();
            }
            y0Var.f275881y = false;
            h5.a(y0Var, s0VarA, q2.f.f332390e);
            h5.a(y0Var, fVar, q2.f.f332389d);
            h5.a(y0Var, sVar, q2.f.f332391f);
            h5.a(y0Var, q4Var, q2.f.f332392g);
            y0Var.n();
            ((q1.h) qVarA).invoke(new h4(y0Var), y0Var, 0);
            y0Var.U(2058660585);
            y0Var.U(-678309503);
            q2 q2Var = q2.f440859a;
            float f17 = 3 * f16;
            q1.a(ct0.a.a(R.raw.icons_filled_close, a2.y.f773f, y0Var, 48), "close_icon", w0.d0.d(a3.i(a2.e(pVar, 1 * f16), f17, f17), false, null, null, aVar2, 7, null), null, null, 0.0f, null, y0Var, 56, 120);
            e3.a(o2.a(q2Var, pVar, 1.0f, false, 2, null), y0Var, 0);
            et0.f fVar2 = et0.f.f223735e;
            String strJ = com.tencent.mm.sdk.platformtools.a3.j(R.string.f46473ww);
            kotlin.jvm.internal.o.f(strJ, "<get-str>(...)");
            et0.c.a(aVar, null, fVar2, null, false, strJ, null, y0Var, (i18 & 14) | 0, 90);
            y0Var.o(false);
            y0Var.o(false);
            y0Var.o(true);
            y0Var.o(false);
            y0Var.o(false);
        }
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new k0(aVar, aVar2, i16);
        }
    }
}
