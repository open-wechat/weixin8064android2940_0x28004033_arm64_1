package com.tencent.mm.plugin.scanner.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes11.dex */
public class v1 extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ ScanTranslationCaptureUI f150317d;

    public v1(ScanTranslationCaptureUI scanTranslationCaptureUI) {
        this.f150317d = scanTranslationCaptureUI;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        ScanTranslationCaptureUI scanTranslationCaptureUI = this.f150317d;
        scanTranslationCaptureUI.K = false;
        scanTranslationCaptureUI.B.setVisibility(8);
    }
}
