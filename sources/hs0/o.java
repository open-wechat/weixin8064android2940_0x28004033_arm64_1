package hs0;

import android.content.Context;
import androidx.compose.ui.platform.e3;
import androidx.compose.ui.platform.m2;
import androidx.compose.ui.platform.q4;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import di5.q;
import es0.a1;
import h1.v4;
import i3.s;
import j1.e1;
import j1.e4;
import j1.g3;
import j1.h4;
import j1.h5;
import j1.k3;
import j1.y0;
import o2.f0;
import o2.s0;
import v1.p;
import v1.t;
import w0.d0;
import w0.q1;
import z0.a2;
import z0.j3;
import z0.l0;
import z0.n2;
import z0.t0;
import z0.y;

/* loaded from: classes12.dex */
public abstract class o {
    public static final void a(l0 l0Var, di5.a onClick, j1.o oVar, int i16) {
        int i17;
        y0 y0Var;
        kotlin.jvm.internal.o.g(l0Var, "<this>");
        kotlin.jvm.internal.o.g(onClick, "onClick");
        y0 y0Var2 = (y0) oVar;
        y0Var2.V(585774603);
        if ((i16 & 14) == 0) {
            i17 = (y0Var2.e(l0Var) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i16 & 112) == 0) {
            i17 |= y0Var2.e(onClick) ? 32 : 16;
        }
        if ((i17 & 91) == 18 && y0Var2.v()) {
            y0Var2.O();
            y0Var = y0Var2;
        } else {
            Object obj = e1.f275590a;
            p pVar = p.f377778d;
            t tVarA = x1.d.a(a2.i(pVar, a1.f223334k.f223341g, 0.0f, 0.0f, 0.0f, 14, null), e1.f.a(2 * 8));
            Context context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            t tVarD = d0.d(w0.b.c(tVarA, ct0.a.b(R.color.BW_100_Alpha_0_0_5, context), null, 2, null), false, null, null, onClick, 7, null);
            v1.b bVar = v1.a.f377758k;
            kotlin.jvm.internal.o.g(tVarD, "<this>");
            e3 e3Var = e3.f6234d;
            t tVarP = tVarD.p(new t0(bVar, e3Var));
            y0Var2.U(733328855);
            s0 s0VarC = y.c(v1.a.f377748a, false, y0Var2, 0);
            y0Var2.U(-1323940314);
            g3 g3Var = m2.f6320e;
            i3.f fVar = (i3.f) y0Var2.i(g3Var);
            g3 g3Var2 = m2.f6326k;
            s sVar = (s) y0Var2.i(g3Var2);
            g3 g3Var3 = m2.f6330o;
            q4 q4Var = (q4) y0Var2.i(g3Var3);
            q2.g.P0.getClass();
            di5.a aVar = q2.f.f332387b;
            q qVarA = f0.a(tVarP);
            boolean z16 = y0Var2.f275858b instanceof j1.e;
            if (!z16) {
                j1.l.a();
                throw null;
            }
            y0Var2.X();
            if (y0Var2.L) {
                y0Var2.j(aVar);
            } else {
                y0Var2.i0();
            }
            y0Var2.f275881y = false;
            di5.p pVar2 = q2.f.f332390e;
            h5.a(y0Var2, s0VarC, pVar2);
            di5.p pVar3 = q2.f.f332389d;
            h5.a(y0Var2, fVar, pVar3);
            di5.p pVar4 = q2.f.f332391f;
            h5.a(y0Var2, sVar, pVar4);
            di5.p pVar5 = q2.f.f332392g;
            h5.a(y0Var2, q4Var, pVar5);
            y0Var2.n();
            ((q1.h) qVarA).invoke(new h4(y0Var2), y0Var2, 0);
            y0Var2.U(2058660585);
            y0Var2.U(-2137368960);
            t tVarE = a2.e(pVar, is4.a.c(a3.f181960a, is4.a.f(a3.f181960a, R.dimen.f36380f)));
            v1.c cVar = v1.a.f377757j;
            y0Var2.U(693286680);
            s0 s0VarA = n2.a(z0.p.f440845b, cVar, y0Var2, 48);
            y0Var2.U(-1323940314);
            i3.f fVar2 = (i3.f) y0Var2.i(g3Var);
            s sVar2 = (s) y0Var2.i(g3Var2);
            q4 q4Var2 = (q4) y0Var2.i(g3Var3);
            q qVarA2 = f0.a(tVarE);
            if (!z16) {
                j1.l.a();
                throw null;
            }
            y0Var2.X();
            if (y0Var2.L) {
                y0Var2.j(aVar);
            } else {
                y0Var2.i0();
            }
            y0Var2.f275881y = false;
            h5.a(y0Var2, s0VarA, pVar2);
            h5.a(y0Var2, fVar2, pVar3);
            h5.a(y0Var2, sVar2, pVar4);
            h5.a(y0Var2, q4Var2, pVar5);
            y0Var2.n();
            ((q1.h) qVarA2).invoke(new h4(y0Var2), y0Var2, 0);
            y0Var2.U(2058660585);
            y0Var2.U(-678309503);
            Context context2 = a3.f181960a;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            d2.c cVarA = ct0.a.a(R.raw.icons_filled_search, ct0.a.b(R.color.a7d, context2), y0Var2, 0);
            t tVarI = a2.i(pVar, 0.0f, 0.0f, is4.a.c(a3.f181960a, is4.a.f(a3.f181960a, R.dimen.f36735j3)), 0.0f, 11, null);
            kotlin.jvm.internal.o.g(tVarI, "<this>");
            y0Var = y0Var2;
            q1.a(cVarA, "", tVarI.p(new j3(cVar, e3Var)), null, null, 0.0f, null, y0Var, 56, 120);
            String strJ = a3.j(R.string.jme);
            long jD = ((i3.f) y0Var.i(g3Var)).D(14);
            Context context3 = a3.f181960a;
            kotlin.jvm.internal.o.f(context3, "getContext(...)");
            long jB = ct0.a.b(R.color.BW_100_Alpha_0_5, context3);
            t tVarI2 = a2.i(pVar, 0.0f, 0.0f, is4.a.c(a3.f181960a, is4.a.f(a3.f181960a, R.dimen.f36380f)), 0.0f, 11, null);
            kotlin.jvm.internal.o.d(strJ);
            v4.c(strJ, tVarI2, jB, jD, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, y0Var, 3072, 0, 65520);
            y0Var.o(false);
            y0Var.o(false);
            y0Var.o(true);
            y0Var.o(false);
            y0Var.o(false);
            y0Var.o(false);
            y0Var.o(false);
            y0Var.o(true);
            y0Var.o(false);
            y0Var.o(false);
        }
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new n(l0Var, onClick, i16);
        }
    }
}
