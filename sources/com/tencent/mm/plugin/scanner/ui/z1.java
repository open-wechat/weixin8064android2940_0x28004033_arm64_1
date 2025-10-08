package com.tencent.mm.plugin.scanner.ui;

import com.tencent.mm.R;

/* loaded from: classes11.dex */
public class z1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c2 f150457d;

    public z1(c2 c2Var) {
        this.f150457d = c2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        c2 c2Var = this.f150457d;
        ScanTranslationCaptureUI scanTranslationCaptureUI = c2Var.f150187b;
        tw4.e1.s(scanTranslationCaptureUI, scanTranslationCaptureUI.getString(R.string.cen), c2Var.f150187b.getString(R.string.f46545yv), new y1(this));
    }
}
