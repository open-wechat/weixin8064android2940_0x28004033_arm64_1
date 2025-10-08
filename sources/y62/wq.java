package y62;

import android.animation.ValueAnimator;
import android.view.ViewGroup;

/* loaded from: classes2.dex */
public final class wq implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f432095d;

    public wq(ViewGroup viewGroup) {
        this.f432095d = viewGroup;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ViewGroup viewGroup = this.f432095d;
        if (viewGroup != null) {
            viewGroup.setScaleX(fFloatValue);
        }
        if (viewGroup == null) {
            return;
        }
        viewGroup.setScaleY(fFloatValue);
    }
}
