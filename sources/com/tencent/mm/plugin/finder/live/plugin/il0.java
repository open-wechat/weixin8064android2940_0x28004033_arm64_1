package com.tencent.mm.plugin.finder.live.plugin;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes2.dex */
public final class il0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f107016d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Rect f107017e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f107018f;

    public il0(View view, Rect rect, View view2) {
        this.f107016d = view;
        this.f107017e = rect;
        this.f107018f = view2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        float f16 = (0.3f - fFloatValue) / 0.3f;
        View view = this.f107016d;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        View view2 = this.f107018f;
        Rect rect = this.f107017e;
        if (marginLayoutParams != null) {
            marginLayoutParams.bottomMargin = (int) (-(rect.top + (((view2.getHeight() * f16) * 0.3d) / 2)));
        }
        view.setTranslationX((float) (rect.left + (((f16 * view2.getWidth()) * 0.3d) / 2)));
        view.setScaleX(fFloatValue);
        view.setScaleY(fFloatValue);
        view.requestLayout();
    }
}
