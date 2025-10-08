package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes3.dex */
public class x0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContactsSyncUI f69938d;

    public x0(ContactsSyncUI contactsSyncUI) {
        this.f69938d = contactsSyncUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        AppCompatActivity context = this.f69938d.getContext();
        ((g70.f) jVar).getClass();
        pp4.u.g(context);
    }
}
