package he2;

import android.animation.ValueAnimator;
import com.tencent.mm.view.MMPAGView;

/* loaded from: classes2.dex */
public final class q implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMPAGView f260880d;

    public q(MMPAGView mMPAGView) {
        this.f260880d = mMPAGView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator anim) {
        kotlin.jvm.internal.o.g(anim, "anim");
        Object animatedValue = anim.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        this.f260880d.setTranslationX(((Float) animatedValue).floatValue());
    }
}
