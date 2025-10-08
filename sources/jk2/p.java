package jk2;

import android.animation.Animator;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class p implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f280603d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f280604e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TextView f280605f;

    public p(di5.a aVar, di5.a aVar2, TextView textView) {
        this.f280603d = aVar;
        this.f280604e = aVar2;
        this.f280605f = textView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.f280604e.invoke();
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f280603d.invoke();
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        TextView textView = this.f280605f;
        if (textView != null) {
            textView.setVisibility(0);
        }
        if (textView == null || (viewPropertyAnimatorAnimate = textView.animate()) == null || (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(1.0f)) == null) {
            return;
        }
        viewPropertyAnimatorAlpha.start();
    }
}
