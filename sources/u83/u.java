package u83;

import android.animation.ValueAnimator;
import android.graphics.RectF;

/* loaded from: classes9.dex */
public final class u implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f371539d;

    public u(a0 a0Var) {
        this.f371539d = a0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        a0 a0Var = this.f371539d;
        if (a0Var.f371473r <= a0Var.f371475t / 2 || !a0Var.f371478w) {
            Object animatedValue = animation.getAnimatedValue("canvasTranslationX");
            kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            a0Var.f371471p = ((Integer) animatedValue).intValue();
        }
        RectF rectF = a0Var.f371470o;
        if (rectF == null) {
            kotlin.jvm.internal.o.o("mMaskRect");
            throw null;
        }
        kotlin.jvm.internal.o.e(animation.getAnimatedValue("translationX"), "null cannot be cast to non-null type kotlin.Int");
        rectF.left = ((Integer) r5).intValue();
        RectF rectF2 = a0Var.f371470o;
        if (rectF2 == null) {
            kotlin.jvm.internal.o.o("mMaskRect");
            throw null;
        }
        kotlin.jvm.internal.o.e(animation.getAnimatedValue("translationY"), "null cannot be cast to non-null type kotlin.Int");
        rectF2.top = ((Integer) r5).intValue();
        RectF rectF3 = a0Var.f371470o;
        if (rectF3 == null) {
            kotlin.jvm.internal.o.o("mMaskRect");
            throw null;
        }
        if (rectF3 == null) {
            kotlin.jvm.internal.o.o("mMaskRect");
            throw null;
        }
        float f16 = rectF3.left;
        float f17 = a0Var.f371475t;
        Object animatedValue2 = animation.getAnimatedValue("scaleX");
        kotlin.jvm.internal.o.e(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        rectF3.right = f16 + (f17 * ((Float) animatedValue2).floatValue());
        RectF rectF4 = a0Var.f371470o;
        if (rectF4 == null) {
            kotlin.jvm.internal.o.o("mMaskRect");
            throw null;
        }
        if (rectF4 == null) {
            kotlin.jvm.internal.o.o("mMaskRect");
            throw null;
        }
        float f18 = rectF4.top;
        float f19 = a0Var.f371476u;
        Object animatedValue3 = animation.getAnimatedValue("scaleY");
        kotlin.jvm.internal.o.e(animatedValue3, "null cannot be cast to non-null type kotlin.Float");
        rectF4.bottom = f18 + (f19 * ((Float) animatedValue3).floatValue());
        Object animatedValue4 = animation.getAnimatedValue("curPageAlpha");
        kotlin.jvm.internal.o.e(animatedValue4, "null cannot be cast to non-null type kotlin.Float");
        a0Var.setAlpha(((Float) animatedValue4).floatValue());
        a0Var.postInvalidate();
    }
}
