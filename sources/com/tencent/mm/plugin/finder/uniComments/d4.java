package com.tencent.mm.plugin.finder.uniComments;

import android.animation.Animator;
import android.content.res.Resources;

/* loaded from: classes3.dex */
public final class d4 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ UniCommentFooter f122448d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f122449e;

    public d4(UniCommentFooter uniCommentFooter, boolean z16) {
        this.f122448d = uniCommentFooter;
        this.f122449e = z16;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(animation, "animation");
        UniCommentFooter uniCommentFooter = this.f122448d;
        uniCommentFooter.getSmileyPanel().setVisibility(4);
        uniCommentFooter.setSmileyIcon(false);
        if (this.f122449e) {
            uniCommentFooter.setFooterMode(0);
        }
        if (uniCommentFooter.getAutoHideWithKeyboard()) {
            uniCommentFooter.setVisibility(8);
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
