package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.view.View;
import com.tencent.mm.R;
import wq4.ky4;
import wq4.t86;

/* loaded from: classes8.dex */
public class w extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d */
    public final /* synthetic */ WalletLqtBalanceAutoTransferUI f168397d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(WalletLqtBalanceAutoTransferUI walletLqtBalanceAutoTransferUI) {
        super(false);
        this.f168397d = walletLqtBalanceAutoTransferUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        int i16 = WalletLqtBalanceAutoTransferUI.f167903u;
        WalletLqtBalanceAutoTransferUI walletLqtBalanceAutoTransferUI = this.f168397d;
        walletLqtBalanceAutoTransferUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtBalanceAutoTransferUI", "show time panel", null);
        ky4 ky4Var = walletLqtBalanceAutoTransferUI.f167914r;
        if (ky4Var == null) {
            return;
        }
        int size = ky4Var.f403603f.size();
        String[] strArr = new String[size];
        for (int i17 = 0; i17 < size; i17++) {
            strArr[i17] = walletLqtBalanceAutoTransferUI.M6((t86) walletLqtBalanceAutoTransferUI.f167914r.f403603f.get(i17), R.string.kop);
        }
        com.tencent.mm.ui.widget.picker.b0 b0Var = new com.tencent.mm.ui.widget.picker.b0(walletLqtBalanceAutoTransferUI.getContext(), strArr);
        b0Var.i(walletLqtBalanceAutoTransferUI.f167912p);
        b0Var.f198850t = new z(walletLqtBalanceAutoTransferUI, b0Var);
        b0Var.l();
    }
}
