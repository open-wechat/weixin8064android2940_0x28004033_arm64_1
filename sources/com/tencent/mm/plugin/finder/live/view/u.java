package com.tencent.mm.plugin.finder.live.view;

import android.animation.ValueAnimator;

/* loaded from: classes3.dex */
public final class u implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f110303d;

    public u(k0 k0Var) {
        this.f110303d = k0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animator) {
        kotlin.jvm.internal.o.g(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        k0.access$dispatchValueAnimator(this.f110303d, ((Float) animatedValue).floatValue());
    }
}
