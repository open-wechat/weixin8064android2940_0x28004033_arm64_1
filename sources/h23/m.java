package h23;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PointF;
import android.widget.FrameLayout;
import android.widget.TextView;

/* loaded from: classes10.dex */
public final class m implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f258498d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f258499e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s f258500f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f258501g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ PointF f258502h;

    public m(float f16, TextView textView, s sVar, float f17, PointF pointF) {
        this.f258498d = f16;
        this.f258499e = textView;
        this.f258500f = sVar;
        this.f258501g = f17;
        this.f258502h = pointF;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        float f16 = this.f258498d;
        double dAbs = Math.abs(f16);
        TextView textView = this.f258499e;
        s sVar = this.f258500f;
        if (dAbs >= 0.5d) {
            float f17 = sVar.f258519f;
            Object animatedValue = it.getAnimatedValue();
            kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            textView.setTextSize(1, f17 + (((Float) animatedValue).floatValue() * f16));
            if (sVar.f258525l) {
                Context context = sVar.f258514a;
                float f18 = sVar.f258519f;
                Object animatedValue2 = it.getAnimatedValue();
                kotlin.jvm.internal.o.e(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                textView.setLayoutParams(new FrameLayout.LayoutParams(is4.a.a(context, f18 + (f16 * ((Float) animatedValue2).floatValue())), -2));
            }
        }
        float f19 = this.f258501g;
        if (Math.abs(f19) >= 0.01d) {
            float f26 = sVar.f258520g;
            Object animatedValue3 = it.getAnimatedValue();
            kotlin.jvm.internal.o.e(animatedValue3, "null cannot be cast to non-null type kotlin.Float");
            textView.setAlpha(f26 + (f19 * ((Float) animatedValue3).floatValue()));
        }
        PointF pointF = this.f258502h;
        if (Math.abs(pointF.x) >= 0.5d) {
            float width = sVar.f258518e.x - (textView.getWidth() / 2);
            float f27 = pointF.x;
            Object animatedValue4 = it.getAnimatedValue();
            kotlin.jvm.internal.o.e(animatedValue4, "null cannot be cast to non-null type kotlin.Float");
            textView.setX(width + (f27 * ((Float) animatedValue4).floatValue()));
        }
        if (Math.abs(pointF.y) >= 0.5d) {
            float height = sVar.f258518e.y - (textView.getHeight() / 2);
            float f28 = pointF.y;
            Object animatedValue5 = it.getAnimatedValue();
            kotlin.jvm.internal.o.e(animatedValue5, "null cannot be cast to non-null type kotlin.Float");
            textView.setY(height + (f28 * ((Float) animatedValue5).floatValue()));
        }
    }
}
