package y62;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class v8 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b9 f431972d;

    public v8(b9 b9Var) {
        this.f431972d = b9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        b9 b9Var = this.f431972d;
        View viewF3 = b9Var.F3(R.id.tct);
        if (viewF3 != null) {
            View viewF32 = b9Var.F3(R.id.tct);
            ViewGroup.LayoutParams layoutParams = viewF32 != null ? viewF32.getLayoutParams() : null;
            if (layoutParams != null) {
                layoutParams.width = iIntValue;
            }
            viewF3.setLayoutParams(layoutParams);
        }
        View viewP3 = b9Var.P3();
        if (viewP3 != null) {
            viewP3.requestLayout();
        }
    }
}
