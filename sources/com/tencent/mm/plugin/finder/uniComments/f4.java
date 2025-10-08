package com.tencent.mm.plugin.finder.uniComments;

import android.animation.Animator;
import android.content.res.Resources;

/* loaded from: classes3.dex */
public final class f4 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ UniCommentFooter f122468d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f122469e;

    public f4(UniCommentFooter uniCommentFooter, boolean z16, int i16) {
        this.f122468d = uniCommentFooter;
        this.f122469e = z16;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(animation, "animation");
        UniCommentFooter uniCommentFooter = this.f122468d;
        uniCommentFooter.setFooterMode(2);
        uniCommentFooter.setSmileyIcon(false);
        uniCommentFooter.getSmileyBtn().setTag(Boolean.FALSE);
        if (this.f122469e) {
            uniCommentFooter.getCommentFooterStateListener();
        } else {
            uniCommentFooter.getCommentFooterStateListener();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        UniCommentFooter uniCommentFooter = this.f122468d;
        if (uniCommentFooter.getAutoHideWithKeyboard()) {
            uniCommentFooter.setVisibility(0);
        }
    }
}
