package com.tencent.mm.plugin.finder.viewmodel.component;

import android.animation.ValueAnimator;

/* loaded from: classes2.dex */
public final class vs implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ bu f128131d;

    public vs(bu buVar) {
        this.f128131d = buVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        kotlin.jvm.internal.o.g(valueAnimator, "valueAnimator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        es esVar = this.f128131d.f125895i;
        if (esVar != null) {
            esVar.c(fFloatValue);
        }
    }
}
