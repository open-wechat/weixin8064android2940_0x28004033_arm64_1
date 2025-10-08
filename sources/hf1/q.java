package hf1;

import android.animation.Animator;
import com.tencent.mm.plugin.audio.comment.view.BizCommentFooter;

/* loaded from: classes3.dex */
public final class q implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizCommentFooter f261080d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f261081e;

    public q(BizCommentFooter bizCommentFooter, boolean z16) {
        this.f261080d = bizCommentFooter;
        this.f261081e = z16;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        BizCommentFooter bizCommentFooter = this.f261080d;
        bizCommentFooter.getSmileyPanel().setVisibility(4);
        bizCommentFooter.setSmileyIcon(false);
        if (this.f261081e) {
            bizCommentFooter.setFooterMode(0);
        }
        if (bizCommentFooter.getAutoHideWithKeyboard()) {
            bizCommentFooter.setVisibility(8);
        }
        a commentFooterStateListener = bizCommentFooter.getCommentFooterStateListener();
        if (commentFooterStateListener != null) {
            commentFooterStateListener.c();
        }
        a commentFooterStateListener2 = bizCommentFooter.getCommentFooterStateListener();
        if (commentFooterStateListener2 != null) {
            commentFooterStateListener2.g();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        a commentFooterStateListener = this.f261080d.getCommentFooterStateListener();
        if (commentFooterStateListener != null) {
            commentFooterStateListener.b();
        }
    }
}
