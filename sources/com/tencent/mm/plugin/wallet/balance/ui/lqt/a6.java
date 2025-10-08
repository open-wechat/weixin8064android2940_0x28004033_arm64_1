package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.content.Intent;
import android.os.Bundle;

/* loaded from: classes10.dex */
public class a6 implements com.tencent.mm.wallet_core.g {
    public a6(WalletLqtSaveFetchUI walletLqtSaveFetchUI) {
    }

    @Override // com.tencent.mm.wallet_core.g
    public Intent onProcessEnd(int i16, Bundle bundle) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtSaveFetchUI", "feedbackData: %s", bundle);
        return null;
    }
}
