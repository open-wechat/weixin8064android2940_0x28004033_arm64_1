package com.tencent.mm.plugin.finder.uniComments;

import android.animation.Animator;

/* loaded from: classes3.dex */
public final class e4 implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ UniCommentFooter f122460d;

    public e4(UniCommentFooter uniCommentFooter) {
        this.f122460d = uniCommentFooter;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        UniCommentFooter uniCommentFooter = this.f122460d;
        uniCommentFooter.getSmileyPanel().setAlpha(1.0f);
        uniCommentFooter.getSmileyPanel().setVisibility(4);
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
