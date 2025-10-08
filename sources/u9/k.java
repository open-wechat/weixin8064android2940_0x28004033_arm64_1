package u9;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;

/* loaded from: classes12.dex */
public abstract class k extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public boolean f371563d;

    /* renamed from: e */
    public float f371564e;

    /* renamed from: f */
    public float f371565f;

    /* renamed from: g */
    public final /* synthetic */ l f371566g;

    public k(l lVar, c cVar) {
        this.f371566g = lVar;
    }

    public abstract float a();

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f371566g.getClass();
        throw null;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z16 = this.f371563d;
        l lVar = this.f371566g;
        if (!z16) {
            lVar.getClass();
            throw null;
        }
        lVar.getClass();
        valueAnimator.getAnimatedFraction();
        throw null;
    }
}
