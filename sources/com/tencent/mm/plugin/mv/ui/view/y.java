package com.tencent.mm.plugin.mv.ui.view;

import android.animation.ValueAnimator;

/* loaded from: classes13.dex */
public final class y implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ long f143169d;

    /* renamed from: e */
    public final /* synthetic */ a0 f143170e;

    public y(long j16, a0 a0Var) {
        this.f143169d = j16;
        this.f143170e = a0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        if (animation.getCurrentPlayTime() > this.f143169d - 3000) {
            animation.cancel();
            animation.removeAllUpdateListeners();
            return;
        }
        Object animatedValue = animation.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = a0.f142944v * ((Float) animatedValue).floatValue();
        a0 a0Var = this.f143170e;
        a0Var.f142954n = fFloatValue;
        a0Var.f142952i = 2 - (((int) (animation.getCurrentPlayTime() / 400.0f)) % 3);
        a0Var.f142948e.invalidate();
    }
}
