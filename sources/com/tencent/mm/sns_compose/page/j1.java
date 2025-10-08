package com.tencent.mm.sns_compose.page;

import android.content.Context;
import androidx.compose.ui.platform.m2;
import androidx.compose.ui.platform.q4;
import com.tencent.mm.R;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.a3;
import h1.v4;
import h1.y1;
import j1.c2;
import j1.e4;
import j1.g3;
import j1.h4;
import j1.h5;
import j1.k3;
import j1.r4;
import j1.u2;
import java.util.Arrays;
import z0.a2;
import z0.n2;

/* loaded from: classes12.dex */
public abstract class j1 {
    public static final void a(p1 withTaViewModel, a1.f1 lazyListState, int i16, iu4.t itemBean, androidx.paging.compose.e lazyDemoItem, LifecycleScope scope, j1.o oVar, int i17) {
        j1.y0 y0Var;
        kotlin.jvm.internal.o.g(withTaViewModel, "withTaViewModel");
        kotlin.jvm.internal.o.g(lazyListState, "lazyListState");
        kotlin.jvm.internal.o.g(itemBean, "itemBean");
        kotlin.jvm.internal.o.g(lazyDemoItem, "lazyDemoItem");
        kotlin.jvm.internal.o.g(scope, "scope");
        j1.y0 y0Var2 = (j1.y0) oVar;
        y0Var2.V(-1705881811);
        Object obj = j1.e1.f275590a;
        int i18 = v1.t.f377779a1;
        v1.p pVar = v1.p.f377778d;
        float f16 = 8;
        v1.t tVarF = a2.f(pVar, 2 * f16, 3 * f16);
        y0Var2.U(-483455358);
        z0.p pVar2 = z0.p.f440844a;
        z0.l lVar = z0.p.f440847d;
        int i19 = v1.d.f377760a;
        v1.b bVar = v1.a.f377758k;
        o2.s0 s0VarA = z0.j0.a(lVar, bVar, y0Var2, 0);
        y0Var2.U(-1323940314);
        g3 g3Var = m2.f6320e;
        i3.f fVar = (i3.f) y0Var2.i(g3Var);
        g3 g3Var2 = m2.f6326k;
        i3.s sVar = (i3.s) y0Var2.i(g3Var2);
        g3 g3Var3 = m2.f6330o;
        q4 q4Var = (q4) y0Var2.i(g3Var3);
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
        di5.p pVar3 = q2.f.f332390e;
        h5.a(y0Var2, s0VarA, pVar3);
        fVar2.getClass();
        di5.p pVar4 = q2.f.f332389d;
        h5.a(y0Var2, fVar, pVar4);
        fVar2.getClass();
        di5.p pVar5 = q2.f.f332391f;
        h5.a(y0Var2, sVar, pVar5);
        fVar2.getClass();
        di5.p pVar6 = q2.f.f332392g;
        h5.a(y0Var2, q4Var, pVar6);
        y0Var2.n();
        ((q1.h) qVarA).invoke(new h4(y0Var2), y0Var2, 0);
        y0Var2.U(2058660585);
        y0Var2.U(-1163856341);
        d(itemBean.f272580a, itemBean.f272582c, y0Var2, 0);
        s0.l(withTaViewModel, lazyListState, i16, itemBean, lazyDemoItem, scope, y0Var2, (57344 & i17) | (i17 & 112) | 266248 | (i17 & y61.h.CTRL_INDEX) | 32768);
        v1.t tVarG = a2.g(pVar, ((float) 0.75d) * f16, 0.0f, 2, null);
        y0Var2.U(-483455358);
        o2.s0 s0VarA2 = z0.j0.a(lVar, bVar, y0Var2, 0);
        y0Var2.U(-1323940314);
        i3.f fVar3 = (i3.f) y0Var2.i(g3Var);
        i3.s sVar2 = (i3.s) y0Var2.i(g3Var2);
        q4 q4Var2 = (q4) y0Var2.i(g3Var3);
        fVar2.getClass();
        di5.q qVarA2 = o2.f0.a(tVarG);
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
        h5.a(y0Var2, s0VarA2, pVar3);
        fVar2.getClass();
        h5.a(y0Var2, fVar3, pVar4);
        fVar2.getClass();
        h5.a(y0Var2, sVar2, pVar5);
        fVar2.getClass();
        h5.a(y0Var2, q4Var2, pVar6);
        y0Var2.n();
        ((q1.h) qVarA2).invoke(new h4(y0Var2), y0Var2, 0);
        y0Var2.U(2058660585);
        y0Var2.U(-1163856341);
        String str = itemBean.f272589j;
        float f17 = ((float) 1.75d) * f16;
        long jD = ((i3.f) y0Var2.i(g3Var)).D(f17);
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        et0.x.a(str, a2.i(pVar, 0.0f, 1 * f16, 0.0f, 0.0f, 13, null), ct0.a.b(R.color.BW_0_Alpha_0_5, context), jD, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, y0Var2, 3120, 0, 65520);
        y0Var2.U(-1909367956);
        if (itemBean.f272588i.length() > 0) {
            String str2 = itemBean.f272588i;
            long jD2 = ((i3.f) y0Var2.i(g3Var)).D(f17);
            Context context2 = a3.f181960a;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            long jB = ct0.a.b(R.color.BW_0_Alpha_0_5, context2);
            y0Var = y0Var2;
            et0.x.a(str2, a2.i(pVar, 0.0f, ((float) 0.5d) * f16, 0.0f, 0.0f, 13, null), jB, jD2, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, y0Var, 3120, 0, 65520);
        } else {
            y0Var = y0Var2;
        }
        y0Var.o(false);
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
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new v0(withTaViewModel, lazyListState, i16, itemBean, lazyDemoItem, scope, i17);
        }
    }

    public static final void b(String title, u2 withFriends, j1.o oVar, int i16) {
        int i17;
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(withFriends, "withFriends");
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(-925811484);
        if ((i16 & 14) == 0) {
            i17 = (y0Var.e(title) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i16 & 112) == 0) {
            i17 |= y0Var.e(withFriends) ? 32 : 16;
        }
        if ((i17 & 91) == 18 && y0Var.v()) {
            y0Var.O();
        } else {
            Object obj = j1.e1.f275590a;
            int i18 = v1.t.f377779a1;
            v1.t tVarF = z0.a3.f(v1.p.f377778d, 0.0f, 1, null);
            Context context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            y1.a(tVarF, null, ct0.a.b(R.color.a07, context), 0L, null, 0.0f, q1.i.b(y0Var, 1542943264, true, new w0(title, withFriends)), y0Var, 1572870, 58);
        }
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new x0(title, withFriends, i16);
        }
    }

    public static final void c(j1.o oVar, int i16) {
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(-1109313816);
        if (i16 == 0 && y0Var.v()) {
            y0Var.O();
        } else {
            Object obj = j1.e1.f275590a;
            v1.b bVar = v1.a.f377759l;
            v1.p pVar = v1.p.f377778d;
            v1.t tVarF = z0.a3.f(pVar, 0.0f, 1, null);
            kotlin.jvm.internal.o.g(tVarF, "<this>");
            v1.t tVarI = a2.i(tVarF.p(z0.a3.f440729b), 0.0f, 14 * 8, 0.0f, 0.0f, 13, null);
            y0Var.U(-483455358);
            o2.s0 s0VarA = z0.j0.a(z0.p.f440847d, bVar, y0Var, 48);
            y0Var.U(-1323940314);
            g3 g3Var = m2.f6320e;
            i3.f fVar = (i3.f) y0Var.i(g3Var);
            g3 g3Var2 = m2.f6326k;
            i3.s sVar = (i3.s) y0Var.i(g3Var2);
            g3 g3Var3 = m2.f6330o;
            q4 q4Var = (q4) y0Var.i(g3Var3);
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
            h5.a(y0Var, s0VarA, pVar2);
            di5.p pVar3 = q2.f.f332389d;
            h5.a(y0Var, fVar, pVar3);
            di5.p pVar4 = q2.f.f332391f;
            h5.a(y0Var, sVar, pVar4);
            di5.p pVar5 = q2.f.f332392g;
            h5.a(y0Var, q4Var, pVar5);
            y0Var.n();
            ((q1.h) qVarA).invoke(new h4(y0Var), y0Var, 0);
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
            q4 q4Var2 = (q4) y0Var.i(g3Var3);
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
            h5.a(y0Var, s0VarC, pVar2);
            h5.a(y0Var, fVar2, pVar3);
            h5.a(y0Var, sVar2, pVar4);
            h5.a(y0Var, q4Var2, pVar5);
            y0Var.n();
            ((q1.h) qVarA2).invoke(new h4(y0Var), y0Var, 0);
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
            q4 q4Var3 = (q4) y0Var.i(g3Var3);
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
            h5.a(y0Var, s0VarC2, pVar2);
            h5.a(y0Var, fVar3, pVar3);
            h5.a(y0Var, sVar3, pVar4);
            h5.a(y0Var, q4Var3, pVar5);
            y0Var.n();
            ((q1.h) qVarA3).invoke(new h4(y0Var), y0Var, 0);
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
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new y0(i16);
        }
    }

    public static final void d(String username, int i16, j1.o oVar, int i17) {
        int i18;
        j1.y0 y0Var;
        kotlin.jvm.internal.o.g(username, "username");
        j1.y0 y0Var2 = (j1.y0) oVar;
        y0Var2.V(-1293615731);
        if ((i17 & 14) == 0) {
            i18 = (y0Var2.e(username) ? 4 : 2) | i17;
        } else {
            i18 = i17;
        }
        if ((i17 & 112) == 0) {
            i18 |= y0Var2.c(i16) ? 32 : 16;
        }
        if ((i18 & 91) == 18 && y0Var2.v()) {
            y0Var2.O();
            y0Var = y0Var2;
        } else {
            Object obj = j1.e1.f275590a;
            v1.c cVar = v1.a.f377757j;
            v1.p pVar = v1.p.f377778d;
            float f16 = 8;
            float f17 = 1 * f16;
            float f18 = ((float) 0.75d) * f16;
            v1.t tVarI = a2.i(pVar, f18, 0.0f, f18, f17, 2, null);
            y0Var2.U(693286680);
            z0.p pVar2 = z0.p.f440844a;
            o2.s0 s0VarA = n2.a(z0.p.f440845b, cVar, y0Var2, 48);
            y0Var2.U(-1323940314);
            g3 g3Var = m2.f6320e;
            i3.f fVar = (i3.f) y0Var2.i(g3Var);
            g3 g3Var2 = m2.f6326k;
            i3.s sVar = (i3.s) y0Var2.i(g3Var2);
            g3 g3Var3 = m2.f6330o;
            q4 q4Var = (q4) y0Var2.i(g3Var3);
            q2.f fVar2 = q2.g.P0;
            fVar2.getClass();
            di5.a aVar = q2.f.f332387b;
            di5.q qVarA = o2.f0.a(tVarI);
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
            di5.p pVar3 = q2.f.f332390e;
            h5.a(y0Var2, s0VarA, pVar3);
            fVar2.getClass();
            di5.p pVar4 = q2.f.f332389d;
            h5.a(y0Var2, fVar, pVar4);
            fVar2.getClass();
            di5.p pVar5 = q2.f.f332391f;
            h5.a(y0Var2, sVar, pVar5);
            fVar2.getClass();
            di5.p pVar6 = q2.f.f332392g;
            h5.a(y0Var2, q4Var, pVar6);
            y0Var2.n();
            ((q1.h) qVarA).invoke(new h4(y0Var2), y0Var2, 0);
            y0Var2.U(2058660585);
            y0Var2.U(-678309503);
            Context context = (Context) y0Var2.i(androidx.compose.ui.platform.a1.f6187b);
            lu4.c.a(username, 6 * f16, null, new z0(context, username), y0Var2, (i18 & 14) | 48, 4);
            y0Var2.U(-1689158770);
            boolean zE = y0Var2.e(username);
            Object objY = y0Var2.y();
            Object obj2 = j1.n.f275719a;
            Object obj3 = "";
            if (zE || objY == obj2) {
                com.tencent.mm.sdk.platformtools.m2.j("PlatformOp", "getDisplayName() called with: userName = ".concat(username), null);
                y0Var2.g0("");
                objY = "";
            }
            String str = (String) objY;
            y0Var2.o(false);
            y0Var2.U(-1689158654);
            boolean zC = y0Var2.c(i16);
            Object objY2 = y0Var2.y();
            if (zC || objY2 == obj2) {
                kotlin.jvm.internal.o.g(context, "context");
                com.tencent.mm.sdk.platformtools.m2.j("PlatformOp", "getDisplayTime() called with: context = " + context + ", createTime = " + i16, null);
                y0Var2.g0("");
            } else {
                obj3 = objY2;
            }
            String str2 = (String) obj3;
            y0Var2.o(false);
            v1.t tVarI2 = a2.i(pVar, f17, 0.0f, 0.0f, 0.0f, 14, null);
            y0Var2.U(-483455358);
            o2.s0 s0VarA2 = z0.j0.a(z0.p.f440847d, v1.a.f377758k, y0Var2, 0);
            y0Var2.U(-1323940314);
            i3.f fVar3 = (i3.f) y0Var2.i(g3Var);
            i3.s sVar2 = (i3.s) y0Var2.i(g3Var2);
            q4 q4Var2 = (q4) y0Var2.i(g3Var3);
            fVar2.getClass();
            di5.q qVarA2 = o2.f0.a(tVarI2);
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
            h5.a(y0Var2, s0VarA2, pVar3);
            fVar2.getClass();
            h5.a(y0Var2, fVar3, pVar4);
            fVar2.getClass();
            h5.a(y0Var2, sVar2, pVar5);
            fVar2.getClass();
            h5.a(y0Var2, q4Var2, pVar6);
            y0Var2.n();
            ((q1.h) qVarA2).invoke(new h4(y0Var2), y0Var2, 0);
            y0Var2.U(2058660585);
            y0Var2.U(-1163856341);
            long jD = ((i3.f) y0Var2.i(g3Var)).D(((float) 2.13d) * f16);
            b3.r rVar = b3.r.f11480e;
            b3.r rVar2 = b3.r.f11481f;
            Context context2 = a3.f181960a;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            long jB = ct0.a.b(R.color.BW_0_Alpha_0_9, context2);
            y0Var = y0Var2;
            et0.x.a(str, w0.d0.d(pVar, false, null, null, new a1(context, username), 7, null), jB, jD, null, rVar2, null, 0L, null, null, 0L, 0, false, 0, null, null, y0Var, 199680, 0, 65488);
            long jD2 = ((i3.f) y0Var.i(g3Var)).D(((float) 1.75d) * f16);
            Context context3 = a3.f181960a;
            kotlin.jvm.internal.o.f(context3, "getContext(...)");
            v4.c(str2, null, ct0.a.b(R.color.BW_0_Alpha_0_5, context3), jD2, null, b3.r.f11480e, null, 0L, null, null, 0L, 0, false, 0, null, null, y0Var, 199680, 0, 65490);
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
            Object obj4 = j1.e1.f275590a;
        }
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new b1(username, i16, i17);
        }
    }

    public static final void e(p1 withTaViewModel, j1.o oVar, int i16) {
        kotlin.jvm.internal.o.g(withTaViewModel, "withTaViewModel");
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(2131448713);
        Object obj = j1.e1.f275590a;
        androidx.paging.compose.e eVarA = androidx.paging.compose.j.a(withTaViewModel.f183085f, y0Var, 8);
        y0Var.U(1242920812);
        Object objY = y0Var.y();
        Object obj2 = j1.n.f275719a;
        if (objY == obj2) {
            objY = r4.c("", null, 2, null);
            y0Var.g0(objY);
        }
        u2 u2Var = (u2) objY;
        y0Var.o(false);
        y0Var.U(1242920897);
        Object objY2 = y0Var.y();
        if (objY2 == obj2) {
            String strJ = a3.j(R.string.jhx);
            kotlin.jvm.internal.o.f(strJ, "<get-str>(...)");
            objY2 = String.format(strJ, Arrays.copyOf(new Object[]{""}, 1));
            kotlin.jvm.internal.o.f(objY2, "format(...)");
            y0Var.g0(objY2);
        }
        String str = (String) objY2;
        y0Var.o(false);
        y0Var.U(773894976);
        y0Var.U(-492369756);
        Object objY3 = y0Var.y();
        if (objY3 == obj2) {
            objY3 = new j1.o1(c2.h(th5.m.f364638d, y0Var));
            y0Var.g0(objY3);
        }
        y0Var.o(false);
        kotlinx.coroutines.x0 x0Var = ((j1.o1) objY3).f275755d;
        y0Var.o(false);
        v1.p pVar = v1.p.f377778d;
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        y1.a(w0.b.c(pVar, ct0.a.b(R.color.c, context), null, 2, null), null, 0L, 0L, null, 0.0f, q1.i.b(y0Var, 1353434573, true, new h1(str, eVarA, u2Var, x0Var, withTaViewModel)), y0Var, 1572864, 62);
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new i1(withTaViewModel, i16);
        }
    }
}
