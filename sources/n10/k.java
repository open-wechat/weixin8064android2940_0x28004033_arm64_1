package n10;

import android.animation.ValueAnimator;
import android.widget.LinearLayout;

/* loaded from: classes3.dex */
public final class k implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ LinearLayout.LayoutParams f308132d;

    /* renamed from: e */
    public final /* synthetic */ i0 f308133e;

    public k(LinearLayout.LayoutParams layoutParams, i0 i0Var) {
        this.f308132d = layoutParams;
        this.f308133e = i0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        i0 i0Var = this.f308133e;
        boolean zK3 = i0Var.K3();
        oh5.g gVar = i0Var.f308123n;
        int iIntValue2 = zK3 ? ((Number) ((oh5.n) gVar).getValue()).intValue() + iIntValue : (iIntValue * 2) - ((Number) ((oh5.n) gVar).getValue()).intValue();
        LinearLayout.LayoutParams layoutParams = this.f308132d;
        layoutParams.leftMargin = iIntValue2;
        layoutParams.rightMargin = iIntValue;
        i0Var.L3().d().setLayoutParams(layoutParams);
    }
}
