package com.tencent.mm.plugin.wallet_index.ui;

import android.content.DialogInterface;
import com.tencent.mm.modelbase.s1;
import rg0.j1;

/* loaded from: classes10.dex */
public class k implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletBrandUI f171145d;

    public k(WalletBrandUI walletBrandUI) {
        this.f171145d = walletBrandUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        j1.i();
        s1 s1Var = j1.n().f345592b;
        WalletBrandUI walletBrandUI = this.f171145d;
        s1Var.d(walletBrandUI.f171048h);
        walletBrandUI.finish();
    }
}
