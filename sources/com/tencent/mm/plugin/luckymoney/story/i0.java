package com.tencent.mm.plugin.luckymoney.story;

import android.animation.Animator;

/* loaded from: classes12.dex */
public class i0 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EnvelopeStoryBehavior f137194d;

    public i0(EnvelopeStoryBehavior envelopeStoryBehavior) {
        this.f137194d = envelopeStoryBehavior;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        EnvelopeStoryBehavior envelopeStoryBehavior = this.f137194d;
        envelopeStoryBehavior.z(-(envelopeStoryBehavior.f137109x.getTotalScrollRange() - envelopeStoryBehavior.E));
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}
