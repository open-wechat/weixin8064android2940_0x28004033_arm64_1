package com.tencent.mm.plugin.appbrand.ui;

import android.view.animation.Animation;

/* loaded from: classes8.dex */
public class o8 extends y45.h0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Runnable f84672a;

    public o8(t8 t8Var, Runnable runnable) {
        this.f84672a = runnable;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        Runnable runnable = this.f84672a;
        if (runnable != null) {
            com.tencent.mm.sdk.platformtools.x3.h(runnable);
        }
    }
}
