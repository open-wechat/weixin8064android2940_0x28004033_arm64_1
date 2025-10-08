package com.tencent.mm.plugin.appbrand.floatball;

import android.view.View;
import com.tencent.mm.plugin.appbrand.AppBrandRuntimeWCAccessible;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.ball.service.m4;
import com.tencent.mm.plugin.ball.service.o4;
import com.tencent.mm.plugin.ball.service.z4;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes8.dex */
public class l extends m4 {

    /* renamed from: v */
    public final k6 f73690v;

    /* renamed from: w */
    public boolean f73691w;

    public l(n nVar, k6 k6Var) {
        super(nVar);
        this.f73690v = k6Var;
        m2.j("MicroMsg.AppBrandFloatBallHelper", "create, runtime:%s", Integer.valueOf(k6Var.hashCode()));
    }

    @Override // com.tencent.mm.plugin.ball.service.d
    public boolean C1() {
        return this.f87776n.t();
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d
    public void E1() {
        k6 k6Var = this.f73690v;
        m2.j("MicroMsg.AppBrandFloatBallHelper", "onEnterPage, runtime:%s", Integer.valueOf(k6Var.hashCode()));
        if (AppBrandRuntimeWCAccessible.isGame(k6Var)) {
            s2();
        } else {
            super.E1();
        }
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d
    public void F1() {
        m2.j("MicroMsg.AppBrandFloatBallHelper", "onExitPage, runtime:%s", Integer.valueOf(this.f73690v.hashCode()));
        super.F1();
        this.f73691w = false;
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d
    public void O1() {
        q2();
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d
    public void P1() {
        this.f87783u = false;
        m2.j("MicroMsg.AppBrandFloatBallHelper", "onReceivedFinishWhenSwitchBallEvent, runtime:%s", Integer.valueOf(this.f73690v.hashCode()));
        this.f87776n.q(true);
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d
    public boolean R1() {
        AppBrandStatObject appBrandStatObject = this.f73690v.a0().R1;
        return appBrandStatObject != null && appBrandStatObject.f82713f == 1131;
    }

    @Override // com.tencent.mm.plugin.ball.service.m4
    public void g2(z4 z4Var) {
        k6 k6Var = this.f73690v;
        o0 o0Var = (o0) k6Var.Y(o0.class);
        if (o0Var != null && o0Var.z2()) {
            o0Var.A2(k6Var.U(), new j(this, z4Var));
            return;
        }
        m2.j("MicroMsg.AppBrandFloatBallHelper", "beforeOnMenuFloatBallSelected, not show vpip tip", null);
        if (z4Var != null) {
            ((o4) z4Var).a();
        }
    }

    @Override // com.tencent.mm.plugin.ball.service.m4
    public boolean m2() {
        return R1() && !this.f73691w;
    }

    @Override // com.tencent.mm.plugin.ball.service.m4
    public void n2() {
        wh1.w wVar = this.f87776n;
        if (wVar.f()) {
            wVar.q(false);
        }
    }

    @Override // com.tencent.mm.plugin.ball.service.m4
    public boolean p2(int i16) {
        m2.j("MicroMsg.AppBrandFloatBallHelper", "onClose, runtime:%s", Integer.valueOf(this.f73690v.hashCode()));
        return super.p2(i16);
    }

    @Override // com.tencent.mm.plugin.ball.service.m4
    public void r2() {
        m2.j("MicroMsg.AppBrandFloatBallHelper", "onDestroy, runtime:%s", Integer.valueOf(this.f73690v.hashCode()));
        super.r2();
    }

    @Override // com.tencent.mm.plugin.ball.service.d
    public boolean t1() {
        return !this.f73690v.a0().U1;
    }

    @Override // com.tencent.mm.plugin.ball.service.m4
    public void t2() {
        m2.j("MicroMsg.AppBrandFloatBallHelper", "resetAnimateView", null);
        View viewU = this.f87776n.u();
        if (viewU != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewU, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/floatball/AppBrandFloatBallHelper", "resetAnimateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewU.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewU, "com/tencent/mm/plugin/appbrand/floatball/AppBrandFloatBallHelper", "resetAnimateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList2);
            ie0.a.d(viewU, arrayList2.toArray(), "com/tencent/mm/plugin/appbrand/floatball/AppBrandFloatBallHelper", "resetAnimateView", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            viewU.setAlpha(((Float) arrayList2.get(0)).floatValue());
            ie0.a.f(viewU, "com/tencent/mm/plugin/appbrand/floatball/AppBrandFloatBallHelper", "resetAnimateView", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            viewU.setScaleX(1.0f);
            viewU.setScaleY(1.0f);
            viewU.setTranslationX(0.0f);
            viewU.setTranslationY(0.0f);
            viewU.setClipToOutline(false);
        }
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d, zh1.t
    public void x(int i16, String str) {
        m2.j("MicroMsg.AppBrandFloatBallHelper", "onCreate, type:%s, key:%s", Integer.valueOf(i16), str);
        super.x(i16, str);
        U1(1);
    }
}
