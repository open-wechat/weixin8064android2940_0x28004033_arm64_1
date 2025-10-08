package com.tencent.mm.plugin.scanner.ui;

import android.content.DialogInterface;

/* loaded from: classes11.dex */
public class e2 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ScanTranslationCaptureUI f150202d;

    public e2(ScanTranslationCaptureUI scanTranslationCaptureUI) {
        this.f150202d = scanTranslationCaptureUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        ScanTranslationCaptureUI scanTranslationCaptureUI = this.f150202d;
        yn.e.g(scanTranslationCaptureUI);
        scanTranslationCaptureUI.finish();
    }
}
