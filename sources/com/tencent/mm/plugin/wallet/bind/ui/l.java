package com.tencent.mm.plugin.wallet.bind.ui;

import android.content.DialogInterface;
import com.tencent.mm.wallet_core.ui.r1;

/* loaded from: classes10.dex */
public class l implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletBankcardDetailUI f168617d;

    public l(WalletBankcardDetailUI walletBankcardDetailUI) {
        this.f168617d = walletBankcardDetailUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        int i17 = WalletBankcardDetailUI.f168522o;
        this.f168617d.L6(true);
        r1.s0(2, 1);
    }
}
