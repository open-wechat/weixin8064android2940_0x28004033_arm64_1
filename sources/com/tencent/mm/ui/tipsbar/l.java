package com.tencent.mm.ui.tipsbar;

import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;

/* loaded from: classes3.dex */
public final class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatTipsBarGroup f196731d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f196732e;

    public l(ChatTipsBarGroup chatTipsBarGroup, int i16) {
        this.f196731d = chatTipsBarGroup;
        this.f196732e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ChatTipsBarGroup chatTipsBarGroup = this.f196731d;
        chatTipsBarGroup.f196696m.setClipToOutline(true);
        int height = chatTipsBarGroup.f196691e.getHeight();
        ViewPropertyAnimator viewPropertyAnimatorAlpha = chatTipsBarGroup.f196695i.animate().alpha(0.0f);
        viewPropertyAnimatorAlpha.setInterpolator(new AccelerateDecelerateInterpolator());
        viewPropertyAnimatorAlpha.setDuration(250L);
        viewPropertyAnimatorAlpha.start();
        viewPropertyAnimatorAlpha.setUpdateListener(new j(chatTipsBarGroup, this.f196732e, height));
        viewPropertyAnimatorAlpha.setListener(new k(viewPropertyAnimatorAlpha, chatTipsBarGroup));
    }
}
