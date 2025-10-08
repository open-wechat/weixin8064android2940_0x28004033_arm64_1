package iu1;

import android.content.res.Resources;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import androidx.compose.ui.platform.e3;
import androidx.compose.ui.platform.f3;
import androidx.compose.ui.platform.m2;
import androidx.compose.ui.platform.q4;
import b1.r1;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderObject;
import h1.v4;
import j1.c2;
import j1.d5;
import j1.e1;
import j1.e4;
import j1.g3;
import j1.h4;
import j1.h5;
import j1.k3;
import j1.r4;
import j1.y0;
import o2.s0;
import v0.i1;
import v0.p0;
import v0.z0;
import w0.q1;
import w2.o1;
import z0.a3;
import z0.v1;

/* loaded from: classes12.dex */
public abstract class i0 {
    public static final void a(j1.o oVar, int i16) {
        y0 y0Var = (y0) oVar;
        y0Var.V(-462143502);
        if (i16 == 0 && y0Var.v()) {
            y0Var.O();
        } else {
            Object obj = e1.f275590a;
            int i17 = v1.t.f377779a1;
            v1.p pVar = v1.p.f377778d;
            v1.t tVarE = a3.e(pVar, 0.0f, 1, null);
            y0Var.U(733328855);
            int i18 = v1.d.f377760a;
            s0 s0VarC = z0.y.c(v1.a.f377748a, false, y0Var, 0);
            y0Var.U(-1323940314);
            g3 g3Var = m2.f6320e;
            i3.f fVar = (i3.f) y0Var.i(g3Var);
            i3.s sVar = (i3.s) y0Var.i(m2.f6326k);
            q4 q4Var = (q4) y0Var.i(m2.f6330o);
            q2.f fVar2 = q2.g.P0;
            fVar2.getClass();
            di5.a aVar = q2.f.f332387b;
            di5.q qVarA = o2.f0.a(tVarE);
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
            h5.a(y0Var, s0VarC, q2.f.f332390e);
            fVar2.getClass();
            h5.a(y0Var, fVar, q2.f.f332389d);
            fVar2.getClass();
            h5.a(y0Var, sVar, q2.f.f332391f);
            fVar2.getClass();
            h5.a(y0Var, q4Var, q2.f.f332392g);
            y0Var.n();
            ((q1.h) qVarA).invoke(new h4(y0Var), y0Var, 0);
            y0Var.U(2058660585);
            y0Var.U(-2137368960);
            String strA = t2.d.a(R.string.ldj, y0Var, 0);
            o1 o1Var = new o1(a2.a0.b(1308622847), ((i3.f) y0Var.i(g3Var)).D(14), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 0L, null, 262140, null);
            v1.d dVar = v1.a.f377749b;
            boolean z16 = f3.f6243a;
            z0.q qVar = new z0.q(dVar, false, e3.f6234d);
            pVar.p(qVar);
            v4.c(strA, v1.a(qVar, 0, 240), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, o1Var, y0Var, 0, 196608, 32764);
            y0Var = y0Var;
            y0Var.o(false);
            y0Var.o(false);
            y0Var.o(true);
            y0Var.o(false);
            y0Var.o(false);
        }
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new j(i16);
        }
    }

    public static final void b(di5.a aVar, j1.o oVar, int i16) throws Resources.NotFoundException {
        int i17;
        y0 y0Var;
        y0 y0Var2 = (y0) oVar;
        y0Var2.V(-1541662623);
        if ((i16 & 14) == 0) {
            i17 = (y0Var2.e(aVar) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i17 & 11) == 2 && y0Var2.v()) {
            y0Var2.O();
            y0Var = y0Var2;
        } else {
            Object obj = e1.f275590a;
            int i18 = v1.t.f377779a1;
            v1.p pVar = v1.p.f377778d;
            v1.t tVarE = a3.e(pVar, 0.0f, 1, null);
            y0Var2.U(1105058908);
            Object objY = y0Var2.y();
            int i19 = j1.o.f275753a;
            Object obj2 = j1.n.f275719a;
            if (objY == obj2) {
                objY = new y0.p();
                y0Var2.g0(objY);
            }
            y0.o oVar2 = (y0.o) objY;
            y0Var2.o(false);
            y0Var2.U(1105058949);
            boolean zE = y0Var2.e(aVar);
            Object objY2 = y0Var2.y();
            if (zE || objY2 == obj2) {
                objY2 = new k(aVar);
                y0Var2.g0(objY2);
            }
            y0Var2.o(false);
            v1.t tVarC = w0.d0.c(tVarE, oVar2, null, false, null, null, (di5.a) objY2, 28, null);
            y0Var2.U(733328855);
            int i26 = v1.d.f377760a;
            s0 s0VarC = z0.y.c(v1.a.f377748a, false, y0Var2, 0);
            y0Var2.U(-1323940314);
            g3 g3Var = m2.f6320e;
            i3.f fVar = (i3.f) y0Var2.i(g3Var);
            g3 g3Var2 = m2.f6326k;
            i3.s sVar = (i3.s) y0Var2.i(g3Var2);
            g3 g3Var3 = m2.f6330o;
            q4 q4Var = (q4) y0Var2.i(g3Var3);
            q2.f fVar2 = q2.g.P0;
            fVar2.getClass();
            di5.a aVar2 = q2.f.f332387b;
            di5.q qVarA = o2.f0.a(tVarC);
            j1.e eVar = y0Var2.f275858b;
            if (!(eVar instanceof j1.e)) {
                j1.l.a();
                throw null;
            }
            y0Var2.X();
            if (y0Var2.L) {
                y0Var2.j(aVar2);
            } else {
                y0Var2.i0();
            }
            y0Var2.f275881y = false;
            fVar2.getClass();
            di5.p pVar2 = q2.f.f332390e;
            h5.a(y0Var2, s0VarC, pVar2);
            fVar2.getClass();
            di5.p pVar3 = q2.f.f332389d;
            h5.a(y0Var2, fVar, pVar3);
            fVar2.getClass();
            di5.p pVar4 = q2.f.f332391f;
            h5.a(y0Var2, sVar, pVar4);
            fVar2.getClass();
            di5.p pVar5 = q2.f.f332392g;
            h5.a(y0Var2, q4Var, pVar5);
            y0Var2.n();
            ((q1.h) qVarA).invoke(new h4(y0Var2), y0Var2, 0);
            y0Var2.U(2058660585);
            y0Var2.U(-2137368960);
            v1.b bVar = v1.a.f377759l;
            v1.d dVar = v1.a.f377749b;
            boolean z16 = f3.f6243a;
            z0.q qVar = new z0.q(dVar, false, e3.f6234d);
            pVar.p(qVar);
            y0Var2.U(-483455358);
            z0.p pVar6 = z0.p.f440844a;
            s0 s0VarA = z0.j0.a(z0.p.f440847d, bVar, y0Var2, 48);
            y0Var2.U(-1323940314);
            i3.f fVar3 = (i3.f) y0Var2.i(g3Var);
            i3.s sVar2 = (i3.s) y0Var2.i(g3Var2);
            q4 q4Var2 = (q4) y0Var2.i(g3Var3);
            fVar2.getClass();
            di5.q qVarA2 = o2.f0.a(qVar);
            if (!(eVar instanceof j1.e)) {
                j1.l.a();
                throw null;
            }
            y0Var2.X();
            if (y0Var2.L) {
                y0Var2.j(aVar2);
            } else {
                y0Var2.i0();
            }
            y0Var2.f275881y = false;
            fVar2.getClass();
            h5.a(y0Var2, s0VarA, pVar2);
            fVar2.getClass();
            h5.a(y0Var2, fVar3, pVar3);
            fVar2.getClass();
            h5.a(y0Var2, sVar2, pVar4);
            fVar2.getClass();
            h5.a(y0Var2, q4Var2, pVar5);
            y0Var2.n();
            ((q1.h) qVarA2).invoke(new h4(y0Var2), y0Var2, 0);
            y0Var2.U(2058660585);
            y0Var2.U(-1163856341);
            z0.e3.a(a3.g(pVar, 240), y0Var2, 6);
            d2.c cVarD = ct0.a.d(R.raw.icons_filled_refresh, y0Var2, 0);
            long jB = a2.a0.b(1308622847);
            q1.a(cVarD, null, null, null, null, 0.0f, new a2.z(Build.VERSION.SDK_INT >= 29 ? a2.n.f739a.a(jB, 5) : new PorterDuffColorFilter(a2.a0.h(jB), a2.a.b(5))), y0Var2, 1572920, 60);
            int i27 = v1.t.f377779a1;
            z0.e3.a(a3.g(pVar, 16), y0Var2, 6);
            v4.c(t2.d.a(R.string.ldk, y0Var2, 0), pVar, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, new o1(a2.a0.b(1308622847), ((i3.f) y0Var2.i(g3Var)).D(14), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 0L, null, 262140, null), y0Var2, 48, 196608, 32764);
            y0Var = y0Var2;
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
            Object obj3 = e1.f275590a;
        }
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new l(aVar, i16);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x018a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void c(iu1.l0 r21, di5.l r22, j1.o r23, int r24, int r25) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 475
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: iu1.i0.c(iu1.l0, di5.l, j1.o, int, int):void");
    }

    public static final void d(r1 r1Var, int i16, di5.a aVar, j1.o oVar, int i17, int i18) {
        int i19;
        int i26;
        y0 y0Var = (y0) oVar;
        y0Var.V(-1830012992);
        if ((i18 & 1) != 0) {
            i19 = i17 | 6;
        } else if ((i17 & 14) == 0) {
            i19 = (y0Var.e(r1Var) ? 4 : 2) | i17;
        } else {
            i19 = i17;
        }
        int i27 = i18 & 2;
        if (i27 != 0) {
            i19 |= 48;
        } else if ((i17 & 112) == 0) {
            i19 |= y0Var.c(i16) ? 32 : 16;
        }
        if ((i18 & 4) != 0) {
            i19 |= 384;
        } else if ((i17 & y61.h.CTRL_INDEX) == 0) {
            i19 |= y0Var.e(aVar) ? 256 : 128;
        }
        if ((i19 & 731) == 146 && y0Var.v()) {
            y0Var.O();
            i26 = i16;
        } else {
            int i28 = i27 == 0 ? i16 : 2;
            Object obj = e1.f275590a;
            y0Var.U(1647349290);
            Object objY = y0Var.y();
            int i29 = j1.o.f275753a;
            Object obj2 = j1.n.f275719a;
            if (objY == obj2) {
                objY = r4.a(new g0(r1Var, i28));
                y0Var.g0(objY);
            }
            d5 d5Var = (d5) objY;
            y0Var.o(false);
            y0Var.U(1647349646);
            boolean zE = y0Var.e(d5Var) | y0Var.e(r1Var) | y0Var.e(aVar);
            Object objY2 = y0Var.y();
            if (zE || objY2 == obj2) {
                objY2 = new e0(d5Var, r1Var, aVar, null);
                y0Var.g0(objY2);
            }
            y0Var.o(false);
            c2.c(d5Var, (di5.p) objY2, y0Var, 70);
            i26 = i28;
        }
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new f0(r1Var, i26, aVar, i17, i18);
        }
    }

    public static final void e(j1.o oVar, int i16) throws Resources.NotFoundException {
        y0 y0Var = (y0) oVar;
        y0Var.V(-1515584157);
        if (i16 == 0 && y0Var.v()) {
            y0Var.O();
        } else {
            Object obj = e1.f275590a;
            d5 d5VarA = z0.a(z0.c(y0Var, 0), 0.0f, 360.0f, v0.p.a(v0.p.d(600, 0, null, 6, null), i1.Restart, 0L, 4, null), y0Var, 4536);
            int i17 = v1.t.f377779a1;
            v1.p pVar = v1.p.f377778d;
            v1.t tVarE = a3.e(pVar, 0.0f, 1, null);
            y0Var.U(733328855);
            int i18 = v1.d.f377760a;
            s0 s0VarC = z0.y.c(v1.a.f377748a, false, y0Var, 0);
            y0Var.U(-1323940314);
            i3.f fVar = (i3.f) y0Var.i(m2.f6320e);
            i3.s sVar = (i3.s) y0Var.i(m2.f6326k);
            q4 q4Var = (q4) y0Var.i(m2.f6330o);
            q2.f fVar2 = q2.g.P0;
            fVar2.getClass();
            di5.a aVar = q2.f.f332387b;
            di5.q qVarA = o2.f0.a(tVarE);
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
            h5.a(y0Var, s0VarC, q2.f.f332390e);
            fVar2.getClass();
            h5.a(y0Var, fVar, q2.f.f332389d);
            fVar2.getClass();
            h5.a(y0Var, sVar, q2.f.f332391f);
            fVar2.getClass();
            h5.a(y0Var, q4Var, q2.f.f332392g);
            y0Var.n();
            ((q1.h) qVarA).invoke(new h4(y0Var), y0Var, 0);
            y0Var.U(2058660585);
            y0Var.U(-2137368960);
            d2.c cVarD = ct0.a.d(R.raw.bottom_sheet_loading_icon, y0Var, 0);
            long jB = a2.a0.b(1308622847);
            a2.z zVar = new a2.z(Build.VERSION.SDK_INT >= 29 ? a2.n.f739a.a(jB, 5) : new PorterDuffColorFilter(a2.a0.h(jB), a2.a.b(5)));
            v1.t tVarH = a3.h(pVar, 24);
            v1.d dVar = v1.a.f377749b;
            kotlin.jvm.internal.o.g(tVarH, "<this>");
            boolean z16 = f3.f6243a;
            q1.a(cVarD, null, x1.q.a(v1.a(tVarH.p(new z0.q(dVar, false, e3.f6234d)), 0, 240), ((Number) ((p0) d5VarA).getValue()).floatValue()), null, null, 0.0f, zVar, y0Var, 1572920, 56);
            y0Var.o(false);
            y0Var.o(false);
            y0Var.o(true);
            y0Var.o(false);
            y0Var.o(false);
        }
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new h0(i16);
        }
    }

    public static final void f(v1.t tVar, FinderObject finderObject, j1.o oVar, int i16, int i17) {
        y0 y0Var = (y0) oVar;
        y0Var.V(184381487);
        if ((i17 & 1) != 0) {
            int i18 = v1.t.f377779a1;
            tVar = v1.p.f377778d;
        }
        Object obj = e1.f275590a;
        z0.e0.a(tVar, null, false, q1.i.b(y0Var, -128503547, true, new m(finderObject)), y0Var, (i16 & 14) | 3072, 6);
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new n(tVar, finderObject, i16, i17);
        }
    }
}
