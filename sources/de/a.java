package de;

import android.animation.ValueAnimator;
import android.content.Context;
import com.tencent.mm.plugin.appbrand.page.g3;
import com.tencent.mm.plugin.appbrand.page.qd;
import com.tencent.mm.plugin.appbrand.page.u2;
import com.tencent.mm.plugin.appbrand.page.w4;
import com.tencent.mm.plugin.appbrand.report.model.g;
import com.tencent.mm.plugin.appbrand.report.model.s;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import eb1.b;
import g4.a1;
import g4.o1;
import ge.n;
import java.util.WeakHashMap;

/* loaded from: classes8.dex */
public abstract class a extends g3 {
    public long I;

    /* renamed from: J */
    public s f210296J;

    public a(Context context, n nVar) {
        super(context, nVar);
        this.I = 0L;
        if (!nVar.L1()) {
            Z(eb1.n.f220067e, new eb1.a());
        }
        Z(eb1.n.f220066d, new b());
        getReporter();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.g3
    public void C() {
        super.C();
        if (getPageCount() > 0) {
            getReporter().j((com.tencent.luggage.sdk.jsapi.component.b) getCurrentPage().getCurrentPageView());
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.page.g3
    public void E() {
        super.E();
        if (getPageCount() > 0) {
            getReporter().b((com.tencent.luggage.sdk.jsapi.component.b) getCurrentPage().getCurrentPageView());
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.page.g3
    public w4 F(u2 u2Var, u2 u2Var2) {
        w4 w4VarF = super.F(u2Var, u2Var2);
        getReporter().g(0L);
        getReporter().e((com.tencent.luggage.sdk.jsapi.component.b) u2Var2.getCurrentPageView(), (com.tencent.luggage.sdk.jsapi.component.b) u2Var.getCurrentPageView(), qd.NAVIGATE_BACK);
        return w4VarF;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.g3
    public void G(u2 u2Var, u2 u2Var2, qd qdVar) {
        super.G(u2Var, u2Var2, qdVar);
        long jCurrentTimeMillis = System.currentTimeMillis() - this.I;
        getReporter().m(jCurrentTimeMillis, qdVar);
        m2.j("Luggage.AppBrandPageContainerLU", "onNavigateEnd received, appId:%s, time: %d", getAppId(), Long.valueOf(jCurrentTimeMillis));
        getReporter().e((com.tencent.luggage.sdk.jsapi.component.b) u2Var2.getCurrentPageView(), u2Var == null ? null : (com.tencent.luggage.sdk.jsapi.component.b) u2Var.getCurrentPageView(), qdVar);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.g3
    public w4 H(u2 u2Var, u2 u2Var2, qd qdVar, String str, boolean z16) {
        this.I = System.currentTimeMillis();
        return super.H(u2Var, u2Var2, qdVar, str, z16);
    }

    public s getReporter() {
        if (this.f210296J == null) {
            this.f210296J = new g(getRuntime());
        }
        return this.f210296J;
    }

    @Override // android.view.View
    public final boolean post(Runnable runnable) {
        if (runnable == null) {
            return false;
        }
        WeakHashMap weakHashMap = o1.f235921a;
        if (a1.b(this) || getRuntime() == null || !getRuntime().x1()) {
            return super.post(runnable);
        }
        x3.h(runnable);
        return true;
    }

    @Override // android.view.View
    public final boolean postDelayed(Runnable runnable, long j16) {
        if (runnable == null) {
            return false;
        }
        WeakHashMap weakHashMap = o1.f235921a;
        if (a1.b(this) || getRuntime() == null || !getRuntime().x1()) {
            return super.postDelayed(runnable, j16);
        }
        x3.i(runnable, j16);
        return true;
    }

    @Override // android.view.View
    public final void postOnAnimation(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        WeakHashMap weakHashMap = o1.f235921a;
        if (a1.b(this) || getRuntime() == null || !getRuntime().x1()) {
            super.postOnAnimation(runnable);
        } else {
            x3.i(runnable, ValueAnimator.getFrameDelay());
        }
    }

    @Override // android.view.View
    public final void postOnAnimationDelayed(Runnable runnable, long j16) {
        if (runnable == null) {
            return;
        }
        WeakHashMap weakHashMap = o1.f235921a;
        if (a1.b(this) || getRuntime() == null || !getRuntime().x1()) {
            super.postOnAnimationDelayed(runnable, j16);
        } else {
            x3.i(runnable, ValueAnimator.getFrameDelay() + j16);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.page.g3
    public n getRuntime() {
        return (n) super.getRuntime();
    }
}
