package com.tencent.mm.plugin.finder.viewmodel.component;

import android.animation.ValueAnimator;

/* loaded from: classes2.dex */
public final class x70 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f80 f128265d;

    public x70(f80 f80Var) {
        this.f128265d = f80Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        kotlin.jvm.internal.o.g(valueAnimator, "valueAnimator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        bd bdVar = this.f128265d.f126324h;
        if (bdVar != null) {
            bdVar.c(fFloatValue);
        }
    }
}
