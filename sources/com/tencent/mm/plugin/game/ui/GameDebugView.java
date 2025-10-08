package com.tencent.mm.plugin.game.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import androidx.activity.ComponentActivity;
import androidx.compose.ui.platform.ComposeView;
import com.tencent.mm.R;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u000b\u00b2\u0006\u0016\u0010\t\u001a\n \b*\u0004\u0018\u00010\u00070\u00078\n@\nX\u008a\u008e\u0002\u00b2\u0006\u0016\u0010\n\u001a\n \b*\u0004\u0018\u00010\u00070\u00078\n@\nX\u008a\u008e\u0002\u00b2\u0006\u000e\u0010\n\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/tencent/mm/plugin/game/ui/GameDebugView;", "Landroidx/activity/ComponentActivity;", "<init>", "()V", "com/tencent/mm/plugin/game/ui/v0", "com/tencent/mm/plugin/game/ui/e1", "com/tencent/mm/plugin/game/ui/l1", "", "kotlin.jvm.PlatformType", "url", "content", "plugin-game_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class GameDebugView extends ComponentActivity {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f132298d = 0;

    public final void E6(Context context, String text, di5.a onBtnClick, j1.o oVar, int i16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(text, "text");
        kotlin.jvm.internal.o.g(onBtnClick, "onBtnClick");
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(1798208702);
        Object obj = j1.e1.f275590a;
        s0 s0Var = new s0(onBtnClick, context);
        int i17 = v1.t.f377779a1;
        float f16 = 5;
        h1.h.a(s0Var, z0.a3.g(z0.a3.f(z0.a2.f(v1.p.f377778d, f16, f16), 0.0f, 1, null), 50), false, null, null, null, null, null, null, q1.i.b(y0Var, -506656594, true, new t0(text)), y0Var, 805306416, 508);
        j1.e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((j1.k3) e4VarQ).f275697d = new u0(this, context, text, onBtnClick, i16);
        }
    }

    public final void F6(di5.l onItemClick, j1.o oVar, int i16) {
        int i17;
        kotlin.jvm.internal.o.g(onItemClick, "onItemClick");
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(-1675878424);
        if ((i16 & 14) == 0) {
            i17 = (y0Var.e(onItemClick) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i17 & 11) == 2 && y0Var.v()) {
            y0Var.O();
        } else {
            Object obj = j1.e1.f275590a;
            List listI = ph5.c0.i(new v0("reddot_switch", "\u7ea2\u70b9\u914d\u7f6e\u5f00\u5173"), new v0("reddot_mock", "\u7ea2\u70b9\u5185\u5bb9Mock"), new v0("reddot_control", "\u7ea2\u70b9\u63a7\u5236\u4e2d\u5fc3"));
            int i18 = v1.t.f377779a1;
            v1.t tVarE = z0.a3.e(v1.p.f377778d, 0.0f, 1, null);
            int i19 = a2.y.f778k;
            a1.f.a(w0.b.c(tVarE, a2.y.f773f, null, 2, null), null, null, false, null, null, null, false, new b1(listI, onItemClick), y0Var, 0, 254);
        }
        j1.e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((j1.k3) e4VarQ).f275697d = new c1(this, onItemClick, i16);
        }
    }

    /* JADX WARN: Failed to analyze thrown exceptions
    java.util.ConcurrentModificationException
    	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1095)
    	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1049)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:179)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:132)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
     */
    public final void G6(String title, boolean z16, di5.a onBack, j1.o oVar, int i16) {
        int i17;
        boolean z17;
        v1.p pVar;
        j1.y0 y0Var;
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(onBack, "onBack");
        j1.y0 y0Var2 = (j1.y0) oVar;
        y0Var2.V(-832097380);
        if ((i16 & 14) == 0) {
            i17 = (y0Var2.e(title) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i16 & 112) == 0) {
            i17 |= y0Var2.f(z16) ? 32 : 16;
        }
        if ((i16 & y61.h.CTRL_INDEX) == 0) {
            i17 |= y0Var2.e(onBack) ? 256 : 128;
        }
        int i18 = i17;
        if ((i18 & 731) == 146 && y0Var2.v()) {
            y0Var2.O();
            y0Var = y0Var2;
        } else {
            Object obj = j1.e1.f275590a;
            int i19 = v1.t.f377779a1;
            v1.p pVar2 = v1.p.f377778d;
            v1.t tVarG = z0.a2.g(w0.b.c(z0.a3.g(z0.a3.f(pVar2, 0.0f, 1, null), 56), a2.a0.b(1535619839), null, 2, null), 16, 0.0f, 2, null);
            int i26 = v1.d.f377760a;
            v1.c cVar = v1.a.f377757j;
            y0Var2.U(693286680);
            z0.p pVar3 = z0.p.f440844a;
            o2.s0 s0VarA = z0.n2.a(z0.p.f440845b, cVar, y0Var2, 48);
            y0Var2.U(-1323940314);
            i3.f fVar = (i3.f) y0Var2.i(androidx.compose.ui.platform.m2.f6320e);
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
            y0Var2.U(-678309503);
            z0.q2 q2Var = z0.q2.f440859a;
            y0Var2.U(679325774);
            if (z16) {
                v1.t tVarI = z0.a2.i(w0.d0.d(pVar2, false, null, null, onBack, 7, null), 0.0f, 0.0f, 8, 0.0f, 11, null);
                long jB = i3.u.b(24);
                b3.r rVar = b3.r.f11480e;
                b3.r rVar2 = b3.r.f11486n;
                int i27 = a2.y.f778k;
                z17 = false;
                pVar = pVar2;
                h1.v4.c("< ", tVarI, a2.y.f769b, jB, null, rVar2, null, 0L, null, null, 0L, 0, false, 0, null, null, y0Var2, 200070, 0, 65488);
            } else {
                z17 = false;
                pVar = pVar2;
            }
            y0Var2.o(z17);
            long jB2 = i3.u.b(18);
            b3.r rVar3 = b3.r.f11480e;
            b3.r rVar4 = b3.r.f11486n;
            int i28 = a2.y.f778k;
            h1.v4.c(title, z0.o2.a(q2Var, pVar, 1.0f, false, 2, null), a2.y.f769b, jB2, null, rVar4, null, 0L, null, new h3.f(z16 ? 5 : 3), 0L, 0, false, 0, null, null, y0Var2, (i18 & 14) | 200064, 0, 64976);
            y0Var = y0Var2;
            y0Var.o(false);
            y0Var.o(false);
            y0Var.o(true);
            y0Var.o(false);
            y0Var.o(false);
        }
        j1.e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((j1.k3) e4VarQ).f275697d = new d1(this, title, z16, onBack, i16);
        }
    }

    public final void H6(e1 navController, di5.p content, j1.o oVar, int i16) {
        int i17;
        kotlin.jvm.internal.o.g(navController, "navController");
        kotlin.jvm.internal.o.g(content, "content");
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(-420185492);
        if ((i16 & 14) == 0) {
            i17 = (y0Var.e(navController) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i16 & 112) == 0) {
            i17 |= y0Var.e(content) ? 32 : 16;
        }
        if ((i16 & y61.h.CTRL_INDEX) == 0) {
            i17 |= y0Var.e(this) ? 256 : 128;
        }
        int i18 = i17;
        if ((i18 & 731) == 146 && y0Var.v()) {
            y0Var.O();
        } else {
            Object obj = j1.e1.f275590a;
            v1.p pVar = v1.p.f377778d;
            v1.t tVarE = z0.a3.e(pVar, 0.0f, 1, null);
            y0Var.U(-483455358);
            o2.s0 s0VarA = z0.j0.a(z0.p.f440847d, v1.a.f377758k, y0Var, 0);
            y0Var.U(-1323940314);
            j1.g3 g3Var = androidx.compose.ui.platform.m2.f6320e;
            i3.f fVar = (i3.f) y0Var.i(g3Var);
            j1.g3 g3Var2 = androidx.compose.ui.platform.m2.f6326k;
            i3.s sVar = (i3.s) y0Var.i(g3Var2);
            j1.g3 g3Var3 = androidx.compose.ui.platform.m2.f6330o;
            androidx.compose.ui.platform.q4 q4Var = (androidx.compose.ui.platform.q4) y0Var.i(g3Var3);
            q2.g.P0.getClass();
            di5.a aVar = q2.f.f332387b;
            di5.q qVarA = o2.f0.a(tVarE);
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
            t1.i0 i0Var = navController.f132931a;
            String str = ((l1) ph5.n0.g0(i0Var)).f133015a;
            boolean z17 = !kotlin.jvm.internal.o.b((l1) ph5.n0.g0(i0Var), h1.f132963b);
            y0Var.U(-865002006);
            boolean zE = y0Var.e(navController);
            Object objY = y0Var.y();
            if (zE || objY == j1.n.f275719a) {
                objY = new f1(navController);
                y0Var.g0(objY);
            }
            y0Var.o(false);
            G6(str, z17, (di5.a) objY, y0Var, (i18 << 3) & 7168);
            v1.t tVarA = z0.k0.a(m0Var, pVar, 1.0f, false, 2, null);
            y0Var.U(733328855);
            o2.s0 s0VarC = z0.y.c(v1.a.f377748a, false, y0Var, 0);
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
            content.invoke(y0Var, Integer.valueOf((i18 >> 3) & 14));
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
            ((j1.k3) e4VarQ).f275697d = new g1(this, navController, content, i16);
        }
    }

    public final void I6(di5.l onClick, j1.o oVar, int i16) {
        int i17;
        kotlin.jvm.internal.o.g(onClick, "onClick");
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(676216731);
        if ((i16 & 14) == 0) {
            i17 = (y0Var.e(onClick) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i16 & 112) == 0) {
            i17 |= y0Var.e(this) ? 32 : 16;
        }
        if ((i17 & 91) == 18 && y0Var.v()) {
            y0Var.O();
        } else {
            Object obj = j1.e1.f275590a;
            F6(onClick, y0Var, (i17 & 112) | (i17 & 14));
        }
        j1.e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((j1.k3) e4VarQ).f275697d = new m1(this, onClick, i16);
        }
    }

    public final void J6(j1.o oVar, int i16) {
        int i17;
        j1.y0 y0Var;
        GameDebugView gameDebugView;
        j1.y0 y0Var2 = (j1.y0) oVar;
        y0Var2.V(-492373598);
        if ((i16 & 14) == 0) {
            i17 = (y0Var2.e(this) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i17 & 11) == 2 && y0Var2.v()) {
            y0Var2.O();
            y0Var = y0Var2;
            gameDebugView = this;
        } else {
            Object obj = j1.e1.f275590a;
            int i18 = v1.t.f377779a1;
            v1.p pVar = v1.p.f377778d;
            v1.t tVarE = z0.a3.e(pVar, 0.0f, 1, null);
            y0Var2.U(-483455358);
            z0.p pVar2 = z0.p.f440844a;
            z0.l lVar = z0.p.f440847d;
            int i19 = v1.d.f377760a;
            o2.s0 s0VarA = z0.j0.a(lVar, v1.a.f377758k, y0Var2, 0);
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
            di5.q qVarA = o2.f0.a(tVarE);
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
            Context context = (Context) y0Var2.i(androidx.compose.ui.platform.a1.f6187b);
            y0Var2.U(-412300447);
            Object objY = y0Var2.y();
            int i26 = j1.o.f275753a;
            Object obj2 = j1.n.f275719a;
            if (objY == obj2) {
                objY = j1.r4.c(M6(), null, 2, null);
                y0Var2.g0(objY);
            }
            j1.u2 u2Var = (j1.u2) objY;
            y0Var2.o(false);
            v1.t tVarG = z0.a3.g(pVar, 100);
            y0Var2.U(733328855);
            int i27 = i17;
            o2.s0 s0VarC = z0.y.c(v1.a.f377748a, false, y0Var2, 0);
            y0Var2.U(-1323940314);
            i3.f fVar3 = (i3.f) y0Var2.i(g3Var);
            i3.s sVar2 = (i3.s) y0Var2.i(g3Var2);
            androidx.compose.ui.platform.q4 q4Var2 = (androidx.compose.ui.platform.q4) y0Var2.i(g3Var3);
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
            String str = (String) u2Var.getValue();
            y0Var2.U(-348136195);
            boolean zE = y0Var2.e(u2Var);
            Object objY2 = y0Var2.y();
            if (zE || objY2 == obj2) {
                objY2 = new n1(u2Var);
                y0Var2.g0(objY2);
            }
            di5.l lVar2 = (di5.l) objY2;
            y0Var2.o(false);
            float f16 = 8;
            h1.b1.a(str, lVar2, w0.b.b(z0.a3.f(z0.a2.f(pVar, f16, f16), 0.0f, 1, null), a2.a0.c(4292934069L), e1.f.a(10)), false, false, null, null, null, null, null, false, null, null, null, false, 0, null, null, null, y0Var2, 48, 0, 524280);
            y0Var2.o(false);
            y0Var2.o(false);
            y0Var2.o(true);
            y0Var2.o(false);
            y0Var2.o(false);
            int i28 = (i27 << 9) & 7168;
            y0Var = y0Var2;
            E6(context, "\u89e6\u53d1\u6570\u636e\u5e93\u6e05\u7406", o1.f133237d, y0Var2, i28 | com.tencent.mm.plugin.appbrand.jsapi.appdownload.v.CTRL_INDEX);
            y0Var.U(-412299716);
            gameDebugView = this;
            boolean zE2 = y0Var.e(u2Var) | y0Var.e(gameDebugView);
            Object objY3 = y0Var.y();
            if (zE2 || objY3 == obj2) {
                objY3 = new p1(gameDebugView, u2Var);
                y0Var.g0(objY3);
            }
            y0Var.o(false);
            int i29 = i28 | 56;
            E6(context, "\u6e05\u9664\u7ea2\u70b9\u7b7e\u540d\u7b97\u6cd5\u7f13\u5b58", (di5.a) objY3, y0Var, i29);
            y0Var.U(-412299392);
            boolean zE3 = y0Var.e(u2Var) | y0Var.e(gameDebugView);
            Object objY4 = y0Var.y();
            if (zE3 || objY4 == obj2) {
                objY4 = new q1(gameDebugView, u2Var);
                y0Var.g0(objY4);
            }
            y0Var.o(false);
            E6(context, "\u8bbe\u7f6e\u7ea2\u70b9\u9a8c\u8bc1\u6a21\u5f0fNone", (di5.a) objY4, y0Var, i29);
            y0Var.U(-412299108);
            boolean zE4 = y0Var.e(u2Var) | y0Var.e(gameDebugView);
            Object objY5 = y0Var.y();
            if (zE4 || objY5 == obj2) {
                objY5 = new r1(gameDebugView, u2Var);
                y0Var.g0(objY5);
            }
            y0Var.o(false);
            E6(context, "\u8bbe\u7f6e\u7ea2\u70b9\u9a8c\u8bc1\u6a21\u5f0fTest", (di5.a) objY5, y0Var, i29);
            y0Var.U(-412298825);
            boolean zE5 = y0Var.e(u2Var) | y0Var.e(gameDebugView);
            Object objY6 = y0Var.y();
            if (zE5 || objY6 == obj2) {
                objY6 = new s1(gameDebugView, u2Var);
                y0Var.g0(objY6);
            }
            y0Var.o(false);
            E6(context, "\u8bbe\u7f6e\u7ea2\u70b9\u9a8c\u8bc1\u6a21\u5f0fFull", (di5.a) objY6, y0Var, i29);
            y0Var.o(false);
            y0Var.o(false);
            y0Var.o(true);
            y0Var.o(false);
            y0Var.o(false);
            Object obj3 = j1.e1.f275590a;
        }
        j1.e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((j1.k3) e4VarQ).f275697d = new t1(gameDebugView, i16);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x04e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void K6(j1.o r70, int r71) {
        /*
            Method dump skipped, instructions count: 1277
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.ui.GameDebugView.K6(j1.o, int):void");
    }

    public final void L6(j1.o oVar, int i16) {
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(-427031971);
        if ((i16 & 1) == 0 && y0Var.v()) {
            y0Var.O();
        } else {
            Object obj = j1.e1.f275590a;
            y0Var.U(-910470019);
            Object objY = y0Var.y();
            Object obj2 = j1.n.f275719a;
            if (objY == obj2) {
                i2[] i2VarArr = {new i2("GameDebugID.DeleteDuplicatedID", "\u5220\u9664\u91cd\u590d\u7684\u6d88\u606fID", "\u53ef\u53cd\u590d\u53d1\u9001\u540c\u4e00\u4e2a\u7ea2\u70b9", com.tencent.mm.plugin.game.model.w.b("GameDebugID.DeleteDuplicatedID")), new i2("GameDebugID.UnrestrictedExposure", "\u7ea2\u70b9\u66dd\u5149\u65f6\u95f4\u4e0d\u53d7\u9650\u5236", "\u4e0d\u53d7\u65f6\u95f4\u95f4\u9694\u9650\u5236", com.tencent.mm.plugin.game.model.w.b("GameDebugID.UnrestrictedExposure")), new i2("GameDebugID.NoTimeExpired", "\u7ea2\u70b9\u4e0d\u4f1a\u8fc7\u671f", null, com.tencent.mm.plugin.game.model.w.b("GameDebugID.NoTimeExpired")), new i2("GameDebugID.NoExposureDayLimit", "\u7ea2\u70b9\u66dd\u5149\u6bcf\u5929\u6b21\u6570\u4e0d\u53d7\u9650\u5236", null, com.tencent.mm.plugin.game.model.w.b("GameDebugID.NoExposureDayLimit")), new i2("GameDebugID.EnableReddotMock", "\u542f\u7528\u7ea2\u70b9Mock", null, com.tencent.mm.plugin.game.model.w.b("GameDebugID.EnableReddotMock")), new i2("GameDebugID.ForceSinatureRequestFail", "\u5f3a\u5236\u7ea2\u70b9\u7b7e\u540d\u8bf7\u6c42\u5931\u8d25", null, com.tencent.mm.plugin.game.model.w.b("GameDebugID.ForceSinatureRequestFail")), new i2("GameDebugID.ForceSignatureVerifyFail", "\u5f3a\u5236\u7ea2\u70b9\u7b7e\u540d\u6821\u9a8c\u5931\u8d25", null, com.tencent.mm.plugin.game.model.w.b("GameDebugID.ForceSignatureVerifyFail"))};
                t1.i0 i0Var = new t1.i0();
                i0Var.addAll(ph5.z.u0(i2VarArr));
                y0Var.g0(i0Var);
                objY = i0Var;
            }
            t1.i0 i0Var2 = (t1.i0) objY;
            y0Var.o(false);
            v1.t tVarC = w0.b.c(z0.a3.e(v1.p.f377778d, 0.0f, 1, null), a2.y.f773f, null, 2, null);
            y0Var.U(-910467971);
            boolean zE = y0Var.e(i0Var2);
            Object objY2 = y0Var.y();
            if (zE || objY2 == obj2) {
                objY2 = new g2(i0Var2);
                y0Var.g0(objY2);
            }
            y0Var.o(false);
            a1.f.a(tVarC, null, null, false, null, null, null, false, (di5.l) objY2, y0Var, 100663296, 254);
        }
        j1.e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((j1.k3) e4VarQ).f275697d = new h2(this, i16);
        }
    }

    public final String M6() {
        vv2.c4 c4VarN = com.tencent.mm.plugin.game.commlib.i.n();
        int i16 = c4VarN != null ? c4VarN.f386316d : 0;
        int iM = com.tencent.mm.sdk.platformtools.r4.H("game_redot").m("gamecenter.reddot.signatureConfigCount");
        return (i16 != 0 ? i16 != 1 ? i16 != 2 ? "" : "\u7ea2\u70b9\u9a8c\u8bc1\u6a21\u5f0f: \u5b8c\u5168\u6821\u9a8c" : "\u7ea2\u70b9\u9a8c\u8bc1\u6a21\u5f0f: \u4ec5\u4e0a\u62a5" : "\u7ea2\u70b9\u9a8c\u8bc1\u6a21\u5f0f: \u5173\u95ed").concat("\n") + "\u7b97\u6cd5\u914d\u7f6e\u8bb0\u5f55\u6570: " + iM;
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.e8b);
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.cg7);
        ComposeView composeView = new ComposeView(this, null, 0, 6, null);
        composeView.setContent(q1.i.c(-1318579466, true, new l2(this)));
        viewGroup.addView(composeView);
    }
}
