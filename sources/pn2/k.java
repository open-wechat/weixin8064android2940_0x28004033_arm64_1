package pn2;

import android.animation.Animator;

/* loaded from: classes2.dex */
public final class k implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f329032d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f329033e;

    public k(di5.a aVar, di5.a aVar2) {
        this.f329032d = aVar;
        this.f329033e = aVar2;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.f329033e.invoke();
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f329032d.invoke();
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}
