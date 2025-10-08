package com.tencent.mm.plugin.finder.view;

import android.view.animation.Animation;
import android.widget.FrameLayout;

/* loaded from: classes2.dex */
public final class ee implements Animation.AnimationListener {

    /* renamed from: a */
    public final /* synthetic */ FinderNPSFrameLayout f124123a;

    /* renamed from: b */
    public final /* synthetic */ FrameLayout f124124b;

    public ee(FinderNPSFrameLayout finderNPSFrameLayout, bd0.r1 r1Var, FrameLayout frameLayout) {
        this.f124123a = finderNPSFrameLayout;
        this.f124124b = frameLayout;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        int i16 = FinderNPSFrameLayout.f123513q;
        FinderNPSFrameLayout finderNPSFrameLayout = this.f124123a;
        finderNPSFrameLayout.getClass();
        FrameLayout frameLayout = finderNPSFrameLayout.f123521n;
        if (frameLayout != null) {
            com.tencent.mm.ui.wj.c(frameLayout);
        }
        finderNPSFrameLayout.f123521n = this.f124124b;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
