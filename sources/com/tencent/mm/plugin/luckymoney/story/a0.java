package com.tencent.mm.plugin.luckymoney.story;

import android.animation.Animator;

/* loaded from: classes10.dex */
public class a0 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EnvelopeAppBarLayout f137129d;

    public a0(EnvelopeAppBarLayout envelopeAppBarLayout) {
        this.f137129d = envelopeAppBarLayout;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        EnvelopeAppBarLayout envelopeAppBarLayout = this.f137129d;
        envelopeAppBarLayout.R.setVisibility(8);
        TouchCoordinatorLayout touchCoordinatorLayout = envelopeAppBarLayout.f137100x;
        if (touchCoordinatorLayout != null) {
            touchCoordinatorLayout.E = false;
        }
        envelopeAppBarLayout.V1 = true;
        envelopeAppBarLayout.q();
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}
