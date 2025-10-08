package com.tencent.mm.plugin.finder.view;

import android.animation.Animator;

/* loaded from: classes2.dex */
public final class of implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ FinderPostFooter f124745d;

    public of(FinderPostFooter finderPostFooter) {
        this.f124745d = finderPostFooter;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        FinderPostFooter finderPostFooter = this.f124745d;
        finderPostFooter.getSmileyPanel().setAlpha(1.0f);
        finderPostFooter.getSmileyPanel().setVisibility(4);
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
