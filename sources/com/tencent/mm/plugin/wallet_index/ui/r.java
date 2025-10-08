package com.tencent.mm.plugin.wallet_index.ui;

import com.tencent.mm.modelbase.n1;

/* loaded from: classes.dex */
public class r implements o {

    /* renamed from: a */
    public final /* synthetic */ WalletBrandUI f171158a;

    public r(WalletBrandUI walletBrandUI) {
        this.f171158a = walletBrandUI;
    }

    @Override // com.tencent.mm.plugin.wallet_index.ui.o
    public int a() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.wallet_index.ui.o
    public n1 b() {
        q qVar = new q(this);
        mq4.p pVar = (mq4.p) bv4.n0.c(mq4.p.class);
        WalletBrandUI walletBrandUI = this.f171158a;
        pVar.startWxpayJsApiPay(walletBrandUI.getContext(), walletBrandUI.f171049i, qVar, walletBrandUI.f171050m);
        return null;
    }

    @Override // com.tencent.mm.plugin.wallet_index.ui.o
    public String c() {
        return "";
    }

    @Override // com.tencent.mm.plugin.wallet_index.ui.o
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
    }
}
