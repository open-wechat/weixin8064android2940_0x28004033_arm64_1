package com.tencent.mm.plugin.finder.uniComments;

import android.animation.Animator;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class t0 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusCommentFooter f122632d;

    public t0(TextStatusCommentFooter textStatusCommentFooter) {
        this.f122632d = textStatusCommentFooter;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        View replyBtn = this.f122632d.getReplyBtn();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(replyBtn, arrayList.toArray(), "com/tencent/mm/plugin/finder/uniComments/TextStatusCommentFooter$checkShowReplyBtn$4", "onAnimationCancel", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        replyBtn.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(replyBtn, "com/tencent/mm/plugin/finder/uniComments/TextStatusCommentFooter$checkShowReplyBtn$4", "onAnimationCancel", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        View replyBtn = this.f122632d.getReplyBtn();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(replyBtn, arrayList.toArray(), "com/tencent/mm/plugin/finder/uniComments/TextStatusCommentFooter$checkShowReplyBtn$4", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        replyBtn.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(replyBtn, "com/tencent/mm/plugin/finder/uniComments/TextStatusCommentFooter$checkShowReplyBtn$4", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        View replyBtn = this.f122632d.getReplyBtn();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(replyBtn, arrayList.toArray(), "com/tencent/mm/plugin/finder/uniComments/TextStatusCommentFooter$checkShowReplyBtn$4", "onAnimationStart", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        replyBtn.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(replyBtn, "com/tencent/mm/plugin/finder/uniComments/TextStatusCommentFooter$checkShowReplyBtn$4", "onAnimationStart", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
