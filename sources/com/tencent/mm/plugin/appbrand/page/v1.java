package com.tencent.mm.plugin.appbrand.page;

import android.view.animation.Animation;

/* loaded from: classes8.dex */
public final class v1 extends y45.h0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w1 f82057a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Runnable f82058b;

    public v1(w1 w1Var, Runnable runnable) {
        this.f82057a = w1Var;
        this.f82058b = runnable;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        this.f82057a.f82087J = null;
        Runnable runnable = this.f82058b;
        if (runnable != null) {
            runnable.run();
        }
    }
}
