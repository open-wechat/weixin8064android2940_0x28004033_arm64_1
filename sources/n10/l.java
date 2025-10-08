package n10;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;

/* loaded from: classes3.dex */
public final class l extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ValueAnimator f308134d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f308135e;

    public l(ValueAnimator valueAnimator, di5.a aVar) {
        this.f308134d = valueAnimator;
        this.f308135e = aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationEnd(animation);
        this.f308134d.removeListener(this);
        di5.a aVar = this.f308135e;
        if (aVar != null) {
            aVar.invoke();
        }
    }
}
