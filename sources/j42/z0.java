package j42;

import android.animation.ValueAnimator;
import com.tencent.mm.view.RingProgressView;

/* loaded from: classes2.dex */
public final class z0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RingProgressView f276645d;

    public z0(RingProgressView ringProgressView) {
        this.f276645d = ringProgressView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        RingProgressView ringProgressView = this.f276645d;
        ringProgressView.setProgress(iIntValue);
        ringProgressView.invalidate();
    }
}
