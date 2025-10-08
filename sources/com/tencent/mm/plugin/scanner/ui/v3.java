package com.tencent.mm.plugin.scanner.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes13.dex */
public class v3 extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ ScannerFlashSwitcher f150319d;

    public v3(ScannerFlashSwitcher scannerFlashSwitcher) {
        this.f150319d = scannerFlashSwitcher;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f150319d.f150132d.setAlpha(1.0f);
    }
}
