package com.tencent.mm.mj_template.sns.compose.widget;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.tinker.loader.shareutil.ShareElfFile;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes12.dex */
public abstract class n2 {
    public static final void a(androidx.lifecycle.y yVar, di5.p onEvent, j1.o oVar, int i16, int i17) {
        kotlin.jvm.internal.o.g(onEvent, "onEvent");
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(-992749423);
        int i18 = i17 & 1;
        int i19 = i18 != 0 ? i16 | 2 : i16;
        if ((i17 & 2) != 0) {
            i19 |= 48;
        } else if ((i16 & 112) == 0) {
            i19 |= y0Var.e(onEvent) ? 32 : 16;
        }
        if (i18 == 1 && (i19 & 91) == 18 && y0Var.v()) {
            y0Var.O();
        } else {
            y0Var.Q();
            if ((i16 & 1) != 0 && !y0Var.u()) {
                y0Var.O();
            } else if (i18 != 0) {
                yVar = (androidx.lifecycle.y) y0Var.i(androidx.compose.ui.platform.a1.f6189d);
            }
            y0Var.p();
            Object obj = j1.e1.f275590a;
            j1.c2.a(yVar, new g1(yVar, onEvent), y0Var, 8);
        }
        j1.e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((j1.k3) e4VarQ).f275697d = new h1(yVar, onEvent, i16, i17);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void b(es0.a1 r16, com.tencent.mm.mj_template.sns.compose.widget.t2 r17, kotlinx.coroutines.x0 r18, com.tencent.mm.mj_template.sns.compose.widget.t0 r19, di5.p r20, di5.a r21, di5.l r22, j1.o r23, int r24) {
        /*
            r1 = r16
            r2 = r17
            r3 = r18
            r10 = r20
            java.lang.String r0 = "musicSelectorTheme"
            kotlin.jvm.internal.o.g(r1, r0)
            java.lang.String r0 = "scene"
            kotlin.jvm.internal.o.g(r2, r0)
            java.lang.String r0 = "scope"
            kotlin.jvm.internal.o.g(r3, r0)
            java.lang.String r0 = "muteMusic"
            kotlin.jvm.internal.o.g(r10, r0)
            java.lang.String r0 = "onCancelClick"
            r11 = r21
            kotlin.jvm.internal.o.g(r11, r0)
            java.lang.String r0 = "onConfirmClick"
            r12 = r22
            kotlin.jvm.internal.o.g(r12, r0)
            r0 = r23
            j1.y0 r0 = (j1.y0) r0
            r4 = 1703801570(0x658df2e2, float:8.379176E22)
            r0.V(r4)
            java.lang.Object r4 = j1.e1.f275590a
            r4 = 1043813919(0x3e37561f, float:0.17903946)
            r0.U(r4)
            boolean r4 = r0.e(r2)
            java.lang.Object r5 = r0.y()
            if (r4 != 0) goto L50
            int r4 = j1.o.f275753a
            java.lang.Object r4 = j1.n.f275719a
            if (r5 != r4) goto L4d
            goto L50
        L4d:
            r13 = r19
            goto L5a
        L50:
            com.tencent.mm.mj_template.sns.compose.widget.s2 r5 = new com.tencent.mm.mj_template.sns.compose.widget.s2
            r13 = r19
            r5.<init>(r3, r2, r10, r13)
            r0.g0(r5)
        L5a:
            r6 = r5
            com.tencent.mm.mj_template.sns.compose.widget.s2 r6 = (com.tencent.mm.mj_template.sns.compose.widget.s2) r6
            r4 = 0
            r0.o(r4)
            androidx.compose.ui.platform.n3 r5 = androidx.compose.ui.platform.n3.f6346a
            androidx.compose.ui.platform.b4 r5 = r5.a(r0, r4)
            com.tencent.mm.mj_template.sns.compose.widget.z1 r7 = new com.tencent.mm.mj_template.sns.compose.widget.z1
            r7.<init>(r6)
            r8 = 0
            r14 = 1
            a(r8, r7, r0, r4, r14)
            j1.g3 r4 = es0.z0.f223601a
            j1.h3 r4 = r4.b(r1)
            j1.h3[] r15 = new j1.h3[]{r4}
            com.tencent.mm.mj_template.sns.compose.widget.c2 r9 = new com.tencent.mm.mj_template.sns.compose.widget.c2
            r4 = r9
            r7 = r21
            r8 = r20
            r1 = r9
            r9 = r22
            r4.<init>(r5, r6, r7, r8, r9)
            r4 = -1602431070(0xffffffffa07cd7a2, float:-2.1416577E-19)
            q1.a r1 = q1.i.b(r0, r4, r14, r1)
            r4 = 56
            j1.n1.a(r15, r1, r0, r4)
            j1.e4 r9 = r0.q()
            if (r9 == 0) goto Lb4
            com.tencent.mm.mj_template.sns.compose.widget.d2 r14 = new com.tencent.mm.mj_template.sns.compose.widget.d2
            r0 = r14
            r1 = r16
            r2 = r17
            r3 = r18
            r4 = r19
            r5 = r20
            r6 = r21
            r7 = r22
            r8 = r24
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            j1.k3 r9 = (j1.k3) r9
            r9.f275697d = r14
        Lb4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.mj_template.sns.compose.widget.n2.b(es0.a1, com.tencent.mm.mj_template.sns.compose.widget.t2, kotlinx.coroutines.x0, com.tencent.mm.mj_template.sns.compose.widget.t0, di5.p, di5.a, di5.l, j1.o, int):void");
    }

    public static final void c(String str, j1.o oVar, int i16) {
        int i17;
        j1.y0 y0Var;
        j1.y0 y0Var2 = (j1.y0) oVar;
        y0Var2.V(617247122);
        if ((i16 & 14) == 0) {
            i17 = (y0Var2.e(str) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i17 & 11) == 2 && y0Var2.v()) {
            y0Var2.O();
            y0Var = y0Var2;
        } else {
            Object obj = j1.e1.f275590a;
            long jD = ((i3.f) y0Var2.i(androidx.compose.ui.platform.m2.f6320e)).D(is4.a.c(com.tencent.mm.sdk.platformtools.a3.f181960a, is4.a.f(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.k)));
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            long jB = ct0.a.b(R.color.ab0, context);
            int i18 = v1.t.f377779a1;
            y0Var = y0Var2;
            h1.v4.c(str, z0.a2.i(v1.p.f377778d, 0.0f, 6 * 8, 0.0f, 0.0f, 13, null), jB, jD, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, y0Var, (i17 & 14) | 48, 0, 65520);
        }
        j1.e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((j1.k3) e4VarQ).f275697d = new i1(str, i16);
        }
    }

    public static final void d(j1.o oVar, int i16) {
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(1777298792);
        if (i16 == 0 && y0Var.v()) {
            y0Var.O();
        } else {
            Object obj = j1.e1.f275590a;
            v1.b bVar = v1.a.f377759l;
            v1.p pVar = v1.p.f377778d;
            v1.t tVarF = z0.a3.f(pVar, 0.0f, 1, null);
            kotlin.jvm.internal.o.g(tVarF, "<this>");
            v1.t tVarI = z0.a2.i(tVarF.p(z0.a3.f440729b), 0.0f, 14 * 8, 0.0f, 0.0f, 13, null);
            y0Var.U(-483455358);
            o2.s0 s0VarA = z0.j0.a(z0.p.f440847d, bVar, y0Var, 48);
            y0Var.U(-1323940314);
            j1.g3 g3Var = androidx.compose.ui.platform.m2.f6320e;
            i3.f fVar = (i3.f) y0Var.i(g3Var);
            j1.g3 g3Var2 = androidx.compose.ui.platform.m2.f6326k;
            i3.s sVar = (i3.s) y0Var.i(g3Var2);
            j1.g3 g3Var3 = androidx.compose.ui.platform.m2.f6330o;
            androidx.compose.ui.platform.q4 q4Var = (androidx.compose.ui.platform.q4) y0Var.i(g3Var3);
            q2.g.P0.getClass();
            di5.a aVar = q2.f.f332387b;
            di5.q qVarA = o2.f0.a(tVarI);
            boolean z16 = y0Var.f275858b instanceof j1.e;
            if (!z16) {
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
            di5.p pVar2 = q2.f.f332390e;
            j1.h5.a(y0Var, s0VarA, pVar2);
            di5.p pVar3 = q2.f.f332389d;
            j1.h5.a(y0Var, fVar, pVar3);
            di5.p pVar4 = q2.f.f332391f;
            j1.h5.a(y0Var, sVar, pVar4);
            di5.p pVar5 = q2.f.f332392g;
            j1.h5.a(y0Var, q4Var, pVar5);
            y0Var.n();
            ((q1.h) qVarA).invoke(new j1.h4(y0Var), y0Var, 0);
            y0Var.U(2058660585);
            y0Var.U(-1163856341);
            z0.m0 m0Var = z0.m0.f440834a;
            v1.t tVarA = z0.k0.a(m0Var, pVar, 0.3f, false, 2, null);
            y0Var.U(733328855);
            v1.d dVar = v1.a.f377748a;
            o2.s0 s0VarC = z0.y.c(dVar, false, y0Var, 0);
            y0Var.U(-1323940314);
            i3.f fVar2 = (i3.f) y0Var.i(g3Var);
            i3.s sVar2 = (i3.s) y0Var.i(g3Var2);
            androidx.compose.ui.platform.q4 q4Var2 = (androidx.compose.ui.platform.q4) y0Var.i(g3Var3);
            di5.q qVarA2 = o2.f0.a(tVarA);
            if (!z16) {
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
            j1.h5.a(y0Var, s0VarC, pVar2);
            j1.h5.a(y0Var, fVar2, pVar3);
            j1.h5.a(y0Var, sVar2, pVar4);
            j1.h5.a(y0Var, q4Var2, pVar5);
            y0Var.n();
            ((q1.h) qVarA2).invoke(new j1.h4(y0Var), y0Var, 0);
            y0Var.U(2058660585);
            y0Var.U(-2137368960);
            y0Var.o(false);
            y0Var.o(false);
            y0Var.o(true);
            y0Var.o(false);
            y0Var.o(false);
            et0.e.a(null, null, null, y0Var, 0, 7);
            v1.t tVarA2 = z0.k0.a(m0Var, pVar, 0.7f, false, 2, null);
            y0Var.U(733328855);
            o2.s0 s0VarC2 = z0.y.c(dVar, false, y0Var, 0);
            y0Var.U(-1323940314);
            i3.f fVar3 = (i3.f) y0Var.i(g3Var);
            i3.s sVar3 = (i3.s) y0Var.i(g3Var2);
            androidx.compose.ui.platform.q4 q4Var3 = (androidx.compose.ui.platform.q4) y0Var.i(g3Var3);
            di5.q qVarA3 = o2.f0.a(tVarA2);
            if (!z16) {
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
            j1.h5.a(y0Var, s0VarC2, pVar2);
            j1.h5.a(y0Var, fVar3, pVar3);
            j1.h5.a(y0Var, sVar3, pVar4);
            j1.h5.a(y0Var, q4Var3, pVar5);
            y0Var.n();
            ((q1.h) qVarA3).invoke(new j1.h4(y0Var), y0Var, 0);
            y0Var.U(2058660585);
            y0Var.U(-2137368960);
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
        j1.e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((j1.k3) e4VarQ).f275697d = new j1(i16);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:182:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:203:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void e(float r29, java.lang.String r30, java.lang.String r31, di5.a r32, boolean r33, java.lang.String r34, di5.a r35, j1.o r36, int r37, int r38) {
        /*
            Method dump skipped, instructions count: 491
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.mj_template.sns.compose.widget.n2.e(float, java.lang.String, java.lang.String, di5.a, boolean, java.lang.String, di5.a, j1.o, int, int):void");
    }

    public static final void f(s2 s2Var, j1.o oVar, int i16) {
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(-1769087608);
        Object obj = j1.e1.f275590a;
        kotlinx.coroutines.flow.j jVar = (kotlinx.coroutines.flow.j) ((j1.p4) s2Var.f66126q).getValue();
        y0Var.U(-112840763);
        androidx.paging.compose.e eVarA = jVar == null ? null : androidx.paging.compose.j.a(jVar, y0Var, 8);
        y0Var.o(false);
        if (eVarA == null) {
            j1.e4 e4VarQ = y0Var.q();
            if (e4VarQ != null) {
                ((j1.k3) e4VarQ).f275697d = new y1(s2Var, i16);
                return;
            }
            return;
        }
        float density = ((i3.f) y0Var.i(androidx.compose.ui.platform.m2.f6320e)).getDensity();
        y0Var.U(-112840655);
        Object objY = y0Var.y();
        if (objY == j1.n.f275719a) {
            objY = j1.r4.c(null, null, 2, null);
            y0Var.g0(objY);
        }
        j1.u2 u2Var = (j1.u2) objY;
        y0Var.o(false);
        j1.c2.c(eVarA.d().f441395a, new n1(eVarA, u2Var, null), y0Var, 72);
        v1.t tVarG = z0.a2.g(z0.a3.f(v1.p.f377778d, 0.0f, 1, null), 0.0f, is4.a.c(com.tencent.mm.sdk.platformtools.a3.f181960a, is4.a.f(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.hf)), 1, null);
        boolean z16 = ((di5.a) u2Var.getValue()) != null;
        di5.a aVar = (di5.a) u2Var.getValue();
        if (aVar == null) {
            aVar = o1.f66031d;
        }
        o2.d2.b(w0.d0.d(tVarG, z16, null, null, aVar, 6, null), new w1(density, s2Var, eVarA), y0Var, 0, 0);
        j1.e4 e4VarQ2 = y0Var.q();
        if (e4VarQ2 != null) {
            ((j1.k3) e4VarQ2).f275697d = new x1(s2Var, i16);
        }
    }

    public static final void g(s2 s2Var, j1.o oVar, int i16) throws Resources.NotFoundException {
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(-2108222352);
        Object obj = j1.e1.f275590a;
        androidx.compose.ui.platform.b4 b4VarA = androidx.compose.ui.platform.n3.f6346a.a(y0Var, 0);
        j1.u2 u2Var = (j1.u2) s1.g.a(new Object[0], null, null, l2.f65947d, y0Var, 3080, 6);
        y0Var.U(-25994457);
        Object objY = y0Var.y();
        if (objY == j1.n.f275719a) {
            objY = new y1.d0();
            y0Var.g0(objY);
        }
        y1.d0 d0Var = (y1.d0) objY;
        y0Var.o(false);
        v1.t tVarA = x1.d.a(z0.a3.f(v1.p.f377778d, 0.0f, 1, null), e1.f.a(10));
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        v1.t tVarA2 = y1.g0.a(w0.b.c(tVarA, ct0.a.b(R.color.BW_100_Alpha_0_1, context), null, 2, null), d0Var);
        String str = (String) u2Var.getValue();
        f1.j2 j2Var = new f1.j2(0, false, 1, 3, 3, null);
        e2 e2Var = new e2(s2Var, b4VarA, u2Var);
        f1.i2 i2Var = new f1.i2(e2Var, e2Var, e2Var, e2Var, e2Var, e2Var);
        long jD = ((i3.f) y0Var.i(androidx.compose.ui.platform.m2.f6320e)).D(is4.a.c(com.tencent.mm.sdk.platformtools.a3.f181960a, is4.a.f(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.k)));
        Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        w2.o1 o1Var = new w2.o1(ct0.a.b(R.color.a9z, context2), jD, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 0L, null, 262140, null);
        Context context3 = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context3, "getContext(...)");
        f1.k.a(str, new f2(s2Var, u2Var), tVarA2, false, false, o1Var, j2Var, i2Var, true, 0, null, null, null, new a2.e1(ct0.a.b(R.color.aaq, context3), null), q1.i.b(y0Var, 1741349113, true, new h2(u2Var)), y0Var, 100663296, 24576, 7704);
        j1.c2.c(oh5.f0.f319900a, new j2(d0Var, null), y0Var, 70);
        j1.e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((j1.k3) e4VarQ).f275697d = new k2(s2Var, i16);
        }
    }

    public static final void h(String str, di5.a aVar, di5.a aVar2, j1.o oVar, int i16) {
        int i17;
        j1.y0 y0Var;
        int i18;
        di5.a aVar3;
        j1.y0 y0Var2 = (j1.y0) oVar;
        y0Var2.V(-721510651);
        if ((i16 & 14) == 0) {
            i17 = (y0Var2.e(str) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i16 & 112) == 0) {
            i17 |= y0Var2.e(aVar) ? 32 : 16;
        }
        if ((i16 & y61.h.CTRL_INDEX) == 0) {
            i17 |= y0Var2.e(aVar2) ? 256 : 128;
        }
        int i19 = i17;
        if ((i19 & 731) == 146 && y0Var2.v()) {
            y0Var2.O();
            y0Var = y0Var2;
            i18 = i16;
            aVar3 = aVar2;
        } else {
            Object obj = j1.e1.f275590a;
            z0.e eVar = z0.p.f440850g;
            int i26 = v1.d.f377760a;
            v1.c cVar = v1.a.f377757j;
            int i27 = v1.t.f377779a1;
            v1.p pVar = v1.p.f377778d;
            v1.t tVarG = z0.a2.g(z0.a3.f(pVar, 0.0f, 1, null), 0.0f, is4.a.c(com.tencent.mm.sdk.platformtools.a3.f181960a, is4.a.f(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.j)), 1, null);
            y0Var2.U(693286680);
            o2.s0 s0VarA = z0.n2.a(eVar, cVar, y0Var2, 54);
            y0Var2.U(-1323940314);
            j1.g3 g3Var = androidx.compose.ui.platform.m2.f6320e;
            i3.f fVar = (i3.f) y0Var2.i(g3Var);
            i3.s sVar = (i3.s) y0Var2.i(androidx.compose.ui.platform.m2.f6326k);
            androidx.compose.ui.platform.q4 q4Var = (androidx.compose.ui.platform.q4) y0Var2.i(androidx.compose.ui.platform.m2.f6330o);
            q2.g.P0.getClass();
            di5.a aVar4 = q2.f.f332387b;
            di5.q qVarA = o2.f0.a(tVarG);
            if (!(y0Var2.f275858b instanceof j1.e)) {
                j1.l.a();
                throw null;
            }
            y0Var2.X();
            if (y0Var2.L) {
                y0Var2.j(aVar4);
            } else {
                y0Var2.i0();
            }
            y0Var2.f275881y = false;
            j1.h5.a(y0Var2, s0VarA, q2.f.f332390e);
            j1.h5.a(y0Var2, fVar, q2.f.f332389d);
            j1.h5.a(y0Var2, sVar, q2.f.f332391f);
            j1.h5.a(y0Var2, q4Var, q2.f.f332392g);
            y0Var2.n();
            ((q1.h) qVarA).invoke(new j1.h4(y0Var2), y0Var2, 0);
            y0Var2.U(2058660585);
            y0Var2.U(-678309503);
            v1.t tVarD = w0.d0.d(pVar, false, null, null, aVar, 7, null);
            String strJ = com.tencent.mm.sdk.platformtools.a3.j(R.string.sg);
            long jD = ((i3.f) y0Var2.i(g3Var)).D(is4.a.c(com.tencent.mm.sdk.platformtools.a3.f181960a, is4.a.f(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.k)));
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            long jB = ct0.a.b(R.color.a9z, context);
            kotlin.jvm.internal.o.d(strJ);
            h1.v4.c(strJ, tVarD, jB, jD, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, y0Var2, 0, 0, 65520);
            String strJ2 = com.tencent.mm.sdk.platformtools.a3.j(R.string.jma);
            long jD2 = ((i3.f) y0Var2.i(g3Var)).D(is4.a.c(com.tencent.mm.sdk.platformtools.a3.f181960a, is4.a.f(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.k)));
            Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            long jB2 = ct0.a.b(R.color.a9z, context2);
            kotlin.jvm.internal.o.d(strJ2);
            h1.v4.c(strJ2, null, jB2, jD2, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, y0Var2, 0, 0, ShareElfFile.SectionHeader.SHN_COMMON);
            et0.f fVar2 = et0.f.f223735e;
            boolean z16 = str.length() > 0;
            String strJ3 = com.tencent.mm.sdk.platformtools.a3.j(R.string.v5);
            kotlin.jvm.internal.o.f(strJ3, "<get-str>(...)");
            y0Var = y0Var2;
            boolean z17 = z16;
            i18 = i16;
            aVar3 = aVar2;
            et0.c.a(aVar2, null, fVar2, null, z17, strJ3, null, y0Var, ((i19 >> 6) & 14) | 0, 74);
            y0Var.o(false);
            y0Var.o(false);
            y0Var.o(true);
            y0Var.o(false);
            y0Var.o(false);
        }
        j1.e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((j1.k3) e4VarQ).f275697d = new m2(str, aVar, aVar3, i18);
        }
    }

    public static final w2.d i(String str, String input, long j16) {
        String string;
        Pattern patternCompile = Pattern.compile("[.*+?^{}$()|\\[\\]]");
        kotlin.jvm.internal.o.f(patternCompile, "compile(...)");
        kotlin.jvm.internal.o.g(input, "input");
        Matcher matcher = patternCompile.matcher(input);
        kotlin.jvm.internal.o.f(matcher, "matcher(...)");
        wk5.m mVarA = wk5.u.a(matcher, 0, input);
        if (mVarA == null) {
            string = input.toString();
        } else {
            int length = input.length();
            StringBuilder sb6 = new StringBuilder(length);
            int iIntValue = 0;
            do {
                wk5.q qVar = (wk5.q) mVarA;
                sb6.append((CharSequence) input, iIntValue, qVar.b().h().intValue());
                sb6.append((CharSequence) "\\".concat(qVar.c()));
                iIntValue = qVar.b().g().intValue() + 1;
                mVarA = qVar.d();
                if (iIntValue >= length) {
                    break;
                }
            } while (mVarA != null);
            if (iIntValue < length) {
                sb6.append((CharSequence) input, iIntValue, length);
            }
            string = sb6.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
        }
        vk5.l lVarB = wk5.t.b(new wk5.t(string), str, 0, 2, null);
        w2.b bVar = new w2.b(0, 1, null);
        bVar.f388465a.append(str);
        vk5.j jVar = new vk5.j((vk5.k) lVarB);
        while (jVar.hasNext()) {
            wk5.q qVar2 = (wk5.q) ((wk5.m) jVar.next());
            bVar.a(new w2.g1(j16, 0L, (b3.r) null, (b3.p) null, (b3.q) null, (b3.h) null, (String) null, 0L, (h3.a) null, (h3.m) null, (d3.d) null, 0L, (h3.g) null, (a2.z0) null, 16382, (kotlin.jvm.internal.i) null), qVar2.b().h().intValue(), qVar2.b().g().intValue() + 1);
        }
        return bVar.e();
    }
}
