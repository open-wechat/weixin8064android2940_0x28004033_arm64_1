package pn2;

import android.animation.ValueAnimator;
import android.graphics.PathMeasure;
import android.view.View;

/* loaded from: classes2.dex */
public final class f implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PathMeasure f329010d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float[] f329011e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f329012f;

    public f(PathMeasure pathMeasure, float[] fArr, View view) {
        this.f329010d = pathMeasure;
        this.f329011e = fArr;
        this.f329012f = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animator) {
        kotlin.jvm.internal.o.g(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        PathMeasure pathMeasure = this.f329010d;
        float[] fArr = this.f329011e;
        pathMeasure.getPosTan(fFloatValue, fArr, null);
        float f16 = fArr[0];
        View view = this.f329012f;
        view.setTranslationX(f16);
        view.setTranslationY(fArr[1]);
    }
}
