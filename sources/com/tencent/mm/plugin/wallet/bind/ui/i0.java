package com.tencent.mm.plugin.wallet.bind.ui;

import android.content.Intent;
import android.os.Bundle;

/* loaded from: classes10.dex */
public class i0 implements com.tencent.mm.wallet_core.g {

    /* renamed from: a */
    public final /* synthetic */ WalletUnbindBankCardProxyUI f168614a;

    public i0(WalletUnbindBankCardProxyUI walletUnbindBankCardProxyUI) {
        this.f168614a = walletUnbindBankCardProxyUI;
    }

    @Override // com.tencent.mm.wallet_core.g
    public Intent onProcessEnd(int i16, Bundle bundle) {
        WalletUnbindBankCardProxyUI walletUnbindBankCardProxyUI = this.f168614a;
        if (i16 == -1) {
            walletUnbindBankCardProxyUI.setResult(-1);
            return null;
        }
        if (i16 == 0) {
            walletUnbindBankCardProxyUI.setResult(0);
            return null;
        }
        if (i16 != 1) {
            return null;
        }
        walletUnbindBankCardProxyUI.setResult(1);
        return null;
    }
}
