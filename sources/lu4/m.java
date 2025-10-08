package lu4;

import android.content.Context;
import androidx.compose.ui.platform.e3;
import androidx.compose.ui.platform.f3;
import androidx.compose.ui.platform.m2;
import androidx.compose.ui.platform.q4;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import h1.a0;
import h1.v4;
import j1.e1;
import j1.e4;
import j1.g3;
import j1.h4;
import j1.h5;
import j1.k3;
import j1.y0;
import o2.f0;
import o2.s0;
import z0.a2;
import z0.j0;
import z0.n2;
import z0.q2;
import z0.t0;

/* loaded from: classes12.dex */
public abstract class m {
    public static final void a(String str, long j16, long j17, j1.o oVar, int i16, int i17) {
        String str2;
        int i18;
        long jB;
        long jB2;
        String str3;
        String str4;
        long j18;
        long j19;
        y0 y0Var = (y0) oVar;
        y0Var.V(-2023128502);
        int i19 = i17 & 1;
        if (i19 != 0) {
            i18 = i16 | 6;
            str2 = str;
        } else if ((i16 & 14) == 0) {
            str2 = str;
            i18 = (y0Var.e(str2) ? 4 : 2) | i16;
        } else {
            str2 = str;
            i18 = i16;
        }
        if ((i16 & 112) == 0) {
            jB = j16;
            i18 |= ((i17 & 2) == 0 && y0Var.d(jB)) ? 32 : 16;
        } else {
            jB = j16;
        }
        if ((i16 & y61.h.CTRL_INDEX) == 0) {
            jB2 = j17;
            i18 |= ((i17 & 4) == 0 && y0Var.d(jB2)) ? 256 : 128;
        } else {
            jB2 = j17;
        }
        if ((i18 & 731) == 146 && y0Var.v()) {
            y0Var.O();
            str4 = str2;
            j19 = jB;
            j18 = jB2;
        } else {
            y0Var.Q();
            if ((i16 & 1) == 0 || y0Var.u()) {
                str3 = i19 != 0 ? "\u2022" : str2;
                if ((i17 & 2) != 0) {
                    Context context = a3.f181960a;
                    kotlin.jvm.internal.o.f(context, "getContext(...)");
                    jB = ct0.a.b(R.color.BW_0_Alpha_0_3, context);
                    i18 &= -113;
                }
                if ((i17 & 4) != 0) {
                    Context context2 = a3.f181960a;
                    kotlin.jvm.internal.o.f(context2, "getContext(...)");
                    jB2 = ct0.a.b(R.color.BW_0_Alpha_0_1_5, context2);
                    i18 &= -897;
                }
            } else {
                y0Var.O();
                if ((i17 & 2) != 0) {
                    i18 &= -113;
                }
                if ((i17 & 4) != 0) {
                    i18 &= -897;
                }
                str3 = str2;
            }
            int i26 = i18;
            long j26 = jB;
            long j27 = jB2;
            y0Var.p();
            Object obj = e1.f275590a;
            int i27 = v1.t.f377779a1;
            v1.p pVar = v1.p.f377778d;
            v1.t tVarF = z0.a3.f(pVar, 0.0f, 1, null);
            y0Var.U(-483455358);
            z0.p pVar2 = z0.p.f440844a;
            z0.l lVar = z0.p.f440847d;
            int i28 = v1.d.f377760a;
            s0 s0VarA = j0.a(lVar, v1.a.f377758k, y0Var, 0);
            y0Var.U(-1323940314);
            g3 g3Var = m2.f6320e;
            i3.f fVar = (i3.f) y0Var.i(g3Var);
            g3 g3Var2 = m2.f6326k;
            i3.s sVar = (i3.s) y0Var.i(g3Var2);
            g3 g3Var3 = m2.f6330o;
            q4 q4Var = (q4) y0Var.i(g3Var3);
            q2.f fVar2 = q2.g.P0;
            fVar2.getClass();
            di5.a aVar = q2.f.f332387b;
            di5.q qVarA = f0.a(tVarF);
            j1.e eVar = y0Var.f275858b;
            if (!(eVar instanceof j1.e)) {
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
            di5.p pVar3 = q2.f.f332390e;
            h5.a(y0Var, s0VarA, pVar3);
            fVar2.getClass();
            di5.p pVar4 = q2.f.f332389d;
            h5.a(y0Var, fVar, pVar4);
            fVar2.getClass();
            di5.p pVar5 = q2.f.f332391f;
            h5.a(y0Var, sVar, pVar5);
            fVar2.getClass();
            di5.p pVar6 = q2.f.f332392g;
            h5.a(y0Var, q4Var, pVar6);
            y0Var.n();
            String str5 = str3;
            ((q1.h) qVarA).invoke(new h4(y0Var), y0Var, 0);
            y0Var.U(2058660585);
            y0Var.U(-1163856341);
            v1.b bVar = v1.a.f377759l;
            boolean z16 = f3.f6243a;
            t0 t0Var = new t0(bVar, e3.f6234d);
            pVar.p(t0Var);
            float f16 = 8;
            v1.t tVarG = z0.a3.g(a2.i(t0Var, 0.0f, 6 * f16, 0.0f, 4 * f16, 5, null), ((float) 8.5d) * f16);
            y0Var.U(693286680);
            s0 s0VarA2 = n2.a(z0.p.f440845b, v1.a.f377756i, y0Var, 0);
            y0Var.U(-1323940314);
            i3.f fVar3 = (i3.f) y0Var.i(g3Var);
            i3.s sVar2 = (i3.s) y0Var.i(g3Var2);
            q4 q4Var2 = (q4) y0Var.i(g3Var3);
            fVar2.getClass();
            di5.q qVarA2 = f0.a(tVarG);
            if (!(eVar instanceof j1.e)) {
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
            h5.a(y0Var, s0VarA2, pVar3);
            fVar2.getClass();
            h5.a(y0Var, fVar3, pVar4);
            fVar2.getClass();
            h5.a(y0Var, sVar2, pVar5);
            fVar2.getClass();
            h5.a(y0Var, q4Var2, pVar6);
            y0Var.n();
            ((q1.h) qVarA2).invoke(new h4(y0Var), y0Var, 0);
            y0Var.U(2058660585);
            y0Var.U(-678309503);
            q2 q2Var = q2.f440859a;
            float f17 = ((float) 6.88d) * f16;
            z0.e3.a(z0.a3.j(pVar, f17), y0Var, 6);
            float f18 = 3 * f16;
            float f19 = 1;
            v1.t tVarG2 = z0.a3.g(z0.a3.j(pVar, f18), f19);
            v1.c cVar = v1.a.f377757j;
            int i29 = (i26 >> 3) & 112;
            a0.a(q2Var.a(tVarG2, cVar), j27, 0.0f, 0.0f, y0Var, i29, 12);
            float f26 = f19 * f16;
            v4.c(str5, a2.i(q2Var.a(pVar, cVar), f26, 0.0f, f26, 0.0f, 10, null), j26, ((i3.f) y0Var.i(g3Var)).D(((float) 1.75d) * f16), null, null, null, 0L, null, new h3.f(3), 0L, 0, false, 0, null, null, y0Var, (i26 & 14) | 3072 | ((i26 << 3) & y61.h.CTRL_INDEX), 0, 65008);
            int i36 = v1.t.f377779a1;
            a0.a(q2Var.a(z0.a3.g(z0.a3.j(pVar, f18), f19), cVar), j27, 0.0f, 0.0f, y0Var, i29, 12);
            z0.e3.a(z0.a3.j(pVar, f17), y0Var, 6);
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
            Object obj2 = e1.f275590a;
            str4 = str5;
            j18 = j27;
            j19 = j26;
        }
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new l(str4, j19, j18, i16, i17);
        }
    }
}
