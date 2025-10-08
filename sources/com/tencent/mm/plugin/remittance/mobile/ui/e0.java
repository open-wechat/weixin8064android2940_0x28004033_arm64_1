package com.tencent.mm.plugin.remittance.mobile.ui;

import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.WCPayTransferToPhoneActionReportStruct;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class e0 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d */
    public final /* synthetic */ MobileRemitNumberInputUI f147354d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(MobileRemitNumberInputUI mobileRemitNumberInputUI) {
        super(false);
        this.f147354d = mobileRemitNumberInputUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        m2.j("MicroMsg.mobileRemit.MobileRemitNumberInputUI", "history click!", null);
        int i16 = MobileRemitNumberInputUI.f147266w;
        MobileRemitNumberInputUI mobileRemitNumberInputUI = this.f147354d;
        mobileRemitNumberInputUI.getClass();
        mobileRemitNumberInputUI.doSceneProgress(new zk3.f("", mobileRemitNumberInputUI.f147278s.f396322n), true);
        WCPayTransferToPhoneActionReportStruct wCPayTransferToPhoneActionReportStruct = new WCPayTransferToPhoneActionReportStruct();
        wCPayTransferToPhoneActionReportStruct.f59187d = 12;
        wCPayTransferToPhoneActionReportStruct.k();
    }
}
