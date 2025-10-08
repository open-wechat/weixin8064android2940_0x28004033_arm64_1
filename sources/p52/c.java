package p52;

import android.animation.ValueAnimator;
import com.tencent.mm.view.RingProgressView;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class c implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RingProgressView f324421d;

    public c(RingProgressView ringProgressView) {
        this.f324421d = ringProgressView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        o.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        RingProgressView ringProgressView = this.f324421d;
        ringProgressView.setProgress(iIntValue);
        ringProgressView.invalidate();
    }
}
