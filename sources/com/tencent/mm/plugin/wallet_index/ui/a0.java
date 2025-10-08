package com.tencent.mm.plugin.wallet_index.ui;

import android.content.DialogInterface;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class a0 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ WalletIapUI f171098d;

    public a0(WalletIapUI walletIapUI) {
        this.f171098d = walletIapUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        WalletIapUI walletIapUI = this.f171098d;
        m2.j("MicroMsg.WalletIapUI", "showLoadingDialog onCancel currentScene: %d", Integer.valueOf(walletIapUI.f171065f));
        eg4.f fVarA = walletIapUI.f171065f == 2 ? eg4.f.a(7) : eg4.f.a(1);
        Intent intent = new Intent();
        intent.putExtra("key_err_code", fVarA.f221201a);
        intent.putExtra("key_err_msg", fVarA.f221202b);
        walletIapUI.setResult(-1, intent);
        walletIapUI.finish();
    }
}
