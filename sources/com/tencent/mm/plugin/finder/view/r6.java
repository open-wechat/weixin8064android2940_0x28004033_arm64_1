package com.tencent.mm.plugin.finder.view;

import android.animation.Animator;

/* loaded from: classes3.dex */
public final class r6 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderCommentFooter f124907d;

    public r6(FinderCommentFooter finderCommentFooter) {
        this.f124907d = finderCommentFooter;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        FinderCommentFooter finderCommentFooter = this.f124907d;
        finderCommentFooter.getSmileyPanel().setAlpha(1.0f);
        finderCommentFooter.getSmileyPanel().setVisibility(4);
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
