package fd2;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import n5.m1;

/* loaded from: classes3.dex */
public final class b implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m1 f227870d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f227871e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f227872f;

    public b(m1 m1Var, int i16, int i17) {
        this.f227870d = m1Var;
        this.f227871e = i16;
        this.f227872f = i17;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        View view;
        kotlin.jvm.internal.o.g(it, "it");
        m1 m1Var = this.f227870d;
        Drawable background = (m1Var == null || (view = m1Var.f308818b) == null) ? null : view.getBackground();
        if (background == null) {
            return;
        }
        int i16 = this.f227871e;
        Object animatedValue = it.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        background.setAlpha((int) (i16 - (((Float) animatedValue).floatValue() * (i16 - this.f227872f))));
    }
}
