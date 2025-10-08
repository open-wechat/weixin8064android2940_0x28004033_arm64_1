package com.tencent.mm.plugin.wallet.pwd.ui;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class n2 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletSecuritySettingUI f169024d;

    public n2(WalletSecuritySettingUI walletSecuritySettingUI) {
        this.f169024d = walletSecuritySettingUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f169024d.finish();
    }
}
