package com.tencent.mm.plugin.finder.live.plugin;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes2.dex */
public final class ql0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f108001d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Rect f108002e;

    public ql0(View view, Rect rect) {
        this.f108001d = view;
        this.f108002e = rect;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        float f16 = (fFloatValue - 0.3f) / 0.7f;
        View view = this.f108001d;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        Rect rect = this.f108002e;
        if (marginLayoutParams != null) {
            marginLayoutParams.bottomMargin = (int) (-((1 - f16) * rect.top));
        }
        view.setTranslationX((1 - f16) * rect.left);
        view.setScaleX(fFloatValue);
        view.setScaleY(fFloatValue);
        view.requestLayout();
    }
}
