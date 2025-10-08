package com.tencent.mm.plugin.remittance.mobile.ui;

import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.WCPayTransferToPhoneActionReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class d0 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d */
    public final /* synthetic */ MobileRemitNumberInputUI f147351d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(MobileRemitNumberInputUI mobileRemitNumberInputUI) {
        super(false);
        this.f147351d = mobileRemitNumberInputUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        m2.j("MicroMsg.mobileRemit.MobileRemitNumberInputUI", "mSubmitBt click!", null);
        MobileRemitNumberInputUI mobileRemitNumberInputUI = this.f147351d;
        mobileRemitNumberInputUI.doSceneProgress(new zk3.h(mobileRemitNumberInputUI.f147273n.getText(), "", mobileRemitNumberInputUI.f147278s.f396322n, !x8.K0(mobileRemitNumberInputUI.f147281v) ? 3 : 1), true);
        WCPayTransferToPhoneActionReportStruct wCPayTransferToPhoneActionReportStruct = new WCPayTransferToPhoneActionReportStruct();
        wCPayTransferToPhoneActionReportStruct.f59187d = 5;
        wCPayTransferToPhoneActionReportStruct.k();
    }
}
