package com.tencent.mm.plugin.finder.live.plugin;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes2.dex */
public final class sl0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f108296d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Rect f108297e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f108298f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f108299g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f108300h;

    public sl0(View view, Rect rect, View view2, float f16, View view3) {
        this.f108296d = view;
        this.f108297e = rect;
        this.f108298f = view2;
        this.f108299g = f16;
        this.f108300h = view3;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        Rect rect;
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        float f16 = fFloatValue / 0.3f;
        View view = this.f108296d;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        Rect rect2 = this.f108297e;
        if (marginLayoutParams != null) {
            float f17 = 1 - f16;
            marginLayoutParams.bottomMargin = -((int) (rect2.top + (this.f108299g * f17) + (((f17 * this.f108300h.getHeight()) * 0.3d) / 2)));
            rect = rect2;
        } else {
            rect = rect2;
        }
        view.setTranslationX((float) (rect.left + ((((1 - f16) * this.f108298f.getWidth()) * 0.3d) / 2)));
        view.setScaleX(fFloatValue);
        view.setScaleY(fFloatValue);
        view.requestLayout();
    }
}
