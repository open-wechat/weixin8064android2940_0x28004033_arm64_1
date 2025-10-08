package com.tencent.mm.plugin.scanner.ui;

import android.content.res.Resources;
import java.io.IOException;

/* loaded from: classes11.dex */
public class w1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ScanTranslationCaptureUI f150324d;

    public w1(ScanTranslationCaptureUI scanTranslationCaptureUI) {
        this.f150324d = scanTranslationCaptureUI;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException, IOException {
        int i16 = ScanTranslationCaptureUI.T;
        ScanTranslationCaptureUI scanTranslationCaptureUI = this.f150324d;
        scanTranslationCaptureUI.M6();
        scanTranslationCaptureUI.T6(scanTranslationCaptureUI.f150019w);
    }
}
