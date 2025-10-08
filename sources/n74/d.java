package n74;

import android.animation.Animator;
import android.view.ViewGroup;
import com.tencent.mm.plugin.ting.comment.view.TingCommentFooter;

/* loaded from: classes3.dex */
public final class d implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TingCommentFooter f309301d;

    public d(TingCommentFooter tingCommentFooter) {
        this.f309301d = tingCommentFooter;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        TingCommentFooter tingCommentFooter = this.f309301d;
        ViewGroup.LayoutParams layoutParams = tingCommentFooter.getReplyBtn().getLayoutParams();
        layoutParams.width = tingCommentFooter.getReplyBtnWidth();
        tingCommentFooter.getReplyBtn().setLayoutParams(layoutParams);
        tingCommentFooter.getReplyBtn().setAlpha(1.0f);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        TingCommentFooter tingCommentFooter = this.f309301d;
        ViewGroup.LayoutParams layoutParams = tingCommentFooter.getReplyBtn().getLayoutParams();
        layoutParams.width = tingCommentFooter.getReplyBtnWidth();
        tingCommentFooter.getReplyBtn().setLayoutParams(layoutParams);
        tingCommentFooter.getReplyBtn().setAlpha(1.0f);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f309301d.getReplyBtn().setVisibility(0);
    }
}
