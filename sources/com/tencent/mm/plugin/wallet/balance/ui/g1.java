package com.tencent.mm.plugin.wallet.balance.ui;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class g1 implements Runnable {
    public g1(WalletBalanceResultUI walletBalanceResultUI) {
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.WalletBalanceResultUI", "update user info succ, end process", null);
    }
}
