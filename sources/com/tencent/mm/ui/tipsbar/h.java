package com.tencent.mm.ui.tipsbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewPropertyAnimator;

/* loaded from: classes3.dex */
public final class h extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatTipsBarGroup f196721d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f196722e;

    public h(ChatTipsBarGroup chatTipsBarGroup, ViewPropertyAnimator viewPropertyAnimator) {
        this.f196721d = chatTipsBarGroup;
        this.f196722e = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationEnd(animation);
        this.f196721d.f196698o = false;
        this.f196722e.setListener(null);
    }
}
