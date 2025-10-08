package com.tencent.mm.plugin.scanner.ui;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes3.dex */
public class e1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScanCardUI f150201d;

    public e1(ScanCardUI scanCardUI) {
        this.f150201d = scanCardUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        ScanCardUI scanCardUI = this.f150201d;
        AppCompatActivity context = scanCardUI.getContext();
        ((g70.f) jVar).getClass();
        pp4.u.g(context);
        scanCardUI.f149988h = true;
        scanCardUI.finish();
    }
}
