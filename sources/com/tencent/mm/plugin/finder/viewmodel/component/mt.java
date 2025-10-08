package com.tencent.mm.plugin.finder.viewmodel.component;

import android.animation.ValueAnimator;

/* loaded from: classes2.dex */
public final class mt implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ bu f127125d;

    public mt(bu buVar) {
        this.f127125d = buVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        kotlin.jvm.internal.o.g(valueAnimator, "valueAnimator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        es esVar = this.f127125d.f125895i;
        if (esVar != null) {
            esVar.c(1 - fFloatValue);
        }
    }
}
