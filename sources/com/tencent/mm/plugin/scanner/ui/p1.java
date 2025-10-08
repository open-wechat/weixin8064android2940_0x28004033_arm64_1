package com.tencent.mm.plugin.scanner.ui;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes10.dex */
public final class p1 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ScanPassportUI f150270d;

    public p1(ScanPassportUI scanPassportUI) {
        this.f150270d = scanPassportUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        ScanPassportUI scanPassportUI = this.f150270d;
        AppCompatActivity context = scanPassportUI.getContext();
        ((g70.f) jVar).getClass();
        pp4.u.g(context);
        scanPassportUI.f150000g = true;
        scanPassportUI.finish();
    }
}
