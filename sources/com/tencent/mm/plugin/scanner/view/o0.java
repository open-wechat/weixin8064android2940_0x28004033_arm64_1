package com.tencent.mm.plugin.scanner.view;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.widget.RelativeLayout;
import android.widget.TextView;

/* loaded from: classes3.dex */
public final class o0 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t0 f150599d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RelativeLayout f150600e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AnimatorSet f150601f;

    public o0(t0 t0Var, RelativeLayout relativeLayout, AnimatorSet animatorSet) {
        this.f150599d = t0Var;
        this.f150600e = relativeLayout;
        this.f150601f = animatorSet;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        t0 t0Var = this.f150599d;
        boolean z16 = t0Var.f150628x0;
        AnimatorSet animatorSet = this.f150601f;
        if (z16) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f150600e, "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat.setDuration(500L);
            objectAnimatorOfFloat.addListener(new n0(animatorSet));
            objectAnimatorOfFloat.start();
            return;
        }
        animatorSet.cancel();
        TextView textView = t0Var.f150623t;
        if (textView != null) {
            textView.setVisibility(0);
        }
        TextView textView2 = t0Var.S;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        RelativeLayout relativeLayout = t0Var.R;
        if (relativeLayout == null) {
            return;
        }
        relativeLayout.setRotationX(-10.0f);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }
}
