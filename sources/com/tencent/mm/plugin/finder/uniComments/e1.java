package com.tencent.mm.plugin.finder.uniComments;

import android.animation.Animator;

/* loaded from: classes3.dex */
public final class e1 implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ TextStatusCommentFooter f122452d;

    public e1(TextStatusCommentFooter textStatusCommentFooter) {
        this.f122452d = textStatusCommentFooter;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        TextStatusCommentFooter textStatusCommentFooter = this.f122452d;
        textStatusCommentFooter.getSmileyPanel().setAlpha(1.0f);
        textStatusCommentFooter.getSmileyPanel().setVisibility(4);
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
