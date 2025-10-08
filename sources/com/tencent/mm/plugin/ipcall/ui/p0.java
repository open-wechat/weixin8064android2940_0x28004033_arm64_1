package com.tencent.mm.plugin.ipcall.ui;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes3.dex */
public class p0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IPCallAddressUI f134502d;

    public p0(IPCallAddressUI iPCallAddressUI) {
        this.f134502d = iPCallAddressUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        AppCompatActivity context = this.f134502d.getContext();
        ((g70.f) jVar).getClass();
        pp4.u.g(context);
    }
}
