package com.tencent.mm.plugin.finder.view;

import android.animation.ValueAnimator;
import android.view.View;

/* loaded from: classes2.dex */
public final class v5 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f125162d;

    public v5(View view) {
        this.f125162d = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        this.f125162d.setScaleX((1.8f - ((Float) animatedValue).floatValue()) * 1.1111112f);
    }
}
