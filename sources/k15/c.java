package k15;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;

/* loaded from: classes3.dex */
public final class c extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f285624d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ValueAnimator f285625e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ValueAnimator.AnimatorUpdateListener f285626f;

    public c(di5.a aVar, ValueAnimator valueAnimator, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f285624d = aVar;
        this.f285625e = valueAnimator;
        this.f285626f = animatorUpdateListener;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationEnd(animation);
        di5.a aVar = this.f285624d;
        if (aVar != null) {
        }
        ValueAnimator valueAnimator = this.f285625e;
        valueAnimator.removeListener(this);
        valueAnimator.removeUpdateListener(this.f285626f);
    }
}
