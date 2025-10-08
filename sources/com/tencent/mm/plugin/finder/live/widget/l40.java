package com.tencent.mm.plugin.finder.live.widget;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;

/* loaded from: classes3.dex */
public final class l40 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ n40 f112406d;

    public l40(n40 n40Var) {
        this.f112406d = n40Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        View view = this.f112406d.f112585c;
        Drawable background = view != null ? view.getBackground() : null;
        if (background == null) {
            return;
        }
        Object animatedValue = it.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        background.setAlpha((int) (((Float) animatedValue).floatValue() * 255));
    }
}
