package hf1;

import android.animation.Animator;
import com.tencent.mm.plugin.audio.comment.view.BizCommentFooter;

/* loaded from: classes3.dex */
public final class f implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizCommentFooter f261068d;

    public f(BizCommentFooter bizCommentFooter) {
        this.f261068d = bizCommentFooter;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f261068d.getReplyBtn().setVisibility(8);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f261068d.getReplyBtn().setVisibility(8);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f261068d.getReplyBtn().setVisibility(0);
    }
}
