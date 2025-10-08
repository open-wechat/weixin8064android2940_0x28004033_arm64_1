package com.tencent.mm.plugin.finder.profile.widget;

import android.animation.ValueAnimator;

/* loaded from: classes3.dex */
public final class s2 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ u2 f117874d;

    /* renamed from: e */
    public final /* synthetic */ w2 f117875e;

    public s2(u2 u2Var, w2 w2Var) {
        this.f117874d = u2Var;
        this.f117875e = w2Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        this.f117874d.e(((Float) animatedValue).floatValue(), this.f117875e);
    }
}
