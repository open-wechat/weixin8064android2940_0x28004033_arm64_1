package com.tencent.mm.plugin.lite.ui;

import android.animation.ValueAnimator;

/* loaded from: classes10.dex */
public final class n implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ WxaHalfScreenLiteAppView f135790d;

    /* renamed from: e */
    public final /* synthetic */ float f135791e;

    public n(WxaHalfScreenLiteAppView wxaHalfScreenLiteAppView, float f16) {
        this.f135790d = wxaHalfScreenLiteAppView;
        this.f135791e = f16;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        c uiEventListener = this.f135790d.getUiEventListener();
        if (uiEventListener != null) {
            uiEventListener.b(this.f135791e);
        }
    }
}
