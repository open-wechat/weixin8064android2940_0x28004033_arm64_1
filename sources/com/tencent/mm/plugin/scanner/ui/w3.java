package com.tencent.mm.plugin.scanner.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes13.dex */
public class w3 extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ ScannerFlashSwitcher f150326d;

    public w3(ScannerFlashSwitcher scannerFlashSwitcher) {
        this.f150326d = scannerFlashSwitcher;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f150326d.setVisibility(8);
    }
}
