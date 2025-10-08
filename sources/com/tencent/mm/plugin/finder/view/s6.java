package com.tencent.mm.plugin.finder.view;

import android.animation.Animator;

/* loaded from: classes3.dex */
public final class s6 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderCommentFooter f124991d;

    public s6(FinderCommentFooter finderCommentFooter) {
        this.f124991d = finderCommentFooter;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        FinderCommentFooter finderCommentFooter = this.f124991d;
        finderCommentFooter.setFooterMode(2);
        finderCommentFooter.setSmileyIcon(false);
        finderCommentFooter.getSmileyBtn().setTag(Boolean.FALSE);
        finderCommentFooter.getSmileyPanel().setVisibility(4);
        finderCommentFooter.getQuickPickEmoji().setVisibility(0);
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
