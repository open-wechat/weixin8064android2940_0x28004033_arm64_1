package com.tencent.mm.plugin.finder.live.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes13.dex */
public final class u2 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveCameraOptBeautyPowerfulDetailsView f110306d;

    public u2(FinderLiveCameraOptBeautyPowerfulDetailsView finderLiveCameraOptBeautyPowerfulDetailsView) {
        this.f110306d = finderLiveCameraOptBeautyPowerfulDetailsView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationEnd(animation);
        FinderLiveCameraOptBeautyPowerfulDetailsView finderLiveCameraOptBeautyPowerfulDetailsView = this.f110306d;
        finderLiveCameraOptBeautyPowerfulDetailsView.setAlpha(1.0f);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveCameraOptBeautyPowerfulDetailsView", "#reload", null);
        finderLiveCameraOptBeautyPowerfulDetailsView.setSelectedEffect(finderLiveCameraOptBeautyPowerfulDetailsView.getSelectedEffect());
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationStart(animation);
        FinderLiveCameraOptBeautyPowerfulDetailsView finderLiveCameraOptBeautyPowerfulDetailsView = this.f110306d;
        finderLiveCameraOptBeautyPowerfulDetailsView.setAlpha(0.0f);
        finderLiveCameraOptBeautyPowerfulDetailsView.setVisibility(0);
    }
}
