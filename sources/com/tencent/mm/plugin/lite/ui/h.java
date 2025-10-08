package com.tencent.mm.plugin.lite.ui;

import android.animation.ValueAnimator;

/* loaded from: classes10.dex */
public final class h implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ ScrollableFrameLayout f135757d;

    public h(ScrollableFrameLayout scrollableFrameLayout) {
        this.f135757d = scrollableFrameLayout;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        ScrollableFrameLayout scrollableFrameLayout = this.f135757d;
        c uiEventListener = scrollableFrameLayout.getUiEventListener();
        if (uiEventListener != null) {
            uiEventListener.b(scrollableFrameLayout.getHorizontalScroll() ? scrollableFrameLayout.getTranslationX() : scrollableFrameLayout.getTranslationY());
        }
    }
}
