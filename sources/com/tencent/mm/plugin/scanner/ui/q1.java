package com.tencent.mm.plugin.scanner.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public final class q1 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ScanPassportUI f150274d;

    public q1(ScanPassportUI scanPassportUI) {
        this.f150274d = scanPassportUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        ScanPassportUI scanPassportUI = this.f150274d;
        scanPassportUI.f150000g = true;
        scanPassportUI.finish();
    }
}
