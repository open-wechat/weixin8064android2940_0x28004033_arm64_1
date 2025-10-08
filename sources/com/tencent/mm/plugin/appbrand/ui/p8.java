package com.tencent.mm.plugin.appbrand.ui;

import android.view.animation.Animation;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;

/* loaded from: classes8.dex */
public class p8 extends y45.h0 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f84692a = false;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntime f84693b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Runnable f84694c;

    public p8(t8 t8Var, AppBrandRuntime appBrandRuntime, Runnable runnable) {
        this.f84693b = appBrandRuntime;
        this.f84694c = runnable;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        Runnable runnable = this.f84694c;
        if (runnable != null) {
            com.tencent.mm.sdk.platformtools.x3.h(runnable);
        }
    }

    @Override // y45.h0, android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
        AppBrandRuntime appBrandRuntime = this.f84693b;
        if (!(appBrandRuntime instanceof com.tencent.mm.plugin.appbrand.k6) || this.f84692a) {
            return;
        }
        com.tencent.mm.plugin.appbrand.widget.halfscreen.j0 j0Var = ((com.tencent.mm.plugin.appbrand.k6) appBrandRuntime).f79175w2;
        long duration = animation.getDuration();
        yd1.h hVar = j0Var.f85929e;
        hVar.d(hVar.h(), 0, duration);
        this.f84692a = true;
    }
}
