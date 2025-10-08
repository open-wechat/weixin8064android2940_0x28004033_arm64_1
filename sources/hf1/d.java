package hf1;

import android.animation.Animator;
import android.view.ViewGroup;
import com.tencent.mm.plugin.audio.comment.view.BizCommentFooter;

/* loaded from: classes3.dex */
public final class d implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizCommentFooter f261066d;

    public d(BizCommentFooter bizCommentFooter) {
        this.f261066d = bizCommentFooter;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        BizCommentFooter bizCommentFooter = this.f261066d;
        ViewGroup.LayoutParams layoutParams = bizCommentFooter.getReplyBtn().getLayoutParams();
        layoutParams.width = bizCommentFooter.getReplyBtnWidth();
        bizCommentFooter.getReplyBtn().setLayoutParams(layoutParams);
        bizCommentFooter.getReplyBtn().setAlpha(1.0f);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        BizCommentFooter bizCommentFooter = this.f261066d;
        ViewGroup.LayoutParams layoutParams = bizCommentFooter.getReplyBtn().getLayoutParams();
        layoutParams.width = bizCommentFooter.getReplyBtnWidth();
        bizCommentFooter.getReplyBtn().setLayoutParams(layoutParams);
        bizCommentFooter.getReplyBtn().setAlpha(1.0f);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f261066d.getReplyBtn().setVisibility(0);
    }
}
