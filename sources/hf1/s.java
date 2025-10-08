package hf1;

import android.animation.Animator;
import com.tencent.mm.plugin.audio.comment.view.BizCommentFooter;

/* loaded from: classes3.dex */
public final class s implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizCommentFooter f261083d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f261084e;

    public s(BizCommentFooter bizCommentFooter, int i16) {
        this.f261083d = bizCommentFooter;
        this.f261084e = i16;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        BizCommentFooter bizCommentFooter = this.f261083d;
        bizCommentFooter.setFooterMode(2);
        bizCommentFooter.setSmileyIcon(false);
        bizCommentFooter.getSmileyBtn().setTag(Boolean.FALSE);
        a commentFooterStateListener = bizCommentFooter.getCommentFooterStateListener();
        int i16 = this.f261084e;
        if (commentFooterStateListener != null) {
            commentFooterStateListener.e(i16);
        }
        a commentFooterStateListener2 = bizCommentFooter.getCommentFooterStateListener();
        if (commentFooterStateListener2 != null) {
            commentFooterStateListener2.a(bizCommentFooter.getEditLayoutMinHeight() + i16);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        BizCommentFooter bizCommentFooter = this.f261083d;
        if (bizCommentFooter.getAutoHideWithKeyboard()) {
            bizCommentFooter.setVisibility(0);
        }
        a commentFooterStateListener = bizCommentFooter.getCommentFooterStateListener();
        if (commentFooterStateListener != null) {
            commentFooterStateListener.h(bizCommentFooter.getEditLayoutMinHeight() + this.f261084e);
        }
    }
}
