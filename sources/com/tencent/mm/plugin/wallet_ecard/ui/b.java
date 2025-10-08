package com.tencent.mm.plugin.wallet_ecard.ui;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.plugin.wallet_core.model.BindCardOrder;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.qc;

/* loaded from: classes10.dex */
public class b implements com.tencent.mm.wallet_core.g {

    /* renamed from: a */
    public final /* synthetic */ WalletECardBindCardListUI f171001a;

    public b(WalletECardBindCardListUI walletECardBindCardListUI) {
        this.f171001a = walletECardBindCardListUI;
    }

    @Override // com.tencent.mm.wallet_core.g
    public Intent onProcessEnd(int i16, Bundle bundle) {
        m2.j("MicroMsg.WalletECardBindCardListUI", "bind card end, resultCode: %s, feedbackData: %s", Integer.valueOf(i16), bundle);
        WalletECardBindCardListUI walletECardBindCardListUI = this.f171001a;
        if (i16 == -1) {
            BindCardOrder bindCardOrder = (BindCardOrder) bundle.getParcelable("key_bindcard_value_result");
            if (bindCardOrder != null) {
                qc qcVar = new qc();
                qcVar.f408181e = bundle.getString("key_bind_card_type");
                qcVar.f408185i = bindCardOrder.f169585n;
                qcVar.f408183g = bundle.getString("key_mobile");
                if (!x8.K0(qcVar.f408185i) && !x8.K0(qcVar.f408181e) && !x8.K0(qcVar.f408183g)) {
                    walletECardBindCardListUI.getNetController().d(qcVar);
                    return null;
                }
            }
            int i17 = WalletECardBindCardListUI.f170972p;
            walletECardBindCardListUI.M6();
        }
        walletECardBindCardListUI.f170978m = false;
        return null;
    }
}
