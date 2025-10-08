package com.tencent.mm.plugin.wallet.pay.ui;

import android.content.DialogInterface;
import android.widget.CheckBox;

/* loaded from: classes3.dex */
public class x0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ CheckBox f168802d;

    /* renamed from: e */
    public final /* synthetic */ WalletPayUI f168803e;

    public x0(WalletPayUI walletPayUI, CheckBox checkBox) {
        this.f168803e = walletPayUI;
        this.f168802d = checkBox;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        if (this.f168802d.isChecked()) {
            rg0.j1.i();
            rg0.j1.u().d().w(196614, Boolean.FALSE);
        }
        this.f168803e.P6(false);
    }
}
