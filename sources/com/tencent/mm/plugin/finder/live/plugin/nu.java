package com.tencent.mm.plugin.finder.live.plugin;

import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.view.ViewGroup;
import android.widget.ImageView;

/* loaded from: classes3.dex */
public final class nu implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f107644d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ av f107645e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ PointF f107646f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ PointF f107647g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ PointF f107648h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ PointF f107649i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ PointF f107650m;

    public nu(ImageView imageView, av avVar, PointF pointF, PointF pointF2, PointF pointF3, PointF pointF4, PointF pointF5) {
        this.f107644d = imageView;
        this.f107645e = avVar;
        this.f107646f = pointF;
        this.f107647g = pointF2;
        this.f107648h = pointF3;
        this.f107649i = pointF4;
        this.f107650m = pointF5;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        PointF pointF;
        kotlin.jvm.internal.o.g(it, "it");
        if (it.getAnimatedValue() instanceof Float) {
            Object animatedValue = it.getAnimatedValue();
            kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            float fFloatValue = ((Float) animatedValue).floatValue();
            ImageView imageView = this.f107644d;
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
            if (fFloatValue < 0.3f) {
                this.f107645e.getClass();
                pointF = new PointF();
                PointF pointF2 = this.f107646f;
                pointF.x = pointF2.x;
                float f18 = pointF2.y;
                pointF.y = f18 - ((f18 - this.f107647g.y) * fFloatValue);
            } else {
                float f19 = (fFloatValue - 0.3f) / 0.7f;
                PointF p06 = this.f107648h;
                kotlin.jvm.internal.o.g(p06, "p0");
                PointF p16 = this.f107649i;
                kotlin.jvm.internal.o.g(p16, "p1");
                PointF p26 = this.f107650m;
                kotlin.jvm.internal.o.g(p26, "p2");
                PointF pointF3 = new PointF();
                float f26 = 1 - f19;
                float f27 = f26 * f26;
                float f28 = 2 * f19 * f26;
                float f29 = f19 * f19;
                pointF3.x = (p06.x * f27) + (p16.x * f28) + (p26.x * f29);
                pointF3.y = (f27 * p06.y) + (f28 * p16.y) + (f29 * p26.y);
                pointF = pointF3;
            }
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
