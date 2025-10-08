package com.tencent.mm.plugin.scanner.ui;

import com.tencent.mm.R;

/* loaded from: classes11.dex */
public final class b3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScanTranslationResultUI f150178d;

    public b3(ScanTranslationResultUI scanTranslationResultUI) {
        this.f150178d = scanTranslationResultUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = ScanTranslationResultUI.H;
        ScanTranslationResultUI scanTranslationResultUI = this.f150178d;
        scanTranslationResultUI.R6();
        tw4.e1.s(scanTranslationResultUI.getContext(), scanTranslationResultUI.getResources().getString(R.string.iaw), scanTranslationResultUI.getResources().getString(R.string.f46545yv), new a3(scanTranslationResultUI));
    }
}
