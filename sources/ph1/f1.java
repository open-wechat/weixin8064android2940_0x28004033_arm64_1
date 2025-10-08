package ph1;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;

/* loaded from: classes6.dex */
public final class f1 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f327184d;

    public f1(h1 h1Var) {
        this.f327184d = h1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        h1 h1Var = this.f327184d;
        FrameLayout frameLayout = h1Var.f327197o;
        int paddingLeft = frameLayout.getPaddingLeft();
        int paddingTop = h1Var.f327197o.getPaddingTop();
        int paddingRight = h1Var.f327197o.getPaddingRight();
        Object animatedValue = it.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        frameLayout.setPadding(paddingLeft, paddingTop, paddingRight, ((Integer) animatedValue).intValue());
        h1Var.f327197o.requestLayout();
    }
}
