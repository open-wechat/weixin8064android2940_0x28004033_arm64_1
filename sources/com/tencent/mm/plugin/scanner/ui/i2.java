package com.tencent.mm.plugin.scanner.ui;

import android.content.DialogInterface;

/* loaded from: classes11.dex */
public class i2 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ScanTranslationCaptureUI f150230d;

    public i2(ScanTranslationCaptureUI scanTranslationCaptureUI) {
        this.f150230d = scanTranslationCaptureUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        int i17 = ScanTranslationCaptureUI.T;
        ScanTranslationCaptureUI scanTranslationCaptureUI = this.f150230d;
        scanTranslationCaptureUI.K6();
        scanTranslationCaptureUI.finish();
        scanTranslationCaptureUI.overridePendingTransition(0, 0);
    }
}
