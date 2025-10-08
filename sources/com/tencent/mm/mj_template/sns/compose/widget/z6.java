package com.tencent.mm.mj_template.sns.compose.widget;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes12.dex */
public abstract class z6 {
    public static final void a(x4 snsTemplateListData, di5.a onClick, j1.o oVar, int i16) {
        int i17;
        j1.y0 y0Var;
        boolean z16;
        long jB;
        kotlin.jvm.internal.o.g(snsTemplateListData, "snsTemplateListData");
        kotlin.jvm.internal.o.g(onClick, "onClick");
        j1.y0 y0Var2 = (j1.y0) oVar;
        y0Var2.V(-1280502112);
        if ((i16 & 14) == 0) {
            i17 = (y0Var2.e(snsTemplateListData) ? 4 : 2) | i16;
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
            Object obj = j1.e1.f275590a;
            boolean zA = snsTemplateListData.f65956b.a();
            int i18 = v1.d.f377760a;
            v1.b bVar = v1.a.f377759l;
            int i19 = v1.t.f377779a1;
            v1.p pVar = v1.p.f377778d;
            v1.t tVarG = z0.a2.g(pVar, is4.a.c(com.tencent.mm.sdk.platformtools.a3.f181960a, is4.a.f(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.aan)), 0.0f, 2, null);
            y0Var2.U(-483455358);
            z0.p pVar2 = z0.p.f440844a;
            o2.s0 s0VarA = z0.j0.a(z0.p.f440847d, bVar, y0Var2, 48);
            y0Var2.U(-1323940314);
            j1.g3 g3Var = androidx.compose.ui.platform.m2.f6320e;
            i3.f fVar = (i3.f) y0Var2.i(g3Var);
            i3.s sVar = (i3.s) y0Var2.i(androidx.compose.ui.platform.m2.f6326k);
            androidx.compose.ui.platform.q4 q4Var = (androidx.compose.ui.platform.q4) y0Var2.i(androidx.compose.ui.platform.m2.f6330o);
            q2.f fVar2 = q2.g.P0;
            fVar2.getClass();
            di5.a aVar = q2.f.f332387b;
            di5.q qVarA = o2.f0.a(tVarG);
            if (!(y0Var2.f275858b instanceof j1.e)) {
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
            fVar2.getClass();
            j1.h5.a(y0Var2, s0VarA, q2.f.f332390e);
            fVar2.getClass();
            j1.h5.a(y0Var2, fVar, q2.f.f332389d);
            fVar2.getClass();
            j1.h5.a(y0Var2, sVar, q2.f.f332391f);
            fVar2.getClass();
            j1.h5.a(y0Var2, q4Var, q2.f.f332392g);
            y0Var2.n();
            ((q1.h) qVarA).invoke(new j1.h4(y0Var2), y0Var2, 0);
            y0Var2.U(2058660585);
            y0Var2.U(-1163856341);
            v1.t tVarH = z0.a3.h(pVar, is4.a.c(com.tencent.mm.sdk.platformtools.a3.f181960a, is4.a.f(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.aal)));
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            y0Var = y0Var2;
            b(tVarH, zA, 0.0f, ct0.a.b(R.color.cb, context), null, 0.0f, 0L, q1.i.b(y0Var2, -1357141178, true, new m5(onClick)), y0Var2, 12582912, 116);
            String strJ = com.tencent.mm.sdk.platformtools.a3.j(R.string.gpc);
            float f16 = 8;
            long jD = ((i3.f) y0Var.i(g3Var)).D(((float) 1.5d) * f16);
            if (zA) {
                y0Var.U(-855378883);
                Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
                kotlin.jvm.internal.o.f(context2, "getContext(...)");
                jB = ct0.a.b(R.color.BW_100_Alpha_0_8, context2);
                z16 = false;
            } else {
                z16 = false;
                y0Var.U(-855378826);
                Context context3 = com.tencent.mm.sdk.platformtools.a3.f181960a;
                kotlin.jvm.internal.o.f(context3, "getContext(...)");
                jB = ct0.a.b(R.color.BW_100_Alpha_0_5, context3);
            }
            y0Var.o(z16);
            long j16 = jB;
            b3.r rVar = b3.r.f11480e;
            b3.r rVar2 = zA ? b3.r.f11481f : b3.r.f11480e;
            v1.t tVarJ = z0.a3.j(z0.a3.g(z0.a2.i(pVar, 0.0f, ((float) 0.5d) * f16, 0.0f, 0.0f, 13, null), ((float) 4.25d) * f16), is4.a.c(com.tencent.mm.sdk.platformtools.a3.f181960a, is4.a.f(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.aao)));
            kotlin.jvm.internal.o.d(strJ);
            h1.v4.c(strJ, tVarJ, j16, jD, null, rVar2, null, 0L, null, new h3.f(3), 0L, 0, false, 2, null, null, y0Var, 3072, 3072, 56784);
            y0Var.o(false);
            y0Var.o(false);
            y0Var.o(true);
            y0Var.o(false);
            y0Var.o(false);
        }
        j1.e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((j1.k3) e4VarQ).f275697d = new n5(snsTemplateListData, onClick, i16);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:161:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:269:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void b(v1.t r30, boolean r31, float r32, long r33, java.lang.String r35, float r36, long r37, di5.p r39, j1.o r40, int r41, int r42) {
        /*
            Method dump skipped, instructions count: 691
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.mj_template.sns.compose.widget.z6.b(v1.t, boolean, float, long, java.lang.String, float, long, di5.p, j1.o, int, int):void");
    }

    public static final void c(j1.o oVar, int i16) throws Resources.NotFoundException {
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(-526103808);
        if (i16 == 0 && y0Var.v()) {
            y0Var.O();
        } else {
            Object obj = j1.e1.f275590a;
            int i17 = v1.t.f377779a1;
            float f16 = 3 * 8;
            v1.t tVarI = z0.a3.i(z0.a2.f(v1.p.f377778d, is4.a.c(com.tencent.mm.sdk.platformtools.a3.f181960a, is4.a.f(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.aan)), f16), 1, f16);
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            v1.t tVarC = w0.b.c(tVarI, ct0.a.b(R.color.BW_100_Alpha_0_8, context), null, 2, null);
            y0Var.U(733328855);
            int i18 = v1.d.f377760a;
            o2.s0 s0VarC = z0.y.c(v1.a.f377748a, false, y0Var, 0);
            y0Var.U(-1323940314);
            i3.f fVar = (i3.f) y0Var.i(androidx.compose.ui.platform.m2.f6320e);
            i3.s sVar = (i3.s) y0Var.i(androidx.compose.ui.platform.m2.f6326k);
            androidx.compose.ui.platform.q4 q4Var = (androidx.compose.ui.platform.q4) y0Var.i(androidx.compose.ui.platform.m2.f6330o);
            q2.f fVar2 = q2.g.P0;
            fVar2.getClass();
            di5.a aVar = q2.f.f332387b;
            di5.q qVarA = o2.f0.a(tVarC);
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
            j1.h5.a(y0Var, s0VarC, q2.f.f332390e);
            fVar2.getClass();
            j1.h5.a(y0Var, fVar, q2.f.f332389d);
            fVar2.getClass();
            j1.h5.a(y0Var, sVar, q2.f.f332391f);
            fVar2.getClass();
            j1.h5.a(y0Var, q4Var, q2.f.f332392g);
            y0Var.n();
            ((q1.h) qVarA).invoke(new j1.h4(y0Var), y0Var, 0);
            y0Var.U(2058660585);
            y0Var.U(-2137368960);
            y0Var.o(false);
            y0Var.o(false);
            y0Var.o(true);
            y0Var.o(false);
            y0Var.o(false);
        }
        j1.e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((j1.k3) e4VarQ).f275697d = new w5(i16);
        }
    }

    public static final void d(j1.o oVar, int i16) throws Resources.NotFoundException {
        j1.y0 y0Var;
        j1.y0 y0Var2 = (j1.y0) oVar;
        y0Var2.V(-1129063645);
        if (i16 == 0 && y0Var2.v()) {
            y0Var2.O();
            y0Var = y0Var2;
        } else {
            Object obj = j1.e1.f275590a;
            int i17 = v1.d.f377760a;
            v1.b bVar = v1.a.f377759l;
            int i18 = v1.t.f377779a1;
            v1.p pVar = v1.p.f377778d;
            v1.t tVarB = u2.s.b(z0.a2.g(pVar, is4.a.c(com.tencent.mm.sdk.platformtools.a3.f181960a, is4.a.f(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.aan)), 0.0f, 2, null), true, x5.f66212d);
            y0Var2.U(-483455358);
            z0.p pVar2 = z0.p.f440844a;
            o2.s0 s0VarA = z0.j0.a(z0.p.f440847d, bVar, y0Var2, 48);
            y0Var2.U(-1323940314);
            j1.g3 g3Var = androidx.compose.ui.platform.m2.f6320e;
            i3.f fVar = (i3.f) y0Var2.i(g3Var);
            i3.s sVar = (i3.s) y0Var2.i(androidx.compose.ui.platform.m2.f6326k);
            androidx.compose.ui.platform.q4 q4Var = (androidx.compose.ui.platform.q4) y0Var2.i(androidx.compose.ui.platform.m2.f6330o);
            q2.f fVar2 = q2.g.P0;
            fVar2.getClass();
            di5.a aVar = q2.f.f332387b;
            di5.q qVarA = o2.f0.a(tVarB);
            if (!(y0Var2.f275858b instanceof j1.e)) {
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
            fVar2.getClass();
            j1.h5.a(y0Var2, s0VarA, q2.f.f332390e);
            fVar2.getClass();
            j1.h5.a(y0Var2, fVar, q2.f.f332389d);
            fVar2.getClass();
            j1.h5.a(y0Var2, sVar, q2.f.f332391f);
            fVar2.getClass();
            j1.h5.a(y0Var2, q4Var, q2.f.f332392g);
            y0Var2.n();
            ((q1.h) qVarA).invoke(new j1.h4(y0Var2), y0Var2, 0);
            y0Var2.U(2058660585);
            y0Var2.U(-1163856341);
            v1.t tVarH = z0.a3.h(pVar, is4.a.c(com.tencent.mm.sdk.platformtools.a3.f181960a, is4.a.f(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.aal)));
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            long jB = ct0.a.b(R.color.BW_100_Alpha_0_1_2, context);
            di5.p pVar3 = n0.f66003a;
            b(tVarH, false, 0.0f, jB, null, 0.0f, 0L, n0.f66003a, y0Var2, 12582912, 118);
            float f16 = 8;
            h1.v4.c("", z0.a3.g(z0.a2.i(pVar, 0.0f, ((float) 0.75d) * f16, 0.0f, 0.0f, 13, null), ((float) 4.25d) * f16), 0L, ((i3.f) y0Var2.i(g3Var)).D(((float) 1.5d) * f16), null, null, null, 0L, null, new h3.f(3), 0L, 0, false, 2, null, null, y0Var2, 3126, 3072, 56820);
            y0Var = y0Var2;
            y0Var.o(false);
            y0Var.o(false);
            y0Var.o(true);
            y0Var.o(false);
            y0Var.o(false);
        }
        j1.e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((j1.k3) e4VarQ).f275697d = new y5(i16);
        }
    }

    public static final void e(di5.l lVar, j1.o oVar, int i16) {
        int i17;
        j1.q4 q4Var;
        j1.y0 y0Var;
        j1.y0 y0Var2 = (j1.y0) oVar;
        y0Var2.V(683136200);
        if ((i16 & 14) == 0) {
            i17 = (y0Var2.e(lVar) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i17 & 11) == 2 && y0Var2.v()) {
            y0Var2.O();
            y0Var = y0Var2;
        } else {
            Object obj = j1.e1.f275590a;
            v1.b bVar = v1.a.f377759l;
            v1.p pVar = v1.p.f377778d;
            v1.t tVarB = u2.s.b(z0.a2.g(pVar, is4.a.c(com.tencent.mm.sdk.platformtools.a3.f181960a, is4.a.f(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.aan)), 0.0f, 2, null), true, z5.f66247d);
            y0Var2.U(-483455358);
            o2.s0 s0VarA = z0.j0.a(z0.p.f440847d, bVar, y0Var2, 48);
            y0Var2.U(-1323940314);
            j1.g3 g3Var = androidx.compose.ui.platform.m2.f6320e;
            i3.f fVar = (i3.f) y0Var2.i(g3Var);
            i3.s sVar = (i3.s) y0Var2.i(androidx.compose.ui.platform.m2.f6326k);
            androidx.compose.ui.platform.q4 q4Var2 = (androidx.compose.ui.platform.q4) y0Var2.i(androidx.compose.ui.platform.m2.f6330o);
            q2.g.P0.getClass();
            di5.a aVar = q2.f.f332387b;
            di5.q qVarA = o2.f0.a(tVarB);
            if (!(y0Var2.f275858b instanceof j1.e)) {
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
            j1.h5.a(y0Var2, s0VarA, q2.f.f332390e);
            j1.h5.a(y0Var2, fVar, q2.f.f332389d);
            j1.h5.a(y0Var2, sVar, q2.f.f332391f);
            j1.h5.a(y0Var2, q4Var2, q2.f.f332392g);
            y0Var2.n();
            ((q1.h) qVarA).invoke(new j1.h4(y0Var2), y0Var2, 0);
            y0Var2.U(2058660585);
            y0Var2.U(-1163856341);
            v1.t tVarH = z0.a3.h(pVar, is4.a.c(com.tencent.mm.sdk.platformtools.a3.f181960a, is4.a.f(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.aal)));
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            b(tVarH, false, 0.0f, ct0.a.b(R.color.z, context), null, 0.0f, 0L, q1.i.b(y0Var2, -409804562, true, new c6(lVar)), y0Var2, 12582912, 118);
            y0Var2.U(-1933240619);
            Object objY = y0Var2.y();
            Object obj2 = j1.n.f275719a;
            if (objY == obj2) {
                q4Var = null;
                objY = j1.r4.c(Boolean.FALSE, null, 2, null);
                y0Var2.g0(objY);
            } else {
                q4Var = null;
            }
            j1.u2 u2Var = (j1.u2) objY;
            y0Var2.o(false);
            y0Var2.U(-1933240560);
            Object objY2 = y0Var2.y();
            if (objY2 == obj2) {
                objY2 = j1.r4.c(Double.valueOf(1.5d), q4Var, 2, q4Var);
                y0Var2.g0(objY2);
            }
            j1.u2 u2Var2 = (j1.u2) objY2;
            y0Var2.o(false);
            String strJ = com.tencent.mm.sdk.platformtools.a3.j(R.string.g6x);
            float f16 = 8;
            long jD = ((i3.f) y0Var2.i(g3Var)).D(((float) ((Number) u2Var2.getValue()).doubleValue()) * f16);
            Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            long jB = ct0.a.b(R.color.BW_100_Alpha_0_5, context2);
            v1.t tVarJ = z0.a3.j(z0.a3.g(z0.a2.i(pVar, 0.0f, ((float) 0.75d) * f16, 0.0f, 0.0f, 13, null), ((float) 4.25d) * f16), is4.a.c(com.tencent.mm.sdk.platformtools.a3.f181960a, is4.a.f(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.aao)));
            y0Var2.U(-1933240093);
            boolean zE = y0Var2.e(u2Var);
            Object objY3 = y0Var2.y();
            if (zE || objY3 == obj2) {
                objY3 = new d6(u2Var);
                y0Var2.g0(objY3);
            }
            y0Var2.o(false);
            v1.t tVarC = x1.j.c(tVarJ, (di5.l) objY3);
            kotlin.jvm.internal.o.d(strJ);
            h3.f fVar2 = new h3.f(3);
            y0Var2.U(-1933239994);
            boolean zE2 = y0Var2.e(u2Var2) | y0Var2.e(u2Var);
            Object objY4 = y0Var2.y();
            if (zE2 || objY4 == obj2) {
                objY4 = new e6(u2Var2, u2Var);
                y0Var2.g0(objY4);
            }
            y0Var2.o(false);
            y0Var = y0Var2;
            h1.v4.c(strJ, tVarC, jB, jD, null, null, null, 0L, null, fVar2, 0L, 0, false, 0, (di5.l) objY4, null, y0Var, 0, 24576, 48624);
            y0Var.o(false);
            y0Var.o(false);
            y0Var.o(true);
            y0Var.o(false);
            y0Var.o(false);
        }
        j1.e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((j1.k3) e4VarQ).f275697d = new f6(lVar, i16);
        }
    }

    public static final void f(di5.a aVar, j1.o oVar, int i16) throws Resources.NotFoundException {
        int i17;
        j1.y0 y0Var;
        j1.y0 y0Var2 = (j1.y0) oVar;
        y0Var2.V(70243466);
        if ((i16 & 14) == 0) {
            i17 = (y0Var2.e(aVar) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i17 & 11) == 2 && y0Var2.v()) {
            y0Var2.O();
            y0Var = y0Var2;
        } else {
            Object obj = j1.e1.f275590a;
            e1.e eVarA = e1.f.a(is4.a.c(com.tencent.mm.sdk.platformtools.a3.f181960a, is4.a.f(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.aam)));
            int i18 = v1.d.f377760a;
            v1.b bVar = v1.a.f377759l;
            int i19 = v1.t.f377779a1;
            v1.p pVar = v1.p.f377778d;
            float f16 = 8;
            v1.t tVarB = u2.s.b(z0.v1.a(z0.a2.g(pVar, is4.a.c(com.tencent.mm.sdk.platformtools.a3.f181960a, is4.a.f(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.c8)), 0.0f, 2, null), 0, ((float) 0.5d) * f16), true, g6.f65864d);
            y0Var2.U(-483455358);
            z0.p pVar2 = z0.p.f440844a;
            o2.s0 s0VarA = z0.j0.a(z0.p.f440847d, bVar, y0Var2, 48);
            y0Var2.U(-1323940314);
            j1.g3 g3Var = androidx.compose.ui.platform.m2.f6320e;
            i3.f fVar = (i3.f) y0Var2.i(g3Var);
            j1.g3 g3Var2 = androidx.compose.ui.platform.m2.f6326k;
            i3.s sVar = (i3.s) y0Var2.i(g3Var2);
            j1.g3 g3Var3 = androidx.compose.ui.platform.m2.f6330o;
            androidx.compose.ui.platform.q4 q4Var = (androidx.compose.ui.platform.q4) y0Var2.i(g3Var3);
            q2.f fVar2 = q2.g.P0;
            fVar2.getClass();
            di5.a aVar2 = q2.f.f332387b;
            di5.q qVarA = o2.f0.a(tVarB);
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
            di5.p pVar3 = q2.f.f332390e;
            j1.h5.a(y0Var2, s0VarA, pVar3);
            fVar2.getClass();
            di5.p pVar4 = q2.f.f332389d;
            j1.h5.a(y0Var2, fVar, pVar4);
            fVar2.getClass();
            di5.p pVar5 = q2.f.f332391f;
            j1.h5.a(y0Var2, sVar, pVar5);
            fVar2.getClass();
            di5.p pVar6 = q2.f.f332392g;
            j1.h5.a(y0Var2, q4Var, pVar6);
            y0Var2.n();
            ((q1.h) qVarA).invoke(new j1.h4(y0Var2), y0Var2, 0);
            y0Var2.U(2058660585);
            y0Var2.U(-1163856341);
            v1.d dVar = v1.a.f377751d;
            v1.t tVarD = w0.d0.d(x1.d.a(z0.a3.h(pVar, is4.a.c(com.tencent.mm.sdk.platformtools.a3.f181960a, is4.a.f(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.aao))), eVarA), false, null, null, aVar, 7, null);
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            v1.t tVarC = w0.b.c(tVarD, ct0.a.b(R.color.a6g, context), null, 2, null);
            y0Var2.U(733328855);
            o2.s0 s0VarC = z0.y.c(dVar, false, y0Var2, 6);
            y0Var2.U(-1323940314);
            i3.f fVar3 = (i3.f) y0Var2.i(g3Var);
            i3.s sVar2 = (i3.s) y0Var2.i(g3Var2);
            androidx.compose.ui.platform.q4 q4Var2 = (androidx.compose.ui.platform.q4) y0Var2.i(g3Var3);
            fVar2.getClass();
            di5.q qVarA2 = o2.f0.a(tVarC);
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
            j1.h5.a(y0Var2, s0VarC, pVar3);
            fVar2.getClass();
            j1.h5.a(y0Var2, fVar3, pVar4);
            fVar2.getClass();
            j1.h5.a(y0Var2, sVar2, pVar5);
            fVar2.getClass();
            j1.h5.a(y0Var2, q4Var2, pVar6);
            y0Var2.n();
            ((q1.h) qVarA2).invoke(new j1.h4(y0Var2), y0Var2, 0);
            y0Var2.U(2058660585);
            y0Var2.U(-2137368960);
            Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            y0Var = y0Var2;
            w0.q1.a(ct0.a.a(R.raw.icons_filled_arrow, ct0.a.b(R.color.BW_100_Alpha_0_8, context2), y0Var2, 0), null, u2.s.a(z0.a3.i(pVar, is4.a.c(com.tencent.mm.sdk.platformtools.a3.f181960a, is4.a.f(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.c9)), is4.a.c(com.tencent.mm.sdk.platformtools.a3.f181960a, is4.a.f(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.cz))), h6.f65876d), null, null, 0.0f, null, y0Var, 56, 120);
            y0Var.o(false);
            y0Var.o(false);
            y0Var.o(true);
            y0Var.o(false);
            y0Var.o(false);
            String strJ = com.tencent.mm.sdk.platformtools.a3.j(R.string.ju2);
            long jD = ((i3.f) y0Var.i(g3Var)).D(((float) 1.5d) * f16);
            Context context3 = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context3, "getContext(...)");
            long jB = ct0.a.b(R.color.BW_100_Alpha_0_5, context3);
            int i26 = v1.t.f377779a1;
            v1.t tVarI = z0.a2.i(pVar, 0.0f, 1 * f16, 0.0f, 0.0f, 13, null);
            kotlin.jvm.internal.o.d(strJ);
            h1.v4.c(strJ, tVarI, jB, jD, null, null, null, 0L, null, new h3.f(3), 0L, 0, false, 0, null, null, y0Var, 3120, 0, 65008);
            y0Var.o(false);
            y0Var.o(false);
            y0Var.o(true);
            y0Var.o(false);
            y0Var.o(false);
            Object obj2 = j1.e1.f275590a;
        }
        j1.e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((j1.k3) e4VarQ).f275697d = new i6(aVar, i16);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void g(com.tencent.mm.mj_template.sns.compose.widget.j5 r31, java.lang.String r32, di5.a r33, j1.o r34, int r35, int r36) {
        /*
            Method dump skipped, instructions count: 625
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.mj_template.sns.compose.widget.z6.g(com.tencent.mm.mj_template.sns.compose.widget.j5, java.lang.String, di5.a, j1.o, int, int):void");
    }

    public static final void h(l7 snsTemplateListState, a1.f1 lazyListState, v1.t tVar, j1.o oVar, int i16, int i17) {
        v1.t tVar2;
        kotlin.jvm.internal.o.g(snsTemplateListState, "snsTemplateListState");
        kotlin.jvm.internal.o.g(lazyListState, "lazyListState");
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(-2114682211);
        if ((i17 & 4) != 0) {
            int i18 = v1.t.f377779a1;
            tVar2 = v1.p.f377778d;
        } else {
            tVar2 = tVar;
        }
        Object obj = j1.e1.f275590a;
        List listB = snsTemplateListState.b();
        j1.c2.d(Integer.valueOf(lazyListState.d()), listB, new o6(snsTemplateListState, lazyListState, null), y0Var, 576);
        j1.c2.d(Boolean.valueOf(snsTemplateListState.f65981u), listB, new p6(snsTemplateListState, lazyListState, null), y0Var, 576);
        a1.f.b(z0.a3.f(tVar2, 0.0f, 1, null), lazyListState, z0.a2.b(((float) 0.75d) * 8, 0.0f, 2, null), false, null, null, null, false, new v6(listB, snsTemplateListState), y0Var, (i16 & 112) | 384, 248);
        j1.e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((j1.k3) e4VarQ).f275697d = new w6(snsTemplateListState, lazyListState, tVar2, i16, i17);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:117:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void i(float r19, a2.a1 r20, long r21, v1.t r23, j1.o r24, int r25, int r26) {
        /*
            Method dump skipped, instructions count: 229
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.mj_template.sns.compose.widget.z6.i(float, a2.a1, long, v1.t, j1.o, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void j(v1.t r28, java.lang.String r29, j1.o r30, int r31, int r32) {
        /*
            Method dump skipped, instructions count: 454
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.mj_template.sns.compose.widget.z6.j(v1.t, java.lang.String, j1.o, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x00c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void k(com.tencent.mm.mj_template.sns.compose.widget.l5 r7, di5.l r8, di5.l r9, di5.a r10, j1.o r11, int r12) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 360
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.mj_template.sns.compose.widget.z6.k(com.tencent.mm.mj_template.sns.compose.widget.l5, di5.l, di5.l, di5.a, j1.o, int):void");
    }
}
