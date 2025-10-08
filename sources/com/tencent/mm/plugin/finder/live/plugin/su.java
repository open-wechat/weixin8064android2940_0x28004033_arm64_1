package com.tencent.mm.plugin.finder.live.plugin;

import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.view.ViewGroup;
import android.widget.ImageView;

/* loaded from: classes3.dex */
public final class su implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f108315d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ av f108316e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ PointF f108317f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ PointF f108318g;

    public su(ImageView imageView, av avVar, PointF pointF, PointF pointF2) {
        this.f108315d = imageView;
        this.f108316e = avVar;
        this.f108317f = pointF;
        this.f108318g = pointF2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        if (it.getAnimatedValue() instanceof Float) {
            Object animatedValue = it.getAnimatedValue();
            kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            float fFloatValue = ((Float) animatedValue).floatValue();
            ImageView imageView = this.f108315d;
            if (fFloatValue <= 0.3f) {
                float f16 = 3.3333333f * fFloatValue;
                imageView.setAlpha(f16);
                imageView.setScaleX(f16);
                imageView.setScaleY(f16);
            } else {
                if (fFloatValue > 0.7f) {
                    imageView.setAlpha((1.0f - fFloatValue) * 3.3333333f);
                    float f17 = 1.0f - ((0.3f - (1 - fFloatValue)) * 0.6666666f);
                    imageView.setScaleX(f17 > 1.0f ? 1.0f : f17);
                    imageView.setScaleY(f17 <= 1.0f ? f17 : 1.0f);
                } else {
                    imageView.setAlpha(1.0f);
                    imageView.setScaleX(1.0f);
                    imageView.setScaleY(1.0f);
                }
            }
            this.f108316e.getClass();
            PointF pointF = new PointF();
            PointF pointF2 = this.f108317f;
            pointF.x = pointF2.x;
            float f18 = pointF2.y;
            pointF.y = f18 - ((f18 - this.f108318g.y) * fFloatValue);
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).setMarginStart((int) pointF.x);
            ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = (int) pointF.y;
            imageView.requestLayout();
        }
    }
}
