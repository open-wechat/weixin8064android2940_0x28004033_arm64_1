package com.tencent.mm.plugin.finder.live.view;

import android.view.animation.Animation;

/* loaded from: classes6.dex */
public final class c7 implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderLiveGameWelfareTaskProgressView f109827a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FinderLiveGameWelfareTaskProgressItemView f109828b;

    public c7(FinderLiveGameWelfareTaskProgressView finderLiveGameWelfareTaskProgressView, FinderLiveGameWelfareTaskProgressItemView finderLiveGameWelfareTaskProgressItemView) {
        this.f109827a = finderLiveGameWelfareTaskProgressView;
        this.f109828b = finderLiveGameWelfareTaskProgressItemView;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveGameWelfareTaskProgressView", "#render animatorOut onAnimationEnd", null);
        this.f109827a.f109562g.removeView(this.f109828b);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
