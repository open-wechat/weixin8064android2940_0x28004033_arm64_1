package com.tencent.mm.plugin.aa.ui;

import android.view.animation.Animation;

/* loaded from: classes7.dex */
public class q2 implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LaunchAAByPersonAmountSelectUI f68564a;

    public q2(LaunchAAByPersonAmountSelectUI launchAAByPersonAmountSelectUI) {
        this.f68564a = launchAAByPersonAmountSelectUI;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        this.f68564a.f68305p.sendAccessibilityEvent(128);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
