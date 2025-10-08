package com.tencent.mm.plugin.finder.uniComments;

import android.animation.Animator;

/* loaded from: classes3.dex */
public final class g1 implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ TextStatusCommentFooter f122473d;

    public g1(TextStatusCommentFooter textStatusCommentFooter) {
        this.f122473d = textStatusCommentFooter;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f122473d.setFooterMode(0);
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
