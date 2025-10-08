package com.tencent.mm.plugin.luckymoney.story;

import android.animation.Animator;

/* loaded from: classes10.dex */
public class y implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EnvelopeAppBarLayout f137242d;

    public y(EnvelopeAppBarLayout envelopeAppBarLayout) {
        this.f137242d = envelopeAppBarLayout;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        int i16 = EnvelopeAppBarLayout.Y1;
        this.f137242d.getClass();
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        int i16 = EnvelopeAppBarLayout.Y1;
        EnvelopeAppBarLayout envelopeAppBarLayout = this.f137242d;
        envelopeAppBarLayout.getClass();
        envelopeAppBarLayout.f137103y.setVisibility(0);
        envelopeAppBarLayout.f137103y.setAlpha(0.0f);
    }
}
