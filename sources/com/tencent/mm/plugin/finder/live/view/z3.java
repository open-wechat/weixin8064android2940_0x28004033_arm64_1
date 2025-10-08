package com.tencent.mm.plugin.finder.live.view;

import android.animation.ValueAnimator;

/* loaded from: classes3.dex */
public final class z3 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveCameraOptBeautyPowerfulSuitView f110440d;

    public z3(FinderLiveCameraOptBeautyPowerfulSuitView finderLiveCameraOptBeautyPowerfulSuitView) {
        this.f110440d = finderLiveCameraOptBeautyPowerfulSuitView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        FinderLiveCameraOptBeautyPowerfulSuitView finderLiveCameraOptBeautyPowerfulSuitView = this.f110440d;
        if (!finderLiveCameraOptBeautyPowerfulSuitView.suitMode) {
            fFloatValue = 1 - fFloatValue;
        }
        FinderLiveCameraOptBeautyPowerfulSuitView.d(finderLiveCameraOptBeautyPowerfulSuitView, fFloatValue);
    }
}
