package com.tencent.mm.plugin.finder.convert;

import android.animation.ValueAnimator;
import com.tencent.mm.view.RingProgressView;

/* loaded from: classes2.dex */
public final class o1 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RingProgressView f98443d;

    public o1(RingProgressView ringProgressView) {
        this.f98443d = ringProgressView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animator) {
        kotlin.jvm.internal.o.g(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        RingProgressView ringProgressView = this.f98443d;
        ringProgressView.setProgress(iIntValue);
        ringProgressView.invalidate();
    }
}
