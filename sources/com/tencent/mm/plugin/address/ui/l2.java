package com.tencent.mm.plugin.address.ui;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes.dex */
public final class l2 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletAddAddressUI f70205d;

    public l2(WalletAddAddressUI walletAddAddressUI) {
        this.f70205d = walletAddAddressUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        AppCompatActivity context = this.f70205d.getContext();
        ((g70.f) jVar).getClass();
        pp4.u.g(context);
    }
}
