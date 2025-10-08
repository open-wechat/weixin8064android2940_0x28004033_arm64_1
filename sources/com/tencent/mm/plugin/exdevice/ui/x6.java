package com.tencent.mm.plugin.exdevice.ui;

import android.view.animation.Animation;

/* loaded from: classes13.dex */
public class x6 implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ExdeviceRankListHeaderView f94178a;

    public x6(ExdeviceRankListHeaderView exdeviceRankListHeaderView) {
        this.f94178a = exdeviceRankListHeaderView;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        this.f94178a.f93809e.setVisibility(4);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
        this.f94178a.f93809e.setVisibility(0);
    }
}
