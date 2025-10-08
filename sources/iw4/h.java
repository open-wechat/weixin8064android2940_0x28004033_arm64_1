package iw4;

import android.animation.ValueAnimator;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class h implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ l f274843d;

    public h(l lVar) {
        this.f274843d = lVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator animation) {
        o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        o.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        l lVar = this.f274843d;
        lVar.f274856i = (Integer) animatedValue;
        lVar.f274849b.requestLayout();
    }
}
