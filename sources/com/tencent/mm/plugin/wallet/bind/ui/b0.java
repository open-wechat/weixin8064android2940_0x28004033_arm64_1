package com.tencent.mm.plugin.wallet.bind.ui;

import android.content.Intent;
import android.os.Bundle;

/* loaded from: classes10.dex */
public class b0 implements com.tencent.mm.wallet_core.g {

    /* renamed from: a */
    public final /* synthetic */ WalletBindUI f168598a;

    public b0(WalletBindUI walletBindUI) {
        this.f168598a = walletBindUI;
    }

    @Override // com.tencent.mm.wallet_core.g
    public Intent onProcessEnd(int i16, Bundle bundle) {
        return new Intent(this.f168598a.getContext(), (Class<?>) WalletBankcardManageUI.class);
    }
}
