package es0;

import androidx.compose.ui.platform.m2;
import androidx.compose.ui.platform.q4;
import com.tencent.maas.model.MJMusicInfo;
import com.tencent.mm.R;
import h1.v4;
import h1.y1;
import j1.c2;
import j1.d5;
import j1.e4;
import j1.g3;
import j1.h3;
import j1.h4;
import j1.h5;
import j1.k3;
import j1.r4;
import j1.u2;
import j61.j2;
import java.util.List;
import o2.d2;
import z0.a2;
import z0.a3;
import z0.e3;
import z0.n2;

/* loaded from: classes12.dex */
public abstract class z0 {

    /* renamed from: a, reason: collision with root package name */
    public static final g3 f223601a = j1.n1.c(a0.f223332d);

    public static final void a(String str, d5 d5Var, di5.a aVar, j1.o oVar, int i16) {
        int i17;
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(1516447836);
        if ((i16 & 14) == 0) {
            i17 = (y0Var.e(str) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i16 & 112) == 0) {
            i17 |= y0Var.e(d5Var) ? 32 : 16;
        }
        if ((i16 & y61.h.CTRL_INDEX) == 0) {
            i17 |= y0Var.e(aVar) ? 256 : 128;
        }
        int i18 = i17;
        if ((i18 & 731) == 146 && y0Var.v()) {
            y0Var.O();
        } else {
            Object obj = j1.e1.f275590a;
            int i19 = v1.d.f377760a;
            v1.c cVar = v1.a.f377757j;
            int i26 = v1.t.f377779a1;
            v1.p pVar = v1.p.f377778d;
            v1.t tVarD = w0.d0.d(pVar, false, null, null, aVar, 7, null);
            y0Var.U(693286680);
            z0.p pVar2 = z0.p.f440844a;
            o2.s0 s0VarA = n2.a(z0.p.f440845b, cVar, y0Var, 48);
            y0Var.U(-1323940314);
            g3 g3Var = m2.f6320e;
            i3.f fVar = (i3.f) y0Var.i(g3Var);
            i3.s sVar = (i3.s) y0Var.i(m2.f6326k);
            q4 q4Var = (q4) y0Var.i(m2.f6330o);
            q2.f fVar2 = q2.g.P0;
            fVar2.getClass();
            di5.a aVar2 = q2.f.f332387b;
            di5.q qVarA = o2.f0.a(tVarD);
            if (!(y0Var.f275858b instanceof j1.e)) {
                j1.l.a();
                throw null;
            }
            y0Var.X();
            if (y0Var.L) {
                y0Var.j(aVar2);
            } else {
                y0Var.i0();
            }
            y0Var.f275881y = false;
            fVar2.getClass();
            h5.a(y0Var, s0VarA, q2.f.f332390e);
            fVar2.getClass();
            h5.a(y0Var, fVar, q2.f.f332389d);
            fVar2.getClass();
            h5.a(y0Var, sVar, q2.f.f332391f);
            fVar2.getClass();
            h5.a(y0Var, q4Var, q2.f.f332392g);
            y0Var.n();
            ((q1.h) qVarA).invoke(new h4(y0Var), y0Var, 0);
            y0Var.U(2058660585);
            y0Var.U(-678309503);
            float f16 = 8;
            b(!((Boolean) d5Var.getValue()).booleanValue(), aVar, a3.h(pVar, 2 * f16), y0Var, ((i18 >> 3) & 112) | 384, 0);
            v4.c(str, a2.i(pVar, f16 * ((float) 0.5d), 0.0f, 0.0f, 0.0f, 14, null), ((a1) y0Var.i(f223601a)).f223340f, ((i3.f) y0Var.i(g3Var)).D(17), null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, y0Var, (i18 & 14) | 3120, 0, 65520);
            y0Var = y0Var;
            y0Var.o(false);
            y0Var.o(false);
            y0Var.o(true);
            y0Var.o(false);
            y0Var.o(false);
        }
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new y(str, d5Var, aVar, i16);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void b(boolean r17, di5.a r18, v1.t r19, j1.o r20, int r21, int r22) {
        /*
            Method dump skipped, instructions count: 260
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: es0.z0.b(boolean, di5.a, v1.t, j1.o, int, int):void");
    }

    public static final void c(b1 b1Var, d5 d5Var, di5.l lVar, j1.o oVar, int i16) {
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(1846646903);
        Object obj = j1.e1.f275590a;
        float density = ((i3.f) y0Var.i(m2.f6320e)).getDensity();
        d5 d5Var2 = b1Var.f223350a;
        y0Var.U(-360947717);
        Object objY = y0Var.y();
        Object obj2 = j1.n.f275719a;
        if (objY == obj2) {
            objY = r4.c(new i3.h(0), null, 2, null);
            y0Var.g0(objY);
        }
        u2 u2Var = (u2) objY;
        y0Var.o(false);
        a1 a1Var = (a1) y0Var.i(f223601a);
        a1.f1 f1VarA = a1.h1.a(0, 0, y0Var, 0, 3);
        ft0.c cVarA = ft0.a.a(f1VarA, null, a1Var.f223341g, y0Var, 0, 2);
        MJMusicInfo mJMusicInfo = (MJMusicInfo) b1Var.f223351b.getValue();
        List list = (List) d5Var2.getValue();
        y0Var.U(-360947384);
        boolean zE = y0Var.e(d5Var2) | y0Var.e(d5Var) | y0Var.e(f1VarA);
        Object objY2 = y0Var.y();
        if (zE || objY2 == obj2) {
            objY2 = new d0(f1VarA, d5Var2, d5Var, null);
            y0Var.g0(objY2);
        }
        y0Var.o(false);
        c2.d(mJMusicInfo, list, (di5.p) objY2, y0Var, j2.CTRL_INDEX);
        c2.c(Integer.valueOf(f1VarA.d()), new e0(f1VarA, d5Var2, b1Var, null), y0Var, 64);
        c2.c(Boolean.valueOf(f1VarA.b()), new f0(f1VarA, cVarA, lVar, d5Var2, d5Var, null), y0Var, 64);
        d2.b(a3.f(v1.p.f377778d, 0.0f, 1, null), new m0(a1Var, cVarA, f1VarA, density, u2Var, d5Var2, b1Var, d5Var), y0Var, 6, 0);
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new n0(b1Var, d5Var, lVar, i16);
        }
    }

    public static final void d(d5 musicState, di5.a onMusicClick, d5 originState, di5.a onOriginClick, boolean z16, j1.o oVar, int i16) {
        int i17;
        boolean z17;
        kotlin.jvm.internal.o.g(musicState, "musicState");
        kotlin.jvm.internal.o.g(onMusicClick, "onMusicClick");
        kotlin.jvm.internal.o.g(originState, "originState");
        kotlin.jvm.internal.o.g(onOriginClick, "onOriginClick");
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(-531731082);
        if ((i16 & 14) == 0) {
            i17 = (y0Var.e(musicState) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i16 & 112) == 0) {
            i17 |= y0Var.e(onMusicClick) ? 32 : 16;
        }
        if ((i16 & y61.h.CTRL_INDEX) == 0) {
            i17 |= y0Var.e(originState) ? 256 : 128;
        }
        if ((i16 & 7168) == 0) {
            i17 |= y0Var.e(onOriginClick) ? 2048 : 1024;
        }
        if ((57344 & i16) == 0) {
            i17 |= y0Var.f(z16) ? 16384 : 8192;
        }
        if ((46811 & i17) == 9362 && y0Var.v()) {
            y0Var.O();
        } else {
            Object obj = j1.e1.f275590a;
            z0.p pVar = z0.p.f440844a;
            z0.e eVar = z0.p.f440850g;
            int i18 = v1.t.f377779a1;
            v1.p pVar2 = v1.p.f377778d;
            v1.t tVarF = a2.f(a3.f(pVar2, 0.0f, 1, null), ((a1) y0Var.i(f223601a)).f223341g, 2 * 8);
            y0Var.U(693286680);
            int i19 = v1.d.f377760a;
            o2.s0 s0VarA = n2.a(eVar, v1.a.f377756i, y0Var, 6);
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
            di5.q qVarA = o2.f0.a(tVarF);
            j1.e eVar2 = y0Var.f275858b;
            if (!(eVar2 instanceof j1.e)) {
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
            ((q1.h) qVarA).invoke(new h4(y0Var), y0Var, 0);
            y0Var.U(2058660585);
            y0Var.U(-678309503);
            String strJ = com.tencent.mm.sdk.platformtools.a3.j(R.string.gvy);
            kotlin.jvm.internal.o.f(strJ, "<get-str>(...)");
            int i26 = i17 << 3;
            a(strJ, musicState, onMusicClick, y0Var, (i26 & 112) | (i26 & y61.h.CTRL_INDEX));
            if (z16) {
                y0Var.U(1733175066);
                String strJ2 = com.tencent.mm.sdk.platformtools.a3.j(R.string.gvt);
                kotlin.jvm.internal.o.f(strJ2, "<get-str>(...)");
                int i27 = i17 >> 3;
                a(strJ2, originState, onOriginClick, y0Var, (i27 & y61.h.CTRL_INDEX) | (i27 & 112));
                y0Var.o(false);
                z17 = false;
            } else {
                y0Var.U(1733175263);
                y0Var.U(733328855);
                o2.s0 s0VarC = z0.y.c(v1.a.f377748a, false, y0Var, 0);
                y0Var.U(-1323940314);
                i3.f fVar3 = (i3.f) y0Var.i(g3Var);
                i3.s sVar2 = (i3.s) y0Var.i(g3Var2);
                q4 q4Var2 = (q4) y0Var.i(g3Var3);
                fVar2.getClass();
                di5.q qVarA2 = o2.f0.a(pVar2);
                if (!(eVar2 instanceof j1.e)) {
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
                h5.a(y0Var, s0VarC, pVar3);
                fVar2.getClass();
                h5.a(y0Var, fVar3, pVar4);
                fVar2.getClass();
                h5.a(y0Var, sVar2, pVar5);
                fVar2.getClass();
                h5.a(y0Var, q4Var2, pVar6);
                y0Var.n();
                z17 = false;
                ((q1.h) qVarA2).invoke(new h4(y0Var), y0Var, 0);
                y0Var.U(2058660585);
                y0Var.U(-2137368960);
                y0Var.o(false);
                y0Var.o(false);
                y0Var.o(true);
                y0Var.o(false);
                y0Var.o(false);
                y0Var.o(false);
            }
            y0Var.o(z17);
            y0Var.o(z17);
            y0Var.o(true);
            y0Var.o(z17);
            y0Var.o(z17);
        }
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new o0(musicState, onMusicClick, originState, onOriginClick, z16, i16);
        }
    }

    public static final void e(di5.a onClick, b1 musicState, a1 musicSelectorTheme, di5.q qVar, j1.o oVar, int i16, int i17) {
        kotlin.jvm.internal.o.g(onClick, "onClick");
        kotlin.jvm.internal.o.g(musicState, "musicState");
        kotlin.jvm.internal.o.g(musicSelectorTheme, "musicSelectorTheme");
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(-1030245284);
        if ((i17 & 8) != 0) {
            di5.q qVar2 = b.f223344a;
            qVar = b.f223344a;
        }
        di5.q qVar3 = qVar;
        Object obj = j1.e1.f275590a;
        j1.n1.a(new h3[]{f223601a.b(musicSelectorTheme)}, q1.i.b(y0Var, 549824796, true, new p0(qVar3, onClick, musicState)), y0Var, 56);
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new q0(onClick, musicState, musicSelectorTheme, qVar3, i16, i17);
        }
    }

    public static final void f(MJMusicInfo mjMusicInfo, a1 musicSelectorTheme, di5.a onClick, j1.o oVar, int i16) {
        kotlin.jvm.internal.o.g(mjMusicInfo, "mjMusicInfo");
        kotlin.jvm.internal.o.g(musicSelectorTheme, "musicSelectorTheme");
        kotlin.jvm.internal.o.g(onClick, "onClick");
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(-282212178);
        Object obj = j1.e1.f275590a;
        j1.n1.a(new h3[]{f223601a.b(musicSelectorTheme)}, q1.i.b(y0Var, 1244220398, true, new v0(mjMusicInfo, onClick)), y0Var, 56);
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new w0(mjMusicInfo, musicSelectorTheme, onClick, i16);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void g(float r24, java.lang.String r25, java.lang.String r26, di5.a r27, boolean r28, di5.a r29, j1.o r30, int r31, int r32) {
        /*
            Method dump skipped, instructions count: 438
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: es0.z0.g(float, java.lang.String, java.lang.String, di5.a, boolean, di5.a, j1.o, int, int):void");
    }

    public static final List h(d5 d5Var) {
        return (List) d5Var.getValue();
    }

    public static final void i(di5.q qVar, di5.a aVar, b1 b1Var, j1.o oVar, int i16) {
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(-1934922111);
        Object obj = j1.e1.f275590a;
        a1 a1Var = (a1) y0Var.i(f223601a);
        int i17 = v1.d.f377760a;
        v1.b bVar = v1.a.f377759l;
        int i18 = v1.t.f377779a1;
        v1.p pVar = v1.p.f377778d;
        v1.t tVarF = a3.f(pVar, 0.0f, 1, null);
        y0Var.U(-483455358);
        o2.s0 s0VarA = z0.j0.a(z0.p.f440847d, bVar, y0Var, 48);
        y0Var.U(-1323940314);
        i3.f fVar = (i3.f) y0Var.i(m2.f6320e);
        i3.s sVar = (i3.s) y0Var.i(m2.f6326k);
        q4 q4Var = (q4) y0Var.i(m2.f6330o);
        q2.g.P0.getClass();
        di5.a aVar2 = q2.f.f332387b;
        di5.q qVarA = o2.f0.a(tVarF);
        if (!(y0Var.f275858b instanceof j1.e)) {
            j1.l.a();
            throw null;
        }
        y0Var.X();
        if (y0Var.L) {
            y0Var.j(aVar2);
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
        y0Var.U(-1163856341);
        Object obj2 = z0.m0.f440834a;
        float f16 = 8;
        y1.a(w0.d0.d(a3.i(pVar, 6 * f16, ((float) 2.5d) * f16), false, null, null, aVar, 7, null), e1.f.a(((float) 1.5d) * f16), a1Var.f223335a, 0L, null, 0.0f, q1.i.b(y0Var, -1656103665, true, new r0(a1Var)), y0Var, 1572864, 56);
        y0Var.U(698515284);
        Object objY = y0Var.y();
        int i19 = j1.o.f275753a;
        if (objY == j1.n.f275719a) {
            objY = r4.c("", null, 2, null);
            y0Var.g0(objY);
        }
        u2 u2Var = (u2) objY;
        y0Var.o(false);
        String musicID = ((MJMusicInfo) b1Var.f223351b.getValue()).getMusicID();
        kotlin.jvm.internal.o.f(musicID, "getMusicID(...)");
        u2Var.setValue(musicID);
        qVar.invoke(obj2, y0Var, Integer.valueOf(((i16 << 3) & 112) | 6));
        c(b1Var, u2Var, b1Var.f223352c, y0Var, 56);
        d(b1Var.f223353d, new s0(b1Var), b1Var.f223354e, new t0(b1Var), b1Var.f223358i, y0Var, 0);
        e3.a(a3.g(pVar, 3 * f16), y0Var, 6);
        y0Var.o(false);
        y0Var.o(false);
        y0Var.o(true);
        y0Var.o(false);
        y0Var.o(false);
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new u0(qVar, aVar, b1Var, i16);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void j(com.tencent.maas.model.MJMusicInfo r12, di5.a r13, j1.o r14, int r15) {
        /*
            j1.y0 r14 = (j1.y0) r14
            r0 = -842177017(0xffffffffcdcd6607, float:-4.3075197E8)
            r14.V(r0)
            java.lang.Object r0 = j1.e1.f275590a
            j1.g3 r0 = es0.z0.f223601a
            java.lang.Object r0 = r14.i(r0)
            es0.a1 r0 = (es0.a1) r0
            long r1 = r0.f223336b
            r3 = -1583545460(0xffffffffa19d038c, float:-1.0639673E-18)
            r14.U(r3)
            boolean r1 = r14.d(r1)
            java.lang.Object r2 = r14.y()
            if (r1 != 0) goto L2a
            int r1 = j1.o.f275753a
            java.lang.Object r1 = j1.n.f275719a
            if (r2 != r1) goto L41
        L2a:
            long r3 = r0.f223336b
            r5 = 1065353216(0x3f800000, float:1.0)
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 14
            r10 = 0
            long r1 = a2.y.b(r3, r5, r6, r7, r8, r9, r10)
            a2.y r3 = new a2.y
            r3.<init>(r1)
            r14.g0(r3)
            r2 = r3
        L41:
            a2.y r2 = (a2.y) r2
            long r2 = r2.f779a
            r1 = 0
            r14.o(r1)
            j1.g3 r1 = androidx.compose.ui.platform.a1.f6186a
            r1 = 2
            float r1 = (float) r1
            r4 = 8
            float r4 = (float) r4
            float r1 = r1 * r4
            e1.e r1 = e1.f.a(r1)
            int r5 = v1.t.f377779a1
            v1.p r5 = v1.p.f377778d
            r6 = 4
            float r6 = (float) r6
            float r6 = r6 * r4
            v1.t r5 = z0.a3.g(r5, r6)
            r6 = 21
            float r6 = (float) r6
            float r6 = r6 * r4
            v1.t r4 = z0.a3.j(r5, r6)
            long r5 = r0.f223336b
            float r0 = a2.y.d(r5)
            v1.t r5 = x1.a.a(r4, r0)
            java.lang.String r7 = r12.getSongName()
            r6 = 0
            r8 = 0
            r10 = 5
            r11 = 0
            r9 = r13
            v1.t r0 = w0.d0.d(r5, r6, r7, r8, r9, r10, r11)
            r4 = 0
            r6 = 0
            r7 = 0
            es0.x0 r8 = new es0.x0
            r8.<init>(r12, r2)
            r9 = 83601731(0x4fba943, float:5.916526E-36)
            r10 = 1
            q1.a r8 = q1.i.b(r14, r9, r10, r8)
            r10 = 1572864(0x180000, float:2.204052E-39)
            r11 = 56
            r9 = r14
            h1.y1.a(r0, r1, r2, r4, r6, r7, r8, r9, r10, r11)
            j1.e4 r14 = r14.q()
            if (r14 == 0) goto La7
            es0.y0 r0 = new es0.y0
            r0.<init>(r12, r13, r15)
            j1.k3 r14 = (j1.k3) r14
            r14.f275697d = r0
        La7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: es0.z0.j(com.tencent.maas.model.MJMusicInfo, di5.a, j1.o, int):void");
    }
}
