package n74;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import com.tencent.mm.plugin.ting.comment.view.TingCommentFooter;

/* loaded from: classes3.dex */
public final class c implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TingCommentFooter f309299d;

    public c(TingCommentFooter tingCommentFooter) {
        this.f309299d = tingCommentFooter;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        float fIntValue = ((Integer) animatedValue).intValue();
        TingCommentFooter tingCommentFooter = this.f309299d;
        ViewGroup.LayoutParams layoutParams = tingCommentFooter.getReplyBtn().getLayoutParams();
        layoutParams.width = fi5.d.b(fIntValue);
        tingCommentFooter.getReplyBtn().setLayoutParams(layoutParams);
        tingCommentFooter.getReplyBtn().setAlpha(fIntValue / tingCommentFooter.getReplyBtnWidth());
    }
}
