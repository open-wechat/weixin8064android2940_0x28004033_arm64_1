package ag2;

import android.animation.ValueAnimator;
import android.widget.RelativeLayout;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class c implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f3136d;

    public c(i iVar) {
        this.f3136d = iVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animator) {
        o.g(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        o.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        i iVar = this.f3136d;
        iVar.f3150j = iIntValue;
        RelativeLayout relativeLayout = iVar.f3148h;
        if (relativeLayout != null) {
            relativeLayout.setBackgroundColor(iVar.f3150j);
        }
    }
}
