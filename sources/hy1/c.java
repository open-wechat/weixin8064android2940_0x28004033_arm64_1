package hy1;

import android.util.Pair;
import com.tencent.mm.sdk.platformtools.m2;
import cy1.k;
import cy1.m;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import wq4.es4;
import wq4.ks4;
import wq4.sm3;
import wq4.wo5;

/* loaded from: classes14.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final Map f265612a;

    /* renamed from: b, reason: collision with root package name */
    public final ie0.d f265613b;

    public c() {
        HashMap map = new HashMap();
        this.f265612a = map;
        this.f265613b = new b(null);
        ArrayList arrayList = new ArrayList();
        arrayList.add(Pair.create("show", "(Landroid/animation/AnimatorListenerAdapter;)V"));
        arrayList.add(Pair.create("hide", "(Landroid/animation/AnimatorListenerAdapter;)V"));
        map.put("com/tencent/mm/plugin/ball/view/FloatMenuView", arrayList);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Pair.create("onAttachedToWindow", "()V"));
        arrayList2.add(Pair.create("onDetachedFromWindow", "()V"));
        arrayList2.add(Pair.create("show", "(ZLandroid/animation/AnimatorListenerAdapter;)V"));
        arrayList2.add(Pair.create("hide", "(Landroid/animation/AnimatorListenerAdapter;)V"));
        map.put("com/tencent/mm/plugin/ball/view/FloatBallView", arrayList2);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(Pair.create("onFloatMenuBackgroundClicked", "()V"));
        arrayList3.add(Pair.create("onFloatMenuBackPressed", "()V"));
        arrayList3.add(Pair.create("onFloatMenuItemClicked", "(Lcom/tencent/mm/plugin/ball/model/BallInfo;)V"));
        arrayList3.add(Pair.create("onFloatMenuItemRemoved", "(Lcom/tencent/mm/plugin/ball/model/BallInfo;I)V"));
        map.put("com/tencent/mm/plugin/ball/listener/OnFloatMenuViewListener", arrayList3);
    }

    public final void a(ks4 ks4Var, boolean z16, int i16, int i17, long j16) {
        if (ks4Var == null) {
            m2.e("HABBYGE-MALI.FloatBallSessionHandler", "_exitFloatSession, \u4e0d\u662f\u5408\u6cd5session !!!", null);
        } else {
            m2.j("HABBYGE-MALI.FloatBallSessionHandler", "_exitFloatSession, curSession: %s, %d, %d", ks4Var.f403407d, Integer.valueOf(i16), Integer.valueOf(i17));
            ay1.c.g().t(ks4Var, j16);
        }
        wo5 wo5VarA = k.a();
        if (wo5VarA == null) {
            return;
        }
        if (!wo5VarA.f413586h) {
            m2.j("HABBYGE-MALI.FloatBallSessionHandler", "_onFloatSessionExit, lastValidateSession[FALSE], finish=%b, floatClickEvent=%s, floatEventType=%s", Boolean.valueOf(z16), Integer.valueOf(i16), Integer.valueOf(i17));
            if (!z16 && i16 == 1 && i17 == 1) {
                ay1.c cVarG = ay1.c.g();
                es4 es4Var = wo5VarA.f413583e;
                cVarG.x(es4Var.f398481m, es4Var.f398482n, j16);
                es4 es4Var2 = wo5VarA.f413583e;
                dy1.b.b(null, es4Var2.f398481m, es4Var2.f398482n, j16);
                return;
            }
            return;
        }
        ks4 ks4Var2 = wo5VarA.f413582d;
        String strB = com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.b(ks4Var2.f403407d);
        if (strB == null) {
            return;
        }
        ks4 ks4VarC = cy1.c.c(ks4Var2, strB + "_" + j16, j16);
        sm3 sm3VarB = fx1.b.b(ks4Var2.f403407d);
        if (sm3VarB != null) {
            m2.j("HABBYGE-MALI.FloatBallSessionHandler", "restoreLastSesssion, curPage: %s", sm3VarB.f410014g);
            dy1.b.b(ks4VarC, sm3VarB.f410011d, sm3VarB.f410019o, j16);
        }
        String strB2 = m.b();
        if (strB2 == null) {
            strB2 = "";
        }
        ks4VarC.f403422v = strB2;
        cy1.c.a(ks4VarC);
        ay1.c.g().v(ks4VarC);
    }
}
