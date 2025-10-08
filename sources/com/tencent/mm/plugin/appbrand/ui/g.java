package com.tencent.mm.plugin.appbrand.ui;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;

/* loaded from: classes8.dex */
public class g extends FrameLayout implements tc, uc, vc, com.tencent.mm.plugin.appbrand.launching.y4 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.k6 f84495d;

    /* renamed from: e, reason: collision with root package name */
    public final tc f84496e;

    /* renamed from: f, reason: collision with root package name */
    public g11.q f84497f;

    /* renamed from: g, reason: collision with root package name */
    public final g11.l0 f84498g;

    public g(Context context, AppBrandRuntime appBrandRuntime, tc tcVar, g11.l0 l0Var) {
        super(context);
        com.tencent.mm.plugin.appbrand.k6 k6Var = (com.tencent.mm.plugin.appbrand.k6) appBrandRuntime;
        this.f84495d = k6Var;
        this.f84496e = tcVar;
        this.f84498g = l0Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAdLoadingSplash", "initRuntimeAdViewContainer, runtime:%s", k6Var);
        boolean zA = com.tencent.mm.plugin.appbrand.utils.g0.a();
        g11.q qVar = new g11.q(context, k6Var);
        if (zA) {
            qVar.setBackgroundColor(0);
            qVar.setVisibility(8);
        } else {
            ue.z zVar = ue.y.f372556b;
            if (zVar != null ? zVar.isDarkMode() : false) {
                qVar.setBackgroundColor(-16777216);
            } else {
                qVar.setBackgroundColor(-1);
            }
        }
        this.f84497f = qVar;
        qVar.b();
        g11.b bVar = this.f84497f.f235071g;
        if (bVar != null) {
            bVar.a(true, rd1.h0.PageConfig);
        }
        this.f84497f.setForegroundStyle(false);
        this.f84497f.setCloseButtonClickListener(new c(this));
        this.f84497f.setOnHideListener(new d(this));
        this.f84497f.setOptionButtonClickListener(new e(this));
        g11.j.c(this.f84497f);
        if (tcVar != null) {
            addView(tcVar.getView(), new ViewGroup.LayoutParams(-1, -1));
        }
        g11.q qVar2 = this.f84497f;
        if (qVar2 != null) {
            addView(qVar2, new ViewGroup.LayoutParams(-1, -1));
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.xc
    public void a() {
        g11.q qVar = this.f84497f;
        if (qVar != null) {
            if (com.tencent.mm.sdk.platformtools.x3.e()) {
                qVar.setVisibility(8);
            } else {
                com.tencent.mm.sdk.platformtools.x3.h(new g11.n(qVar));
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.uc
    public boolean b() {
        g11.q qVar = this.f84497f;
        return qVar != null && indexOfChild(qVar) >= 0 && this.f84497f.getVisibility() == 0 && g11.a0.a(this.f84495d).f235020a;
    }

    public final void c(Configuration configuration) {
        com.tencent.mm.plugin.appbrand.k6 k6Var = this.f84495d;
        if (k6Var.k0() instanceof com.tencent.mm.plugin.appbrand.platform.window.activity.r0) {
            Activity activityR = ((com.tencent.mm.plugin.appbrand.platform.window.activity.r0) k6Var.k0()).r();
            boolean z16 = configuration.orientation == 2;
            if ((z16 && activityR != null && activityR.isInMultiWindowMode() && activityR.getRequestedOrientation() == 1) || activityR == null) {
                return;
            }
            Window window = activityR.getWindow();
            View decorView = window.getDecorView();
            if (z16) {
                window.addFlags(1024);
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 4 | 256);
            } else {
                if (k6Var.L1()) {
                    return;
                }
                ma.h(window, false, false);
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.vc
    public void f(di5.a aVar) {
        tc tcVar = this.f84496e;
        if (tcVar instanceof vc) {
            ((vc) tcVar).f(aVar);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.uc
    public tc getInternalLoadingSplash() {
        return this.f84496e;
    }

    public int getProgress() {
        tc tcVar = this.f84496e;
        if (tcVar instanceof b9) {
            return ((b9) tcVar).getProgress();
        }
        return -2;
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.uc
    public g11.q getRuntimeAdViewContainer() {
        return this.f84497f;
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.tc
    public View getView() {
        return this;
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.xc
    public void h(boolean z16, String str, wc wcVar) {
        g11.q qVar = this.f84497f;
        if (qVar != null) {
            if (com.tencent.mm.sdk.platformtools.x3.e()) {
                qVar.a(z16, str, wcVar);
            } else {
                com.tencent.mm.sdk.platformtools.x3.h(new g11.l(qVar, z16, str, wcVar));
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.xc
    public void i(di5.a aVar) {
        g11.l0 l0Var = this.f84498g;
        if (l0Var != null) {
            final g11.b0 b0Var = (g11.b0) l0Var;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandSplashAdLogic[AppBrandSplashAd]", "hideLoadingSplashFromRuntime, ShowAdState: %d, isSplashAdFinished:%s, canLoadingSplashFinish:%s", Integer.valueOf(b0Var.f234992e), Boolean.valueOf(b0Var.f234997j), Boolean.valueOf(b0Var.f234998k));
            b0Var.f234998k = true;
            if (!com.tencent.mm.plugin.appbrand.utils.g0.a()) {
                if (!g11.b0.i(b0Var.f234989b) || b0Var.f234992e == 1) {
                    b0Var.h(null);
                }
                b0Var.a();
                return;
            }
            if (b0Var.f235000m != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandSplashAdLogic[AppBrandSplashAd]", "hold splash hide listener, but it exists", null);
            } else if (aVar == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandSplashAdLogic[AppBrandSplashAd]", "hold splash hide listener, which is null", null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandSplashAdLogic[AppBrandSplashAd]", "hold splash hide listener, success", null);
                b0Var.f235000m = aVar;
            }
            if (!g11.m0.L3(b0Var.f234992e) && 10 != b0Var.f234992e) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandSplashAdLogic[AppBrandSplashAd]", "hideLoadingSplashFromRuntime, but splash ad is requesting", null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandSplashAdLogic[AppBrandSplashAd]", "hideLoadingSplashFromRuntime, splash ad closed", null);
                b0Var.h(new di5.a() { // from class: g11.b0$$c
                    @Override // di5.a
                    public final Object invoke() {
                        b0Var.a();
                        return null;
                    }
                });
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.tc
    public void m(String str, String str2) {
        tc tcVar = this.f84496e;
        if (tcVar != null) {
            tcVar.m(str, str2);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.tc
    public void n(int i16) {
        tc tcVar = this.f84496e;
        if (tcVar != null) {
            tcVar.n(i16);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        try {
            if (g11.b0.i(this.f84495d)) {
                g11.q qVar = this.f84497f;
                qVar.getClass();
                if (com.tencent.mm.sdk.platformtools.x3.e()) {
                    qVar.setVisibility(8);
                } else {
                    com.tencent.mm.sdk.platformtools.x3.h(new g11.n(qVar));
                }
            }
            c(getContext().getResources().getConfiguration());
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandAdLoadingSplash", "onAttachedToWindow exception", e16);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.y4
    public void r(int i16) {
        tc tcVar = this.f84496e;
        if (tcVar instanceof com.tencent.mm.plugin.appbrand.launching.y4) {
            ((com.tencent.mm.plugin.appbrand.launching.y4) tcVar).r(i16);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.tc
    public /* bridge */ /* synthetic */ void setAppServiceType(int i16) {
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.tc
    public void setCanShowHideAnimation(boolean z16) {
        this.f84496e.setCanShowHideAnimation(z16);
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.tc
    public void setProgress(int i16) {
        tc tcVar = this.f84496e;
        if (tcVar != null) {
            tcVar.setProgress(i16);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.uc
    public void t() {
        this.f84495d.g1(new f(this));
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.tc
    public void y(di5.a aVar) {
        tc tcVar = this.f84496e;
        if (tcVar != null) {
            tcVar.y(aVar);
        }
    }
}
