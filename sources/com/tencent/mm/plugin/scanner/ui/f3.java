package com.tencent.mm.plugin.scanner.ui;

import com.tencent.mm.R;

/* loaded from: classes11.dex */
public final class f3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScanTranslationResultUI f150207d;

    public f3(ScanTranslationResultUI scanTranslationResultUI) {
        this.f150207d = scanTranslationResultUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = ScanTranslationResultUI.H;
        ScanTranslationResultUI scanTranslationResultUI = this.f150207d;
        scanTranslationResultUI.R6();
        tw4.e1.s(scanTranslationResultUI.getContext(), scanTranslationResultUI.getResources().getString(R.string.cen), scanTranslationResultUI.getResources().getString(R.string.f46545yv), new e3(scanTranslationResultUI));
    }
}
