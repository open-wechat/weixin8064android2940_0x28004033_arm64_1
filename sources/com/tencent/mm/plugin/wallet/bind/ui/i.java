package com.tencent.mm.plugin.wallet.bind.ui;

import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import tw4.c1;

/* loaded from: classes10.dex */
public class i implements c1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f168613a;

    public i(j jVar) {
        this.f168613a = jVar;
    }

    @Override // tw4.c1
    public void l(int i16) {
        if (i16 != 0) {
            return;
        }
        WalletBankcardDetailUI walletBankcardDetailUI = this.f168613a.f168615d;
        int i17 = WalletBankcardDetailUI.f168522o;
        walletBankcardDetailUI.getClass();
        Bankcard bankcard = walletBankcardDetailUI.f168523e;
        walletBankcardDetailUI.doSceneProgress(new ke4.a(bankcard.field_bankcardType, bankcard.field_bindSerial), true);
    }
}
