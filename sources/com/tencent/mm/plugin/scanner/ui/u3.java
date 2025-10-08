package com.tencent.mm.plugin.scanner.ui;

import android.animation.ValueAnimator;

/* loaded from: classes13.dex */
public class u3 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ ScannerFlashSwitcher f150314d;

    public u3(ScannerFlashSwitcher scannerFlashSwitcher) {
        this.f150314d = scannerFlashSwitcher;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f150314d.f150132d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }
}
