package com.tencent.mm.plugin.scanner.ui;

import com.tencent.mm.R;

/* loaded from: classes11.dex */
public class h2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n2 f150221d;

    public h2(n2 n2Var) {
        this.f150221d = n2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (rg0.j1.d().o() == 6 || rg0.j1.d().o() == 4) {
            return;
        }
        n2 n2Var = this.f150221d;
        ScanTranslationCaptureUI scanTranslationCaptureUI = n2Var.f150262d;
        if (scanTranslationCaptureUI.I == 1) {
            tw4.e1.r(scanTranslationCaptureUI, scanTranslationCaptureUI.getString(R.string.i_o), "");
            n2Var.f150262d.L6();
        }
    }
}
