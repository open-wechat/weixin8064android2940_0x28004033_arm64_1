package com.tencent.mm.plugin.aa.ui;

import android.view.animation.Animation;

/* loaded from: classes7.dex */
public class z3 implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LaunchAAUI f68686a;

    public z3(LaunchAAUI launchAAUI) {
        this.f68686a = launchAAUI;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        this.f68686a.V.sendAccessibilityEvent(128);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
