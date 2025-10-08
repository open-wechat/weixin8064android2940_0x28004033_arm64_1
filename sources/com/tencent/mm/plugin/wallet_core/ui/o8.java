package com.tencent.mm.plugin.wallet_core.ui;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class o8 implements a4 {

    /* renamed from: a */
    public final /* synthetic */ WalletSelectBankcardUI f170529a;

    public o8(WalletSelectBankcardUI walletSelectBankcardUI) {
        this.f170529a = walletSelectBankcardUI;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.a4
    public void onClick(View view) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletSelectBankcardUI", "hy: user clicked the phone.go to dial", null);
        WalletSelectBankcardUI walletSelectBankcardUI = this.f170529a;
        com.tencent.mm.wallet_core.ui.r1.g(walletSelectBankcardUI, walletSelectBankcardUI.getString(R.string.kfv));
    }
}
