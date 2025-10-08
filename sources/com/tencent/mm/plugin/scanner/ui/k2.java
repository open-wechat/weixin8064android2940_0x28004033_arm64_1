package com.tencent.mm.plugin.scanner.ui;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public class k2 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ScanTranslationCaptureUI f150238d;

    public k2(ScanTranslationCaptureUI scanTranslationCaptureUI) {
        this.f150238d = scanTranslationCaptureUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        ScanTranslationCaptureUI scanTranslationCaptureUI = this.f150238d;
        scanTranslationCaptureUI.C = true;
        scanTranslationCaptureUI.finish();
    }
}
