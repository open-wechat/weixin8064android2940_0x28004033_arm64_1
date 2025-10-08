package com.tencent.mm.plugin.scanner.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.tencent.mm.autogen.events.PlayScanTranslateAnimEvent;

/* loaded from: classes11.dex */
public class d2 extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ ScanTranslationCaptureUI f150197d;

    public d2(ScanTranslationCaptureUI scanTranslationCaptureUI) {
        this.f150197d = scanTranslationCaptureUI;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        PlayScanTranslateAnimEvent playScanTranslateAnimEvent = new PlayScanTranslateAnimEvent();
        playScanTranslateAnimEvent.f51965g.f213599a = 3;
        playScanTranslateAnimEvent.e();
        ScanTranslationCaptureUI scanTranslationCaptureUI = this.f150197d;
        scanTranslationCaptureUI.K = false;
        scanTranslationCaptureUI.K6();
        scanTranslationCaptureUI.finish();
    }
}
