package com.tencent.mm.plugin.remittance.mobile.ui;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.WCPayTransferToPhoneActionReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.xm3;

/* loaded from: classes10.dex */
public class l implements x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MobileRemitHistoryRecodUI f147379a;

    public l(MobileRemitHistoryRecodUI mobileRemitHistoryRecodUI) {
        this.f147379a = mobileRemitHistoryRecodUI;
    }

    @Override // com.tencent.mm.plugin.remittance.mobile.ui.x
    public void onClick(View view) {
        m2.j("MicroMsg.mobileRemit.MobileRemitHistoryRecodUI", "mHistroyRecordRv click!", null);
        xm3 xm3Var = (xm3) view.getTag();
        int i16 = xm3Var.f414475i;
        MobileRemitHistoryRecodUI mobileRemitHistoryRecodUI = this.f147379a;
        if (i16 != 0) {
            tw4.e1.D(mobileRemitHistoryRecodUI.getContext(), mobileRemitHistoryRecodUI.getResources().getString(R.string.f48368gx1), "", mobileRemitHistoryRecodUI.getResources().getString(R.string.gww), false, null).show();
        } else {
            mobileRemitHistoryRecodUI.doSceneProgress(new zk3.h("", xm3Var.f414470d, mobileRemitHistoryRecodUI.f147257g, 2), true);
        }
        int i17 = MobileRemitHistoryRecodUI.f147254s;
        mobileRemitHistoryRecodUI.getClass();
        WCPayTransferToPhoneActionReportStruct wCPayTransferToPhoneActionReportStruct = new WCPayTransferToPhoneActionReportStruct();
        wCPayTransferToPhoneActionReportStruct.f59187d = 13;
        wCPayTransferToPhoneActionReportStruct.k();
    }
}
