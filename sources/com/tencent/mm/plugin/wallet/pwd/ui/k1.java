package com.tencent.mm.plugin.wallet.pwd.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class k1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletPasswordSettingUI f169006d;

    public k1(WalletPasswordSettingUI walletPasswordSettingUI) {
        this.f169006d = walletPasswordSettingUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        WalletPasswordSettingUI.M6(this.f169006d, 0);
    }
}
