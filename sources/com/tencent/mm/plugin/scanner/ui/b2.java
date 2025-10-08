package com.tencent.mm.plugin.scanner.ui;

import com.tencent.mm.R;

/* loaded from: classes11.dex */
public class b2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c2 f150177d;

    public b2(c2 c2Var) {
        this.f150177d = c2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        c2 c2Var = this.f150177d;
        ScanTranslationCaptureUI scanTranslationCaptureUI = c2Var.f150187b;
        tw4.e1.s(scanTranslationCaptureUI, scanTranslationCaptureUI.getString(R.string.cen), c2Var.f150187b.getString(R.string.f46545yv), new a2(this));
    }
}
