package com.tencent.mm.plugin.luckymoney.story;

import android.animation.Animator;
import android.animation.ObjectAnimator;

/* loaded from: classes10.dex */
public class v implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ObjectAnimator f137228d;

    public v(EnvelopeAppBarLayout envelopeAppBarLayout, ObjectAnimator objectAnimator) {
        this.f137228d = objectAnimator;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f137228d.isRunning();
    }
}
