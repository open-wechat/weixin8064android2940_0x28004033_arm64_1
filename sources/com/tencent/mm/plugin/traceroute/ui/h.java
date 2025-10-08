package com.tencent.mm.plugin.traceroute.ui;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;

/* loaded from: classes3.dex */
public class h implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ NetworkDiagnoseAllInOneUI f165350d;

    public h(NetworkDiagnoseAllInOneUI networkDiagnoseAllInOneUI) {
        this.f165350d = networkDiagnoseAllInOneUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        h70.j jVar = (h70.j) n0.c(h70.j.class);
        AppCompatActivity context = this.f165350d.getContext();
        ((g70.f) jVar).getClass();
        pp4.u.g(context);
    }
}
