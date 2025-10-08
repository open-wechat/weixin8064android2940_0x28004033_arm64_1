package com.tencent.mm.plugin.wallet_index.ui;

import android.content.Intent;
import com.tencent.mm.ui.v9;

/* loaded from: classes10.dex */
public class s implements v9 {

    /* renamed from: d */
    public final /* synthetic */ t f171159d;

    public s(t tVar) {
        this.f171159d = tVar;
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        t tVar = this.f171159d;
        WalletBrandUI walletBrandUI = tVar.f171174b;
        if (i16 == walletBrandUI.f171050m) {
            walletBrandUI.setResult(i17, intent);
            tVar.f171174b.finish();
        }
    }
}
