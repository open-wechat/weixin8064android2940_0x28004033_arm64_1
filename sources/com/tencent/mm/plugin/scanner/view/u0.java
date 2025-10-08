package com.tencent.mm.plugin.scanner.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;

/* loaded from: classes13.dex */
public class u0 extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ ScanRectDecorView f150632d;

    public u0(ScanRectDecorView scanRectDecorView) {
        this.f150632d = scanRectDecorView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f150632d.f150543e.setVisibility(8);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        ScanRectDecorView scanRectDecorView = this.f150632d;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) scanRectDecorView.f150543e.getLayoutParams();
        layoutParams.topMargin = scanRectDecorView.f150544f.getRect().top;
        scanRectDecorView.f150543e.setLayoutParams(layoutParams);
        scanRectDecorView.f150543e.setVisibility(0);
    }
}
