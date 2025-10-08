package com.tencent.mm.plugin.appbrand.ui;

import android.view.animation.Animation;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;

/* loaded from: classes8.dex */
public class n8 extends y45.h0 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f84652a = false;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntime f84653b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Runnable f84654c;

    public n8(t8 t8Var, AppBrandRuntime appBrandRuntime, Runnable runnable) {
        this.f84653b = appBrandRuntime;
        this.f84654c = runnable;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        Runnable runnable = this.f84654c;
        if (runnable != null) {
            com.tencent.mm.sdk.platformtools.x3.h(runnable);
        }
    }

    @Override // y45.h0, android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
        AppBrandRuntime appBrandRuntime = this.f84653b;
        if (appBrandRuntime instanceof com.tencent.mm.plugin.appbrand.k6) {
            if (!this.f84652a) {
                com.tencent.mm.plugin.appbrand.widget.halfscreen.j0 j0Var = ((com.tencent.mm.plugin.appbrand.k6) appBrandRuntime).f79175w2;
                j0Var.f85929e.reset();
                j0Var.s(animation.getDuration());
            }
            this.f84652a = true;
        }
    }
}
