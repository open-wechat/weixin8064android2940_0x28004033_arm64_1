package com.tencent.mm.plugin.finder.view;

import android.animation.Animator;
import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class m5 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderCommentFooter f124607d;

    public m5(FinderCommentFooter finderCommentFooter) {
        this.f124607d = finderCommentFooter;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        FinderCommentFooter finderCommentFooter = this.f124607d;
        ViewGroup.LayoutParams layoutParams = finderCommentFooter.getReplyBtn().getLayoutParams();
        layoutParams.width = finderCommentFooter.getReplyBtnWidth();
        finderCommentFooter.getReplyBtn().setLayoutParams(layoutParams);
        finderCommentFooter.getReplyBtn().setAlpha(1.0f);
        FinderCommentFooter.a(finderCommentFooter);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        FinderCommentFooter finderCommentFooter = this.f124607d;
        ViewGroup.LayoutParams layoutParams = finderCommentFooter.getReplyBtn().getLayoutParams();
        layoutParams.width = finderCommentFooter.getReplyBtnWidth();
        finderCommentFooter.getReplyBtn().setLayoutParams(layoutParams);
        finderCommentFooter.getReplyBtn().setAlpha(1.0f);
        FinderCommentFooter.a(finderCommentFooter);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f124607d.getReplyBtn().setVisibility(0);
    }
}
