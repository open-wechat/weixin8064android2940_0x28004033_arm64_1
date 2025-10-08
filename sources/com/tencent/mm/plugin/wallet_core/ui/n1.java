package com.tencent.mm.plugin.wallet_core.ui;

import android.os.Bundle;
import android.view.View;

/* loaded from: classes10.dex */
public class n1 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d */
    public final /* synthetic */ WalletBindCardResultUI f170470d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(WalletBindCardResultUI walletBindCardResultUI) {
        super(false);
        this.f170470d = walletBindCardResultUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        WalletBindCardResultUI walletBindCardResultUI = this.f170470d;
        walletBindCardResultUI.getClass();
        Bundle bundle = new Bundle();
        com.tencent.mm.wallet_core.h hVar = walletBindCardResultUI.F;
        if (hVar != null) {
            hVar.o(walletBindCardResultUI, 0, bundle);
        } else {
            walletBindCardResultUI.finish();
        }
    }
}
