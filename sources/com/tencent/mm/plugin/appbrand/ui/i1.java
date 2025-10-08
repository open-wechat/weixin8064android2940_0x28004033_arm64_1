package com.tencent.mm.plugin.appbrand.ui;

import android.animation.ValueAnimator;
import android.view.animation.LinearInterpolator;

/* loaded from: classes12.dex */
public final class i1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandCircleProgressView f84549d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(AppBrandCircleProgressView appBrandCircleProgressView) {
        super(0);
        this.f84549d = appBrandCircleProgressView;
    }

    @Override // di5.a
    public Object invoke() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(-1.5707964f, 4.712389f);
        valueAnimatorOfFloat.setRepeatMode(1);
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setDuration(this.f84549d.getAnimDuration());
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        return valueAnimatorOfFloat;
    }
}
