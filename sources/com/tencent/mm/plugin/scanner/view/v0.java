package com.tencent.mm.plugin.scanner.view;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;

/* loaded from: classes13.dex */
public class v0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ ScanRectDecorView f150634d;

    public v0(ScanRectDecorView scanRectDecorView) {
        this.f150634d = scanRectDecorView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ScanRectDecorView scanRectDecorView = this.f150634d;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) scanRectDecorView.f150543e.getLayoutParams();
        layoutParams.topMargin = scanRectDecorView.f150544f.getRect().top + ((int) ((scanRectDecorView.f150547i - scanRectDecorView.f150543e.getHeight()) * fFloatValue));
        scanRectDecorView.f150543e.setLayoutParams(layoutParams);
        float f16 = scanRectDecorView.f150548m;
        if (fFloatValue <= f16) {
            scanRectDecorView.f150543e.setAlpha(1.0f - ((f16 - fFloatValue) / f16));
        } else if (fFloatValue < 1.0f - f16) {
            scanRectDecorView.f150543e.setAlpha(1.0f);
        } else {
            scanRectDecorView.f150543e.setAlpha(1.0f - ((fFloatValue - (1.0f - f16)) / f16));
        }
    }
}
