package com.tencent.mm.plugin.scanner.ui;

import android.content.DialogInterface;

/* loaded from: classes11.dex */
public final class c3 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScanTranslationResultUI f150188d;

    public c3(ScanTranslationResultUI scanTranslationResultUI) {
        this.f150188d = scanTranslationResultUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        int i17 = ScanTranslationResultUI.H;
        this.f150188d.N6();
    }
}
