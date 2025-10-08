package com.tencent.mm.plugin.scanner.ui;

import com.tencent.mm.R;

/* loaded from: classes11.dex */
public class x1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c2 f150443d;

    public x1(c2 c2Var) {
        this.f150443d = c2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        ScanTranslationCaptureUI scanTranslationCaptureUI = this.f150443d.f150187b;
        scanTranslationCaptureUI.P.f56828f = 3L;
        tw4.e1.S(scanTranslationCaptureUI, scanTranslationCaptureUI.getString(R.string.iaw));
    }
}
