package n10;

import android.animation.ValueAnimator;
import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class m implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ ViewGroup.LayoutParams f308136d;

    /* renamed from: e */
    public final /* synthetic */ i0 f308137e;

    public m(ViewGroup.LayoutParams layoutParams, i0 i0Var) {
        this.f308136d = layoutParams;
        this.f308137e = i0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        ViewGroup.LayoutParams layoutParams = this.f308136d;
        layoutParams.width = iIntValue;
        i0 i0Var = this.f308137e;
        i0Var.L3().i().setLayoutParams(layoutParams);
        i0Var.L3().i().setAlpha(iIntValue / ((Number) ((oh5.n) i0Var.f308126q).getValue()).intValue());
        i0Var.L3().i().setVisibility(iIntValue == 0 ? 8 : 0);
    }
}
