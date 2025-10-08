package com.tencent.mm.plugin.luckymoney.ui;

import android.view.animation.Animation;

/* loaded from: classes10.dex */
public class lg implements Animation.AnimationListener {

    /* renamed from: a */
    public final /* synthetic */ mg f138527a;

    public lg(mg mgVar) {
        this.f138527a = mgVar;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
        this.f138527a.f138576a.B.setVisibility(0);
    }
}
