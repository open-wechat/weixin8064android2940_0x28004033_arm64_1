package com.tencent.mm.mj_template.sns.compose.widget;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.maas.model.MJTemplateInfo;
import com.tencent.mm.R;
import com.tencent.tinker.loader.shareutil.ShareElfFile;
import com.tencent.wxmm.v2helper;

/* loaded from: classes12.dex */
public abstract class p4 {
    public static final void a(c1 c1Var, j1.o oVar, int i16) throws Resources.NotFoundException {
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(-142806567);
        Object obj = j1.e1.f275590a;
        androidx.paging.compose.e eVarA = androidx.paging.compose.j.a(c1Var.f65784q, y0Var, 8);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMoreTemplateWidget", "GridFlow: pageData.itemCount=" + eVarA.c() + ", isFirstPageDataLoaded=" + c1Var.f65787t + ", state: " + eVarA.d().f441398d, null);
        if (eVarA.c() == 0 && c1Var.f65787t) {
            j1.e4 e4VarQ = y0Var.q();
            if (e4VarQ != null) {
                ((j1.k3) e4VarQ).f275697d = new u2(c1Var, i16);
                return;
            }
            return;
        }
        y0Var.U(773894976);
        y0Var.U(-492369756);
        Object objY = y0Var.y();
        Object obj2 = j1.n.f275719a;
        if (objY == obj2) {
            j1.o1 o1Var = new j1.o1(j1.c2.h(th5.m.f364638d, y0Var));
            y0Var.g0(o1Var);
            objY = o1Var;
        }
        y0Var.o(false);
        kotlinx.coroutines.x0 x0Var = ((j1.o1) objY).f275755d;
        y0Var.o(false);
        float fC = is4.a.c(com.tencent.mm.sdk.platformtools.a3.f181960a, is4.a.f(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.aaq));
        m3 m3Var = new m3(x0Var, c1Var);
        k3 k3Var = new k3(c1Var);
        y0Var.U(537092352);
        v0.c0 c0VarA = u0.o1.a(y0Var, 0);
        y0Var.U(-769244795);
        boolean zE = y0Var.e(c0VarA);
        Object objY2 = y0Var.y();
        if (zE || objY2 == obj2) {
            objY2 = new vs0.f(c0VarA, 3000.0f);
            y0Var.g0(objY2);
        }
        y0Var.o(false);
        y0Var.o(false);
        b1.r1 r1Var = c1Var.f65783p;
        b1.b bVar = new b1.b(c1Var.f65785r);
        z0.p pVar = z0.p.f440844a;
        z0.e eVarG = pVar.g(fC);
        b1.i.a(bVar, null, r1Var, new z0.e2(fC, is4.a.c(com.tencent.mm.sdk.platformtools.a3.f181960a, is4.a.f(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.aas)), fC, is4.a.c(com.tencent.mm.sdk.platformtools.a3.f181960a, is4.a.f(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.aap)), null), false, pVar.g(is4.a.c(com.tencent.mm.sdk.platformtools.a3.f181960a, is4.a.f(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.aar))), eVarG, (vs0.f) objY2, false, new i3(eVarA, c1Var, m3Var, k3Var), y0Var, 0, 274);
        j1.e4 e4VarQ2 = y0Var.q();
        if (e4VarQ2 != null) {
            ((j1.k3) e4VarQ2).f275697d = new j3(c1Var, i16);
        }
    }

