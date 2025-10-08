package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.plugin.wallet_core.model.BindCardOrder;
import wq4.kw4;

/* loaded from: classes10.dex */
public class m3 implements com.tencent.mm.wallet_core.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WalletLqtPlanAddUI f168251a;

    public m3(WalletLqtPlanAddUI walletLqtPlanAddUI) {
        this.f168251a = walletLqtPlanAddUI;
    }

    @Override // com.tencent.mm.wallet_core.g
    public Intent onProcessEnd(int i16, Bundle bundle) throws Throwable {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanAddUI", "bind card finish: %s", Integer.valueOf(i16));
        if (i16 != -1) {
            return null;
        }
        BindCardOrder bindCardOrder = (BindCardOrder) bundle.getParcelable("key_bindcard_value_result");
        WalletLqtPlanAddUI walletLqtPlanAddUI = this.f168251a;
        if (bindCardOrder != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanAddUI", "bind card serial: %s", bindCardOrder.f169585n);
            String str = bindCardOrder.f169585n;
            int i17 = WalletLqtPlanAddUI.f167957l1;
            Bankcard bankcardT6 = walletLqtPlanAddUI.T6(str);
            if (bankcardT6 != null) {
                kw4 kw4Var = walletLqtPlanAddUI.f167958J;
                kw4Var.f403514h = bankcardT6.field_bindSerial;
                kw4Var.f403512f = bankcardT6.field_bankcardType;
                kw4Var.f403521r = bankcardT6.field_bankName;
                kw4Var.f403513g = bankcardT6.field_bankcardTail;
                walletLqtPlanAddUI.W6();
            }
        }
        int i18 = WalletLqtPlanAddUI.f167957l1;
        walletLqtPlanAddUI.S6(false);
        return null;
    }
}
