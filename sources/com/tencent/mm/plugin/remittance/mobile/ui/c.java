package com.tencent.mm.plugin.remittance.mobile.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.WCPayTransferToPhoneActionReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import pb0.a3;
import wq4.jh5;

/* loaded from: classes10.dex */
public class c implements com.tencent.mm.wallet_core.ui.z {

    /* renamed from: a */
    public final /* synthetic */ BankMobileRemittanceChooseUI f147346a;

    public c(BankMobileRemittanceChooseUI bankMobileRemittanceChooseUI) {
        this.f147346a = bankMobileRemittanceChooseUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z
    public void onClick(View view) {
        boolean zF = ((a3) bv4.n0.c(a3.class)).Ma().p().f();
        m2.j("MicroMsg.BankMobile.BankMobileRemittanceChooseUI", "onClick() go to WalletPasswordSettingUI, isNewSetting: %b", Boolean.valueOf(zF));
        BankMobileRemittanceChooseUI bankMobileRemittanceChooseUI = this.f147346a;
        if (zF) {
            jh5 jh5Var = new jh5();
            jh5Var.f402373d = 4;
            jh5Var.f402374e = "paySettingsUseCase";
            com.tencent.mm.plugin.wallet_core.utils.y1.c(bankMobileRemittanceChooseUI.getContext(), jh5Var, null);
        } else {
            Intent intent = new Intent();
            intent.putExtra("key_enter_scene", 1);
            oq4.l.j(bankMobileRemittanceChooseUI.getContext(), "wallet", ".pwd.ui.WalletPasswordSettingUI", intent, null);
        }
        int i16 = BankMobileRemittanceChooseUI.f147248m;
        bankMobileRemittanceChooseUI.getClass();
        WCPayTransferToPhoneActionReportStruct wCPayTransferToPhoneActionReportStruct = new WCPayTransferToPhoneActionReportStruct();
        wCPayTransferToPhoneActionReportStruct.f59187d = 11;
        wCPayTransferToPhoneActionReportStruct.k();
    }
}
