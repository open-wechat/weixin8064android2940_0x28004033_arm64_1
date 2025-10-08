package com.tencent.mm.plugin.appbrand.ui;

import android.animation.ValueAnimator;

/* loaded from: classes12.dex */
public final class s1 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandCircleProgressView f84969d;

    public s1(AppBrandCircleProgressView appBrandCircleProgressView) {
        this.f84969d = appBrandCircleProgressView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        long currentPlayTime = animation.getCurrentPlayTime();
        AppBrandCircleProgressView appBrandCircleProgressView = this.f84969d;
        appBrandCircleProgressView.f84124t = currentPlayTime;
        Object animatedValue = animation.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        double dFloatValue = ((Float) animatedValue).floatValue();
        appBrandCircleProgressView.f84125u = appBrandCircleProgressView.getRadius() * ((float) Math.cos(dFloatValue));
        appBrandCircleProgressView.f84126v = appBrandCircleProgressView.getRadius() * ((float) Math.sin(dFloatValue));
        appBrandCircleProgressView.f84127w = (float) ((r8 * 360.0f) / 6.283185307179586d);
        appBrandCircleProgressView.invalidate();
    }
}
