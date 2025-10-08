package com.tencent.mm.plugin.scanner.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public final class o1 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ScanPassportUI f150266d;

    public o1(ScanPassportUI scanPassportUI) {
        this.f150266d = scanPassportUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        ScanPassportUI scanPassportUI = this.f150266d;
        scanPassportUI.f150000g = true;
        scanPassportUI.finish();
    }
}
