package y62;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class ae implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f430223d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ge f430224e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f430225f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Continuation f430226g;

    public ae(kotlin.jvm.internal.h0 h0Var, ge geVar, kotlin.jvm.internal.c0 c0Var, Continuation continuation) {
        this.f430223d = h0Var;
        this.f430224e = geVar;
        this.f430225f = c0Var;
        this.f430226g = continuation;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        kotlin.jvm.internal.h0 h0Var = this.f430223d;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(h0Var.f292782d, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(250L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat);
        animatorSet.addListener(new be(this.f430224e, h0Var, this.f430225f, this.f430226g));
        animatorSet.start();
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}
