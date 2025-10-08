package com.tencent.mm.plugin.finder.uniComments;

import android.animation.Animator;

/* loaded from: classes3.dex */
public final class f1 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusCommentFooter f122466d;

    public f1(TextStatusCommentFooter textStatusCommentFooter) {
        this.f122466d = textStatusCommentFooter;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        TextStatusCommentFooter textStatusCommentFooter = this.f122466d;
        textStatusCommentFooter.setFooterMode(2);
        textStatusCommentFooter.setSmileyIcon(false);
        textStatusCommentFooter.getSmileyBtn().setTag(Boolean.FALSE);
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
