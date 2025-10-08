package com.tencent.mm.plugin.finder.view;

import android.animation.Animator;

/* loaded from: classes7.dex */
public final class ng implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ FinderProgressBar f124679d;

    public ng(FinderProgressBar finderProgressBar) {
        this.f124679d = finderProgressBar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        FinderProgressBar finderProgressBar = this.f124679d;
        finderProgressBar.setAlpha(0.0f);
        finderProgressBar.f123620d = false;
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
