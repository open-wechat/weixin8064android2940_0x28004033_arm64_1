package k15;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;

/* loaded from: classes3.dex */
public final class h extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f285651d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ValueAnimator f285652e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ValueAnimator.AnimatorUpdateListener f285653f;

    public h(di5.a aVar, ValueAnimator valueAnimator, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f285651d = aVar;
        this.f285652e = valueAnimator;
        this.f285653f = animatorUpdateListener;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationEnd(animation);
        di5.a aVar = this.f285651d;
        if (aVar != null) {
        }
        ValueAnimator valueAnimator = this.f285652e;
        valueAnimator.removeListener(this);
        valueAnimator.removeUpdateListener(this.f285653f);
    }
}
