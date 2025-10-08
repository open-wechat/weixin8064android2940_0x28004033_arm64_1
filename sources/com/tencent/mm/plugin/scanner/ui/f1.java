package com.tencent.mm.plugin.scanner.ui;

import android.content.DialogInterface;

/* loaded from: classes3.dex */
public class f1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScanCardUI f150206d;

    public f1(ScanCardUI scanCardUI) {
        this.f150206d = scanCardUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        ScanCardUI scanCardUI = this.f150206d;
        scanCardUI.f149988h = true;
        scanCardUI.finish();
    }
}
