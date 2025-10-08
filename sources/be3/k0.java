package be3;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public final class k0 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f14758d;

    public k0(q0 q0Var) {
        this.f14758d = q0Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        ObjectAnimator objectAnimator = null;
        m2.j("MicroMsg.PalmPrintPreviewUIC", "[setEnterAnimation] on alphaAnim end, start scaleAnim", null);
        q0 q0Var = this.f14758d;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(q0Var.D3(), "scaleX", 1.0f, 2.5f);
        if (objectAnimatorOfFloat != null) {
            objectAnimatorOfFloat.setDuration(500L);
        } else {
            objectAnimatorOfFloat = null;
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(q0Var.D3(), "scaleY", 1.0f, 2.5f);
        if (objectAnimatorOfFloat2 != null) {
            objectAnimatorOfFloat2.setDuration(500L);
            objectAnimator = objectAnimatorOfFloat2;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimator);
        animatorSet.addListener(new j0(q0Var));
        animatorSet.start();
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f14758d.D3().setVisibility(0);
    }
}
