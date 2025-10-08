package com.tencent.mm.plugin.finder.view;

import android.animation.ValueAnimator;
import android.view.View;

/* loaded from: classes2.dex */
public final class u5 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f125119d;

    public u5(View view) {
        this.f125119d = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        this.f125119d.setScaleX(((Float) animatedValue).floatValue() * 1.1111112f);
    }
}
