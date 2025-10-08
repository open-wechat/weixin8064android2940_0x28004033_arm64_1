package com.tencent.mm.plugin.finder.profile.widget;

import android.animation.ValueAnimator;

/* loaded from: classes3.dex */
public final class t2 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ u2 f117885d;

    /* renamed from: e */
    public final /* synthetic */ androidx.recyclerview.widget.h3 f117886e;

    public t2(u2 u2Var, androidx.recyclerview.widget.h3 h3Var) {
        this.f117885d = u2Var;
        this.f117886e = h3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        androidx.recyclerview.widget.h3 viewHolder = this.f117886e;
        kotlin.jvm.internal.o.f(viewHolder, "$viewHolder");
        this.f117885d.e(fFloatValue, (w2) viewHolder);
    }
}
