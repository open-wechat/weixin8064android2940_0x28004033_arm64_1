package com.tencent.mm.plugin.finder.view;

import android.animation.Animator;
import android.content.res.Resources;

/* loaded from: classes3.dex */
public final class q6 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderCommentFooter f124824d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f124825e;

    public q6(FinderCommentFooter finderCommentFooter, boolean z16) {
        this.f124824d = finderCommentFooter;
        this.f124825e = z16;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(animation, "animation");
        FinderCommentFooter finderCommentFooter = this.f124824d;
        finderCommentFooter.getSmileyPanel().setVisibility(4);
        finderCommentFooter.setSmileyIcon(false);
        if (this.f124825e) {
            finderCommentFooter.setFooterMode(0);
            finderCommentFooter.q(finderCommentFooter.isShowKeyboard);
        }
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
