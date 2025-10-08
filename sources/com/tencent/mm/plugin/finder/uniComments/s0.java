package com.tencent.mm.plugin.finder.uniComments;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class s0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusCommentFooter f122626d;

    public s0(TextStatusCommentFooter textStatusCommentFooter) {
        this.f122626d = textStatusCommentFooter;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        float fIntValue = ((Integer) animatedValue).intValue();
        TextStatusCommentFooter textStatusCommentFooter = this.f122626d;
        ViewGroup.LayoutParams layoutParams = textStatusCommentFooter.getReplyBtn().getLayoutParams();
        layoutParams.width = fi5.d.b(fIntValue);
        textStatusCommentFooter.getReplyBtn().setLayoutParams(layoutParams);
        View replyBtn = textStatusCommentFooter.getReplyBtn();
        float replyBtnWidth = fIntValue / textStatusCommentFooter.getReplyBtnWidth();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(replyBtnWidth));
        Collections.reverse(arrayList);
        ie0.a.d(replyBtn, arrayList.toArray(), "com/tencent/mm/plugin/finder/uniComments/TextStatusCommentFooter$checkShowReplyBtn$3", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        replyBtn.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(replyBtn, "com/tencent/mm/plugin/finder/uniComments/TextStatusCommentFooter$checkShowReplyBtn$3", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }
}
