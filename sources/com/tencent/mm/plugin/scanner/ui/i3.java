package com.tencent.mm.plugin.scanner.ui;

import android.content.Context;

/* loaded from: classes3.dex */
public final class i3 implements com.tencent.mm.ui.tools.j4 {

    /* renamed from: a */
    public final /* synthetic */ ScanTranslationResultUI f150231a;

    public i3(ScanTranslationResultUI scanTranslationResultUI) {
        this.f150231a = scanTranslationResultUI;
    }

    @Override // com.tencent.mm.ui.tools.j4
    public final void a() {
        ScanTranslationResultUI scanTranslationResultUI = this.f150231a;
        if (scanTranslationResultUI.f150045z == 1) {
            return;
        }
        scanTranslationResultUI.getClass();
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) scanTranslationResultUI, 0, false);
        i1Var.f198461i = new r3(scanTranslationResultUI);
        i1Var.f198469q = new s3(scanTranslationResultUI);
        i1Var.u();
    }
}
