package ag2;

import android.animation.ValueAnimator;
import android.widget.RelativeLayout;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class e implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f3138d;

    public e(i iVar) {
        this.f3138d = iVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animator) {
        o.g(animator, "animator");
        RelativeLayout relativeLayout = this.f3138d.f3148h;
        if (relativeLayout != null) {
            Object animatedValue = animator.getAnimatedValue();
            o.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            relativeLayout.setBackgroundColor(((Integer) animatedValue).intValue());
        }
    }
}
