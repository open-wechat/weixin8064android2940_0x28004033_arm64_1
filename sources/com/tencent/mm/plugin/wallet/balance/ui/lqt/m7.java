package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.view.View;

/* loaded from: classes10.dex */
public class m7 implements com.tencent.mm.wallet_core.ui.z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.wallet_core.ui.z f168257a;

    public m7(WalletLqtSaveFetchUI walletLqtSaveFetchUI, String str, String str2, String str3, com.tencent.mm.wallet_core.ui.z zVar) {
        this.f168257a = zVar;
    }

    @Override // com.tencent.mm.wallet_core.ui.z
    public void onClick(View view) {
        com.tencent.mm.wallet_core.ui.z zVar = this.f168257a;
        if (zVar != null) {
            zVar.onClick(view);
        }
    }
}
