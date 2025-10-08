package com.tencent.mm.plugin.scanner.ui;

import android.content.DialogInterface;

/* loaded from: classes11.dex */
public class l2 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScanTranslationCaptureUI f150244d;

    public l2(ScanTranslationCaptureUI scanTranslationCaptureUI) {
        this.f150244d = scanTranslationCaptureUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        int i17 = ScanTranslationCaptureUI.T;
        this.f150244d.L6();
    }
}
