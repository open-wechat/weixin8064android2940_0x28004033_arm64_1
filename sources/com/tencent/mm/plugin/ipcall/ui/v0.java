package com.tencent.mm.plugin.ipcall.ui;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes3.dex */
public class v0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IPCallContactUI f134563d;

    public v0(IPCallContactUI iPCallContactUI) {
        this.f134563d = iPCallContactUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        IPCallContactUI iPCallContactUI = this.f134563d;
        iPCallContactUI.finish();
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        AppCompatActivity context = iPCallContactUI.getContext();
        ((g70.f) jVar).getClass();
        pp4.u.g(context);
    }
}
