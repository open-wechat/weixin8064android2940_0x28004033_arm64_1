package com.tencent.mm.plugin.wallet.pay.ui;

import android.content.DialogInterface;
import android.content.res.Resources;

/* loaded from: classes10.dex */
public class o0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ int f168779d;

    /* renamed from: e */
    public final /* synthetic */ WalletPayUI f168780e;

    public o0(WalletPayUI walletPayUI, int i16) {
        this.f168780e = walletPayUI;
        this.f168779d = i16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) throws Resources.NotFoundException {
        boolean z16 = WalletPayUI.f168692w1;
        WalletPayUI walletPayUI = this.f168780e;
        if (walletPayUI.d7()) {
            walletPayUI.f7(true);
        } else {
            walletPayUI.Z6(this.f168779d, false);
        }
    }
}
