package hf1;

import android.animation.Animator;
import com.tencent.mm.plugin.audio.comment.view.BizCommentFooter;

/* loaded from: classes3.dex */
public final class t implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizCommentFooter f261085d;

    public t(BizCommentFooter bizCommentFooter) {
        this.f261085d = bizCommentFooter;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        BizCommentFooter bizCommentFooter = this.f261085d;
        bizCommentFooter.setFooterMode(0);
        if (bizCommentFooter.getAutoHideWithKeyboard()) {
            bizCommentFooter.setVisibility(8);
        }
        a commentFooterStateListener = bizCommentFooter.getCommentFooterStateListener();
        if (commentFooterStateListener != null) {
            commentFooterStateListener.g();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        a commentFooterStateListener = this.f261085d.getCommentFooterStateListener();
        if (commentFooterStateListener != null) {
            commentFooterStateListener.b();
        }
    }
}
