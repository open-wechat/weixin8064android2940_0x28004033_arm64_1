package com.tencent.mm.plugin.ipcall.ui;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes3.dex */
public class r1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IPCallDialUI f134518d;

    public r1(IPCallDialUI iPCallDialUI) {
        this.f134518d = iPCallDialUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        AppCompatActivity context = this.f134518d.getContext();
        ((g70.f) jVar).getClass();
        pp4.u.g(context);
    }
}
