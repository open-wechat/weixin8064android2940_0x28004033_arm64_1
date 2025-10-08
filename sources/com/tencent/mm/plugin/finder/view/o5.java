package com.tencent.mm.plugin.finder.view;

import android.animation.Animator;

/* loaded from: classes3.dex */
public final class o5 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderCommentFooter f124720d;

    public o5(FinderCommentFooter finderCommentFooter) {
        this.f124720d = finderCommentFooter;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        FinderCommentFooter finderCommentFooter = this.f124720d;
        finderCommentFooter.getReplyBtn().setVisibility(8);
        FinderCommentFooter.a(finderCommentFooter);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        FinderCommentFooter finderCommentFooter = this.f124720d;
        finderCommentFooter.getReplyBtn().setVisibility(8);
        FinderCommentFooter.a(finderCommentFooter);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f124720d.getReplyBtn().setVisibility(0);
    }
}
