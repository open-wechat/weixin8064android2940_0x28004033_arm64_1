package com.tencent.mm.plugin.scanner.ui;

import android.graphics.Bitmap;

/* loaded from: classes11.dex */
public final class h3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f150222d;

    /* renamed from: e */
    public final /* synthetic */ Bitmap f150223e;

    /* renamed from: f */
    public final /* synthetic */ ScanTranslationResultUI f150224f;

    public h3(int i16, Bitmap bitmap, ScanTranslationResultUI scanTranslationResultUI) {
        this.f150222d = i16;
        this.f150223e = bitmap;
        this.f150224f = scanTranslationResultUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb6 = new StringBuilder("drawTranslationResult() called with: session = ");
        int i16 = this.f150222d;
        sb6.append(i16);
        sb6.append(", newBitmap = ");
        Bitmap bitmap = this.f150223e;
        sb6.append(bitmap);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationResultUI", sb6.toString(), null);
        ScanTranslationResultUI scanTranslationResultUI = this.f150224f;
        if (i16 == scanTranslationResultUI.f150044y) {
            if (bitmap == null) {
                scanTranslationResultUI.O6(null);
                return;
            }
            scanTranslationResultUI.D.f56831i = (int) (System.currentTimeMillis() - scanTranslationResultUI.E[1]);
            scanTranslationResultUI.f150038s = bitmap;
            ScanTranslationResultUI.L6(scanTranslationResultUI);
            scanTranslationResultUI.Q6(scanTranslationResultUI.f150038s);
        }
    }
}
