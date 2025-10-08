package com.tencent.mm.ui.tipsbar;

import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;

/* loaded from: classes3.dex */
public final class q implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ChatTipsBarGroup f196734d;

    public q(ChatTipsBarGroup chatTipsBarGroup) {
        this.f196734d = chatTipsBarGroup;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ChatTipsBarGroup chatTipsBarGroup = this.f196734d;
        chatTipsBarGroup.setTranslationY(-chatTipsBarGroup.getMeasuredHeight());
        chatTipsBarGroup.setAlpha(1.0f);
        ViewPropertyAnimator viewPropertyAnimatorTranslationY = chatTipsBarGroup.animate().translationY(0.0f);
        viewPropertyAnimatorTranslationY.setInterpolator(new AccelerateDecelerateInterpolator());
        viewPropertyAnimatorTranslationY.setDuration(200L);
        viewPropertyAnimatorTranslationY.start();
    }
}
