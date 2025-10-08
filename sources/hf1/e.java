package hf1;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import com.tencent.mm.plugin.audio.comment.view.BizCommentFooter;

/* loaded from: classes3.dex */
public final class e implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizCommentFooter f261067d;

    public e(BizCommentFooter bizCommentFooter) {
        this.f261067d = bizCommentFooter;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        float fIntValue = ((Integer) animatedValue).intValue();
        BizCommentFooter bizCommentFooter = this.f261067d;
        ViewGroup.LayoutParams layoutParams = bizCommentFooter.getReplyBtn().getLayoutParams();
        layoutParams.width = fi5.d.b(fIntValue);
        bizCommentFooter.getReplyBtn().setLayoutParams(layoutParams);
        bizCommentFooter.getReplyBtn().setAlpha(fIntValue / bizCommentFooter.getReplyBtnWidth());
    }
}
