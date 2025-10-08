package fd2;

import android.animation.ValueAnimator;
import android.view.View;
import n5.m1;

/* loaded from: classes3.dex */
public final class z implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m1 f227921d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f227922e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f227923f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f227924g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f227925h;

    public z(m1 m1Var, float f16, float f17, float f18, float f19) {
        this.f227921d = m1Var;
        this.f227922e = f16;
        this.f227923f = f17;
        this.f227924g = f18;
        this.f227925h = f19;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        View view;
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        m1 m1Var = this.f227921d;
        if (m1Var == null || (view = m1Var.f308818b) == null) {
            return;
        }
        float f16 = this.f227922e;
        view.setTranslationX(f16 - ((f16 - this.f227923f) * fFloatValue));
        float f17 = this.f227924g;
        view.setTranslationY(f17 - (fFloatValue * (f17 - this.f227925h)));
    }
}
