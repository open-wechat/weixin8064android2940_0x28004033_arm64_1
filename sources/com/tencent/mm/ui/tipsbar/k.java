package com.tencent.mm.ui.tipsbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class k extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f196729d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ChatTipsBarGroup f196730e;

    public k(ViewPropertyAnimator viewPropertyAnimator, ChatTipsBarGroup chatTipsBarGroup) {
        this.f196729d = viewPropertyAnimator;
        this.f196730e = chatTipsBarGroup;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationEnd(animation);
        this.f196729d.setListener(null);
        ChatTipsBarGroup chatTipsBarGroup = this.f196730e;
        View view = chatTipsBarGroup.f196695i;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/tipsbar/ChatTipsBarGroup$animToFoldMode$2$1$2", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/ui/tipsbar/ChatTipsBarGroup$animToFoldMode$2$1$2", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ViewGroup.LayoutParams layoutParams = chatTipsBarGroup.f196696m.getLayoutParams();
        layoutParams.height = 0;
        chatTipsBarGroup.f196696m.setLayoutParams(layoutParams);
        chatTipsBarGroup.f196697n = false;
    }
}
