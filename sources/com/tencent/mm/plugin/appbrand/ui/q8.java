package com.tencent.mm.plugin.appbrand.ui;

import android.view.animation.Animation;

/* loaded from: classes8.dex */
public class q8 extends y45.h0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Runnable f84735a;

    public q8(t8 t8Var, Runnable runnable) {
        this.f84735a = runnable;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        Runnable runnable = this.f84735a;
        if (runnable != null) {
            com.tencent.mm.sdk.platformtools.x3.h(runnable);
        }
    }
}