    public static final void b(boolean z16, di5.a aVar, di5.a aVar2, j1.o oVar, int i16) {
        int i17;
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(1079108760);
        if ((i16 & 14) == 0) {
            i17 = (y0Var.f(z16) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i16 & 112) == 0) {
            i17 |= y0Var.e(aVar) ? 32 : 16;
        }
        if ((i16 & y61.h.CTRL_INDEX) == 0) {
            i17 |= y0Var.e(aVar2) ? 256 : 128;
        }
        if ((i17 & 731) == 146 && y0Var.v()) {
            y0Var.O();
        } else {
            Object obj = j1.e1.f275590a;
            String strJ = com.tencent.mm.sdk.platformtools.a3.j(R.string.b7j);
            kotlin.jvm.internal.o.f(strJ, "<get-str>(...)");
            int i18 = i17 << 9;
            p.b(strJ, null, null, z16, aVar, aVar2, y0Var, (i18 & 7168) | (57344 & i18) | (i18 & 458752), 6);
        }
        j1.e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((j1.k3) e4VarQ).f275697d = new n3(z16, aVar, aVar2, i16);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void c(float r25, di5.a r26, di5.l r27, j1.o r28, int r29) {
        /*
            r0 = r25
            r1 = r26
            r2 = r27
            r3 = r29
            r15 = r28
            j1.y0 r15 = (j1.y0) r15
            r4 = -1114751031(0xffffffffbd8e3fc9, float:-0.0694576)
            r15.V(r4)
            r4 = r3 & 14
            if (r4 != 0) goto L21
            boolean r4 = r15.b(r0)
            if (r4 == 0) goto L1e
            r4 = 4
            goto L1f
        L1e:
            r4 = 2
        L1f:
            r4 = r4 | r3
            goto L22
        L21:
            r4 = r3
        L22:
            r5 = r3 & 112(0x70, float:1.57E-43)
            if (r5 != 0) goto L32
            boolean r5 = r15.e(r1)
            if (r5 == 0) goto L2f
            r5 = 32
            goto L31
        L2f:
            r5 = 16
        L31:
            r4 = r4 | r5
        L32:
            r5 = r3 & 896(0x380, float:1.256E-42)
            if (r5 != 0) goto L42
            boolean r5 = r15.e(r2)
            if (r5 == 0) goto L3f
            r5 = 256(0x100, float:3.59E-43)
            goto L41
        L3f:
            r5 = 128(0x80, float:1.8E-43)
        L41:
            r4 = r4 | r5
        L42:
            r4 = r4 & 731(0x2db, float:1.024E-42)
            r5 = 146(0x92, float:2.05E-43)
            if (r4 != r5) goto L55
            boolean r4 = r15.v()
            if (r4 != 0) goto L4f
            goto L55
        L4f:
            r15.O()
            r24 = r15
            goto Lbd
        L55:
            java.lang.Object r4 = j1.e1.f275590a
            int r4 = v1.t.f377779a1
            v1.p r4 = v1.p.f377778d
            r5 = 0
            r6 = 0
            r13 = 1
            v1.t r4 = z0.a3.f(r4, r5, r13, r6)
            v1.t r4 = z0.a3.g(r4, r0)
            r5 = -580547593(0xffffffffdd658bf7, float:-1.0337866E18)
            r15.U(r5)
            boolean r5 = r15.e(r1)
            java.lang.Object r6 = r15.y()
            if (r5 != 0) goto L7c
            int r5 = j1.o.f275753a
            java.lang.Object r5 = j1.n.f275719a
            if (r6 != r5) goto L84
        L7c:
            com.tencent.mm.mj_template.sns.compose.widget.o3 r6 = new com.tencent.mm.mj_template.sns.compose.widget.o3
            r6.<init>(r1)
            r15.g0(r6)
        L84:
            di5.l r6 = (di5.l) r6
            r5 = 0
            r15.o(r5)
            v1.t r4 = o2.f1.a(r4, r6)
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r16 = 0
            r5 = r13
            r13 = r16
            r6 = r15
            r15 = r16
            r17 = 0
            com.tencent.mm.mj_template.sns.compose.widget.r3 r7 = new com.tencent.mm.mj_template.sns.compose.widget.r3
            r7.<init>(r2)
            r8 = -609274306(0xffffffffdbaf363e, float:-9.863552E16)
            q1.a r19 = q1.i.b(r6, r8, r5, r7)
            r21 = 0
            r22 = 48
            r23 = 2046(0x7fe, float:2.867E-42)
            r20 = r6
            r24 = r6
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            j(r4, r5, r6, r7, r8, r9, r10, r11, r13, r15, r17, r19, r20, r21, r22, r23)
        Lbd:
            j1.e4 r4 = r24.q()
            if (r4 == 0) goto Lcc
            com.tencent.mm.mj_template.sns.compose.widget.s3 r5 = new com.tencent.mm.mj_template.sns.compose.widget.s3
            r5.<init>(r0, r1, r2, r3)
            j1.k3 r4 = (j1.k3) r4
            r4.f275697d = r5
        Lcc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.mj_template.sns.compose.widget.p4.c(float, di5.a, di5.l, j1.o, int):void");
    }

    public static final void d(d5 d5Var, float f16, di5.l lVar, di5.l lVar2, di5.l lVar3, j1.o oVar, int i16) {
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(499338491);
        Object obj = j1.e1.f275590a;
        MJTemplateInfo mJTemplateInfo = d5Var.f65827p;
        boolean zA = d5Var.f65956b.a();
        y0Var.U(-746647058);
        Object objY = y0Var.y();
        int i17 = j1.o.f275753a;
        Object obj2 = j1.n.f275719a;
        if (objY == obj2) {
            objY = j1.r4.c(Boolean.FALSE, null, 2, null);
            y0Var.g0(objY);
        }
        j1.u2 u2Var = (j1.u2) objY;
        y0Var.o(false);
        float fFloatValue = ((Number) d5Var.f65909j.getValue()).floatValue();
        Context context = (Context) y0Var.i(androidx.compose.ui.platform.a1.f6187b);
        int i18 = v1.t.f377779a1;
        v1.p pVar = v1.p.f377778d;
        y0Var.U(-746646829);
        boolean zF = y0Var.f(zA);
        Object objY2 = y0Var.y();
        if (zF || objY2 == obj2) {
            objY2 = new v3(zA);
            y0Var.g0(objY2);
        }
        y0Var.o(false);
        v1.t tVarA = l2.x0.a(u2.s.b(pVar, true, (di5.l) objY2), oh5.f0.f319900a, new y3(d5Var, context, lVar, null));
        y0Var.U(-483455358);
        z0.p pVar2 = z0.p.f440844a;
        z0.l lVar4 = z0.p.f440847d;
        int i19 = v1.d.f377760a;
        o2.s0 s0VarA = z0.j0.a(lVar4, v1.a.f377758k, y0Var, 0);
        y0Var.U(-1323940314);
        i3.f fVar = (i3.f) y0Var.i(androidx.compose.ui.platform.m2.f6320e);
        i3.s sVar = (i3.s) y0Var.i(androidx.compose.ui.platform.m2.f6326k);
        androidx.compose.ui.platform.q4 q4Var = (androidx.compose.ui.platform.q4) y0Var.i(androidx.compose.ui.platform.m2.f6330o);
        q2.f fVar2 = q2.g.P0;
        fVar2.getClass();
        di5.a aVar = q2.f.f332387b;
        di5.q qVarA = o2.f0.a(tVarA);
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
        j1.h5.a(y0Var, s0VarA, q2.f.f332390e);
        fVar2.getClass();
        j1.h5.a(y0Var, fVar, q2.f.f332389d);
        fVar2.getClass();
        j1.h5.a(y0Var, sVar, q2.f.f332391f);
        fVar2.getClass();
        j1.h5.a(y0Var, q4Var, q2.f.f332392g);
        y0Var.n();
        ((q1.h) qVarA).invoke(new j1.h4(y0Var), y0Var, 0);
        y0Var.U(2058660585);
        y0Var.U(-1163856341);
        j(z0.a3.g(z0.a3.f(pVar, 0.0f, 1, null), f16), zA, fFloatValue, 0.0f, 0.0f, 0.0f, 0.0f, 0L, 0L, 0L, 0L, q1.i.b(y0Var, -2035372836, true, new b4(mJTemplateInfo, u2Var, lVar2, lVar3, d5Var)), y0Var, 0, 48, 2040);
        String displayName = mJTemplateInfo.getDisplayName();
        if (displayName == null) {
            displayName = "";
        }
        h(displayName, y0Var, 0);
        y0Var.o(false);
        y0Var.o(false);
        y0Var.o(true);
        y0Var.o(false);
        y0Var.o(false);
        j1.e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((j1.k3) e4VarQ).f275697d = new c4(d5Var, f16, lVar, lVar2, lVar3, i16);
        }
    }

    public static final void e(j1.o oVar, int i16) throws Resources.NotFoundException {
        j1.y0 y0Var;
        j1.y0 y0Var2 = (j1.y0) oVar;
        y0Var2.V(-774763542);
        if (i16 == 0 && y0Var2.v()) {
            y0Var2.O();
            y0Var = y0Var2;
        } else {
            Object obj = j1.e1.f275590a;
            int i17 = v1.t.f377779a1;
            v1.p pVar = v1.p.f377778d;
            float f16 = 8;
            v1.t tVarF = z0.a3.f(z0.a3.g(pVar, 2 * f16), 0.0f, 1, null);
            y0Var2.U(733328855);
            int i18 = v1.d.f377760a;
            o2.s0 s0VarC = z0.y.c(v1.a.f377748a, false, y0Var2, 0);
            y0Var2.U(-1323940314);
            j1.g3 g3Var = androidx.compose.ui.platform.m2.f6320e;
            i3.f fVar = (i3.f) y0Var2.i(g3Var);
            j1.g3 g3Var2 = androidx.compose.ui.platform.m2.f6326k;
            i3.s sVar = (i3.s) y0Var2.i(g3Var2);
            j1.g3 g3Var3 = androidx.compose.ui.platform.m2.f6330o;
            androidx.compose.ui.platform.q4 q4Var = (androidx.compose.ui.platform.q4) y0Var2.i(g3Var3);
            q2.f fVar2 = q2.g.P0;
            fVar2.getClass();
            di5.a aVar = q2.f.f332387b;
            di5.q qVarA = o2.f0.a(tVarF);
            j1.e eVar = y0Var2.f275858b;
            if (!(eVar instanceof j1.e)) {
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
            di5.p pVar2 = q2.f.f332390e;
            j1.h5.a(y0Var2, s0VarC, pVar2);
            fVar2.getClass();
            di5.p pVar3 = q2.f.f332389d;
            j1.h5.a(y0Var2, fVar, pVar3);
            fVar2.getClass();
            di5.p pVar4 = q2.f.f332391f;
            j1.h5.a(y0Var2, sVar, pVar4);
            fVar2.getClass();
            di5.p pVar5 = q2.f.f332392g;
            j1.h5.a(y0Var2, q4Var, pVar5);
            y0Var2.n();
            ((q1.h) qVarA).invoke(new j1.h4(y0Var2), y0Var2, 0);
            y0Var2.U(2058660585);
            y0Var2.U(-2137368960);
            v1.d dVar = v1.a.f377751d;
            boolean z16 = androidx.compose.ui.platform.f3.f6243a;
            androidx.compose.ui.platform.e3 e3Var = androidx.compose.ui.platform.e3.f6234d;
            z0.q qVar = new z0.q(dVar, false, e3Var);
            pVar.p(qVar);
            y0Var2.U(693286680);
            z0.p pVar6 = z0.p.f440844a;
            o2.s0 s0VarA = z0.n2.a(z0.p.f440845b, v1.a.f377756i, y0Var2, 0);
            y0Var2.U(-1323940314);
            i3.f fVar3 = (i3.f) y0Var2.i(g3Var);
            i3.s sVar2 = (i3.s) y0Var2.i(g3Var2);
            androidx.compose.ui.platform.q4 q4Var2 = (androidx.compose.ui.platform.q4) y0Var2.i(g3Var3);
            fVar2.getClass();
            di5.q qVarA2 = o2.f0.a(qVar);
            if (!(eVar instanceof j1.e)) {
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
            j1.h5.a(y0Var2, s0VarA, pVar2);
            fVar2.getClass();
            j1.h5.a(y0Var2, fVar3, pVar3);
            fVar2.getClass();
            j1.h5.a(y0Var2, sVar2, pVar4);
            fVar2.getClass();
            j1.h5.a(y0Var2, q4Var2, pVar5);
            y0Var2.n();
            ((q1.h) qVarA2).invoke(new j1.h4(y0Var2), y0Var2, 0);
            y0Var2.U(2058660585);
            y0Var2.U(-678309503);
            et0.l lVar = et0.l.f223750h;
            et0.k kVar = et0.k.f223746d;
            int i19 = v1.t.f377779a1;
            v1.t tVarG = z0.a3.g(pVar, ((float) 1.5d) * f16);
            int i26 = v1.d.f377760a;
            v1.c cVar = v1.a.f377757j;
            kotlin.jvm.internal.o.g(tVarG, "<this>");
            boolean z17 = androidx.compose.ui.platform.f3.f6243a;
            et0.e.a(tVarG.p(new z0.j3(cVar, e3Var)), lVar, kVar, y0Var2, v2helper.EMethodSetSendToNetworkOn, 0);
            z0.e3.a(z0.a3.j(pVar, ((float) 0.5d) * f16), y0Var2, 6);
            String strJ = com.tencent.mm.sdk.platformtools.a3.j(R.string.ggc);
            long jD = ((i3.f) y0Var2.i(g3Var)).D(is4.a.c(com.tencent.mm.sdk.platformtools.a3.f181960a, is4.a.f(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.c9)));
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            long jB = ct0.a.b(R.color.BW_0_Alpha_0_5, context);
            kotlin.jvm.internal.o.d(strJ);
            y0Var = y0Var2;
            h1.v4.c(strJ, null, jB, jD, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, y0Var, 0, 0, ShareElfFile.SectionHeader.SHN_COMMON);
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
            Object obj2 = j1.e1.f275590a;
        }
        j1.e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((j1.k3) e4VarQ).f275697d = new d4(i16);
        }
    }

    public static final void f(j1.o oVar, int i16) {
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(284840963);
        if (i16 == 0 && y0Var.v()) {
            y0Var.O();
        } else {
            Object obj = j1.e1.f275590a;
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            long jB = ct0.a.b(R.color.BW_0_Alpha_0_5, context);
            z0.p pVar = z0.p.f440844a;
            z0.e eVar = z0.p.f440849f;
            int i17 = v1.d.f377760a;
            v1.c cVar = v1.a.f377757j;
            int i18 = v1.t.f377779a1;
            v1.p pVar2 = v1.p.f377778d;
            float f16 = 8;
            v1.t tVarG = z0.a2.g(z0.a3.f(pVar2, 0.0f, 1, null), 0.0f, 2 * f16, 1, null);
            y0Var.U(693286680);
            o2.s0 s0VarA = z0.n2.a(eVar, cVar, y0Var, 54);
            y0Var.U(-1323940314);
            i3.f fVar = (i3.f) y0Var.i(androidx.compose.ui.platform.m2.f6320e);
            i3.s sVar = (i3.s) y0Var.i(androidx.compose.ui.platform.m2.f6326k);
            androidx.compose.ui.platform.q4 q4Var = (androidx.compose.ui.platform.q4) y0Var.i(androidx.compose.ui.platform.m2.f6330o);
            q2.f fVar2 = q2.g.P0;
            fVar2.getClass();
            di5.a aVar = q2.f.f332387b;
            di5.q qVarA = o2.f0.a(tVarG);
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
            j1.h5.a(y0Var, s0VarA, q2.f.f332390e);
            fVar2.getClass();
            j1.h5.a(y0Var, fVar, q2.f.f332389d);
            fVar2.getClass();
            j1.h5.a(y0Var, sVar, q2.f.f332391f);
            fVar2.getClass();
            j1.h5.a(y0Var, q4Var, q2.f.f332392g);
            y0Var.n();
            ((q1.h) qVarA).invoke(new j1.h4(y0Var), y0Var, 0);
            y0Var.U(2058660585);
            y0Var.U(-678309503);
            float f17 = 3 * f16;
            float f18 = ((float) 0.15d) * f16;
            z0.e3.a(w0.b.c(z0.a3.g(z0.a3.j(pVar2, f17), f18), jB, null, 2, null), y0Var, 0);
            float f19 = 1 * f16;
            z0.e3.a(w0.b.b(z0.a3.h(z0.a2.i(pVar2, f19, 0.0f, f19, 0.0f, 10, null), ((float) 0.38d) * f16), jB, e1.f.f217669a), y0Var, 0);
            z0.e3.a(w0.b.c(z0.a3.g(z0.a3.j(pVar2, f17), f18), jB, null, 2, null), y0Var, 0);
            y0Var.o(false);
            y0Var.o(false);
            y0Var.o(true);
            y0Var.o(false);
            y0Var.o(false);
        }
        j1.e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((j1.k3) e4VarQ).f275697d = new e4(i16);
        }
    }

    public static final void g(c1 moreTemplateBottomSheetState, j1.o oVar, int i16) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(moreTemplateBottomSheetState, "moreTemplateBottomSheetState");
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(-1127761670);
        Object obj = j1.e1.f275590a;
        c0.f.a(moreTemplateBottomSheetState.f65792y && !moreTemplateBottomSheetState.f65791x, new h4(moreTemplateBottomSheetState), y0Var, 0, 0);
        v1.b bVar = v1.a.f377759l;
        v1.t tVarE = z0.a3.e(v1.p.f377778d, 0.0f, 1, null);
        y0Var.U(-483455358);
        o2.s0 s0VarA = z0.j0.a(z0.p.f440847d, bVar, y0Var, 48);
        y0Var.U(-1323940314);
        i3.f fVar = (i3.f) y0Var.i(androidx.compose.ui.platform.m2.f6320e);
        i3.s sVar = (i3.s) y0Var.i(androidx.compose.ui.platform.m2.f6326k);
        androidx.compose.ui.platform.q4 q4Var = (androidx.compose.ui.platform.q4) y0Var.i(androidx.compose.ui.platform.m2.f6330o);
        q2.g.P0.getClass();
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
        j1.h5.a(y0Var, s0VarA, q2.f.f332390e);
        j1.h5.a(y0Var, fVar, q2.f.f332389d);
        j1.h5.a(y0Var, sVar, q2.f.f332391f);
        j1.h5.a(y0Var, q4Var, q2.f.f332392g);
        y0Var.n();
        ((q1.h) qVarA).invoke(new j1.h4(y0Var), y0Var, 0);
        y0Var.U(2058660585);
        y0Var.U(-1163856341);
        b(((Boolean) ((j1.p4) moreTemplateBottomSheetState.f65781n).getValue()).booleanValue(), new i4(moreTemplateBottomSheetState), new j4(moreTemplateBottomSheetState), y0Var, 0);
        y0Var.U(652090783);
        if (!(!moreTemplateBottomSheetState.f65792y || moreTemplateBottomSheetState.f65791x)) {
            a(moreTemplateBottomSheetState, y0Var, 8);
        }
        y0Var.o(false);
        y0Var.o(false);
        y0Var.o(false);
        y0Var.o(true);
        y0Var.o(false);
        y0Var.o(false);
        j1.e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((j1.k3) e4VarQ).f275697d = new k4(moreTemplateBottomSheetState, i16);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void h(java.lang.String r27, j1.o r28, int r29) {
        /*
            r7 = r27
            r4 = r29
            r5 = r28
            j1.y0 r5 = (j1.y0) r5
            r0 = -1302275180(0xffffffffb260db94, float:-1.3088442E-8)
            r5.V(r0)
            r0 = r4 & 14
            r1 = 2
            if (r0 != 0) goto L1e
            boolean r0 = r5.e(r7)
            if (r0 == 0) goto L1b
            r0 = 4
            goto L1c
        L1b:
            r0 = r1
        L1c:
            r0 = r0 | r4
            goto L1f
        L1e:
            r0 = r4
        L1f:
            r0 = r0 & 11
            if (r0 != r1) goto L31
            boolean r0 = r5.v()
            if (r0 != 0) goto L2a
            goto L31
        L2a:
            r5.O()
        L2d:
            r26 = r5
            goto Lad
        L31:
            java.lang.Object r0 = j1.e1.f275590a
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r27)
            if (r0 != 0) goto L2d
            kotlin.jvm.internal.o.d(r27)
            android.content.Context r0 = com.tencent.mm.sdk.platformtools.a3.f181960a
            r1 = 2131165427(0x7f0700f3, float:1.794507E38)
            int r0 = is4.a.f(r0, r1)
            android.content.Context r1 = com.tencent.mm.sdk.platformtools.a3.f181960a
            int r0 = is4.a.c(r1, r0)
            float r0 = (float) r0
            j1.g3 r1 = androidx.compose.ui.platform.m2.f6320e
            java.lang.Object r1 = r5.i(r1)
            i3.f r1 = (i3.f) r1
            long r24 = r1.D(r0)
            b3.r r0 = b3.r.f11480e
            b3.r r20 = b3.r.f11485m
            android.content.Context r0 = com.tencent.mm.sdk.platformtools.a3.f181960a
            java.lang.String r1 = "getContext(...)"
            kotlin.jvm.internal.o.f(r0, r1)
            r1 = 2131099698(0x7f060032, float:1.7811757E38)
            long r2 = ct0.a.b(r1, r0)
            int r0 = v1.t.f377779a1
            v1.p r8 = v1.p.f377778d
            r9 = 0
            android.content.Context r0 = com.tencent.mm.sdk.platformtools.a3.f181960a
            r1 = 2131165506(0x7f070142, float:1.7945231E38)
            int r0 = is4.a.f(r0, r1)
            android.content.Context r1 = com.tencent.mm.sdk.platformtools.a3.f181960a
            int r0 = is4.a.c(r1, r0)
            float r10 = (float) r0
            r11 = 0
            r12 = 0
            r13 = 13
            r14 = 0
            v1.t r1 = z0.a2.i(r8, r9, r10, r11, r12, r13, r14)
            r6 = 0
            r8 = 0
            r9 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r21 = 196608(0x30000, float:2.75506E-40)
            r22 = 0
            r23 = 65488(0xffd0, float:9.1768E-41)
            r0 = r27
            r26 = r5
            r4 = r24
            r7 = r20
            r20 = r26
            h1.v4.c(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23)
        Lad:
            j1.e4 r0 = r26.q()
            if (r0 == 0) goto Lc0
            com.tencent.mm.mj_template.sns.compose.widget.l4 r1 = new com.tencent.mm.mj_template.sns.compose.widget.l4
            r2 = r27
            r3 = r29
            r1.<init>(r2, r3)
            j1.k3 r0 = (j1.k3) r0
            r0.f275697d = r1
        Lc0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.mj_template.sns.compose.widget.p4.h(java.lang.String, j1.o, int):void");
    }

    public static final void i(d5 d5Var, float f16, j1.o oVar, int i16) {
        j1.y0 y0Var;
        String displayName;
        MJTemplateInfo mJTemplateInfo;
        r rVar;
        j1.y0 y0Var2 = (j1.y0) oVar;
        y0Var2.V(271009296);
        Object obj = j1.e1.f275590a;
        y0Var2.U(-483455358);
        int i17 = v1.t.f377779a1;
        v1.p pVar = v1.p.f377778d;
        z0.p pVar2 = z0.p.f440844a;
        z0.l lVar = z0.p.f440847d;
        int i18 = v1.d.f377760a;
        o2.s0 s0VarA = z0.j0.a(lVar, v1.a.f377758k, y0Var2, 0);
        y0Var2.U(-1323940314);
        i3.f fVar = (i3.f) y0Var2.i(androidx.compose.ui.platform.m2.f6320e);
        i3.s sVar = (i3.s) y0Var2.i(androidx.compose.ui.platform.m2.f6326k);
        androidx.compose.ui.platform.q4 q4Var = (androidx.compose.ui.platform.q4) y0Var2.i(androidx.compose.ui.platform.m2.f6330o);
        q2.f fVar2 = q2.g.P0;
        fVar2.getClass();
        di5.a aVar = q2.f.f332387b;
        di5.q qVarA = o2.f0.a(pVar);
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
        boolean zA = (d5Var == null || (rVar = d5Var.f65956b) == null) ? false : rVar.a();
        v1.t tVarG = z0.a3.g(z0.a3.f(pVar, 0.0f, 1, null), f16);
        di5.p pVar3 = l0.f65931a;
        j(tVarG, zA, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, 0L, 0L, 0L, l0.f65931a, y0Var2, 0, 48, 2044);
        if (d5Var == null || (mJTemplateInfo = d5Var.f65827p) == null) {
            y0Var = y0Var2;
            displayName = null;
        } else {
            displayName = mJTemplateInfo.getDisplayName();
            y0Var = y0Var2;
        }
        h(displayName, y0Var, 0);
        y0Var.o(false);
        y0Var.o(false);
        y0Var.o(true);
        y0Var.o(false);
        y0Var.o(false);
        j1.e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((j1.k3) e4VarQ).f275697d = new m4(d5Var, f16, i16);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:227:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:401:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void j(v1.t r29, boolean r30, float r31, float r32, float r33, float r34, float r35, long r36, long r38, long r40, long r42, di5.p r44, j1.o r45, int r46, int r47, int r48) {
        /*
            Method dump skipped, instructions count: 947
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.mj_template.sns.compose.widget.p4.j(v1.t, boolean, float, float, float, float, float, long, long, long, long, di5.p, j1.o, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:183:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:207:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void k(com.tencent.mm.mj_template.sns.compose.widget.l5 r17, float r18, di5.l r19, di5.l r20, di5.l r21, di5.a r22, di5.l r23, j1.o r24, int r25, int r26) {
        /*
            Method dump skipped, instructions count: 431
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.mj_template.sns.compose.widget.p4.k(com.tencent.mm.mj_template.sns.compose.widget.l5, float, di5.l, di5.l, di5.l, di5.a, di5.l, j1.o, int, int):void");
    }

    public static final void l(j1.o oVar, int i16) throws Resources.NotFoundException {
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(-1883070270);
        if (i16 == 0 && y0Var.v()) {
            y0Var.O();
        } else {
            Object obj = j1.e1.f275590a;
            int i17 = v1.t.f377779a1;
            v1.p pVar = v1.p.f377778d;
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            v1.t tVarE = z0.a3.e(w0.b.c(pVar, ct0.a.b(R.color.adu, context), null, 2, null), 0.0f, 1, null);
            y0Var.U(733328855);
            int i18 = v1.d.f377760a;
            o2.s0 s0VarC = z0.y.c(v1.a.f377748a, false, y0Var, 0);
            y0Var.U(-1323940314);
            i3.f fVar = (i3.f) y0Var.i(androidx.compose.ui.platform.m2.f6320e);
            i3.s sVar = (i3.s) y0Var.i(androidx.compose.ui.platform.m2.f6326k);
            androidx.compose.ui.platform.q4 q4Var = (androidx.compose.ui.platform.q4) y0Var.i(androidx.compose.ui.platform.m2.f6330o);
            q2.g.P0.getClass();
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
            j1.h5.a(y0Var, s0VarC, q2.f.f332390e);
            j1.h5.a(y0Var, fVar, q2.f.f332389d);
            j1.h5.a(y0Var, sVar, q2.f.f332391f);
            j1.h5.a(y0Var, q4Var, q2.f.f332392g);
            y0Var.n();
            ((q1.h) qVarA).invoke(new j1.h4(y0Var), y0Var, 0);
            y0Var.U(2058660585);
            y0Var.U(-2137368960);
            Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            d2.c cVarA = ct0.a.a(R.drawable.bdj, ct0.a.b(R.color.BW_100_Alpha_0_0_5, context2), y0Var, 0);
            v1.t tVarH = z0.a3.h(pVar, is4.a.c(com.tencent.mm.sdk.platformtools.a3.f181960a, is4.a.f(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.db)));
            v1.d dVar = v1.a.f377751d;
            kotlin.jvm.internal.o.g(tVarH, "<this>");
            boolean z16 = androidx.compose.ui.platform.f3.f6243a;
            w0.q1.a(cVarA, null, u2.s.a(tVarH.p(new z0.q(dVar, false, androidx.compose.ui.platform.e3.f6234d)), f4.f65850d), null, null, 0.0f, null, y0Var, 56, 120);
            y0Var.o(false);
            y0Var.o(false);
            y0Var.o(true);
            y0Var.o(false);
            y0Var.o(false);
        }
        j1.e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((j1.k3) e4VarQ).f275697d = new g4(i16);
        }
    }
}
