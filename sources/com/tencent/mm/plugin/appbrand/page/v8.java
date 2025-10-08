package com.tencent.mm.plugin.appbrand.page;

import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;

/* loaded from: classes6.dex */
public final class v8 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ GradientDrawable f82067d;

    /* renamed from: e */
    public final /* synthetic */ a9 f82068e;

    public v8(GradientDrawable gradientDrawable, a9 a9Var) {
        this.f82067d = gradientDrawable;
        this.f82068e = a9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        float[] fArr = {fFloatValue, fFloatValue, fFloatValue, fFloatValue, 0.0f, 0.0f, 0.0f, 0.0f};
        GradientDrawable gradientDrawable = this.f82067d;
        gradientDrawable.setCornerRadii(fArr);
        this.f82068e.f81352e.f302033e.setBackground(gradientDrawable);
    }
}
