package com.tencent.mm.plugin.finder.uniComments;

import android.animation.Animator;
import android.content.res.Resources;

/* loaded from: classes3.dex */
public final class g4 implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ UniCommentFooter f122476d;

    public g4(UniCommentFooter uniCommentFooter) {
        this.f122476d = uniCommentFooter;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(animation, "animation");
        UniCommentFooter uniCommentFooter = this.f122476d;
        uniCommentFooter.setFooterMode(0);
        if (uniCommentFooter.getAutoHideWithKeyboard()) {
            uniCommentFooter.setVisibility(8);
        }
        uniCommentFooter.getCommentFooterStateListener();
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
