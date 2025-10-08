package com.tencent.mm.plugin.wallet.pay.ui;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class a1 implements com.tencent.mm.wallet_core.g {

    /* renamed from: a */
    public final /* synthetic */ WalletPayUI f168730a;

    public a1(WalletPayUI walletPayUI) {
        this.f168730a = walletPayUI;
    }

    @Override // com.tencent.mm.wallet_core.g
    public Intent onProcessEnd(int i16, Bundle bundle) {
        WalletPayUI walletPayUI = this.f168730a;
        m2.j(walletPayUI.f168695e, "pay process end", null);
        walletPayUI.f168711s = false;
        return new Intent();
    }
}
