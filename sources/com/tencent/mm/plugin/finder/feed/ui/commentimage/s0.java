package com.tencent.mm.plugin.finder.feed.ui.commentimage;

import android.animation.Animator;
import com.tencent.mm.autogen.events.FinderCommentImageResetAlphaEvent;
import com.tencent.mm.plugin.finder.convert.comment.FinderCommentImageGalleryView;

/* loaded from: classes2.dex */
public final class s0 implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ boolean f104136d;

    /* renamed from: e */
    public final /* synthetic */ FinderCommentImageFlowUI f104137e;

    /* renamed from: f */
    public final /* synthetic */ FinderCommentImageGalleryView f104138f;

    public s0(boolean z16, FinderCommentImageFlowUI finderCommentImageFlowUI, FinderCommentImageFlowUI finderCommentImageFlowUI2, FinderCommentImageGalleryView finderCommentImageGalleryView) {
        this.f104136d = z16;
        this.f104137e = finderCommentImageFlowUI;
        this.f104138f = finderCommentImageGalleryView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        if (!this.f104136d) {
            FinderCommentImageResetAlphaEvent finderCommentImageResetAlphaEvent = new FinderCommentImageResetAlphaEvent();
            finderCommentImageResetAlphaEvent.f51613g.f214567a = 1.0f;
            finderCommentImageResetAlphaEvent.e();
        }
        FinderCommentImageFlowUI finderCommentImageFlowUI = this.f104137e;
        ah0.v.V(new p0(finderCommentImageFlowUI));
        finderCommentImageFlowUI.D = false;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        FinderCommentImageFlowUI finderCommentImageFlowUI = this.f104137e;
        finderCommentImageFlowUI.D = true;
        ah0.v.T(20L, new q0(this.f104138f, finderCommentImageFlowUI));
    }
}
