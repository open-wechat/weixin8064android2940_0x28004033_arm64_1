package com.tencent.mm.plugin.remittance.mobile.ui;

import android.view.MenuItem;
import com.tencent.mm.autogen.mmdata.rpt.WCPayTransferToPhoneActionReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import tw4.t4;
import wq4.xm3;

/* loaded from: classes10.dex */
public class k implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xm3 f147374d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f147375e;

    public k(l lVar, xm3 xm3Var) {
        this.f147375e = lVar;
        this.f147374d = xm3Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem != null && menuItem.getItemId() == 0) {
            xm3 xm3Var = this.f147374d;
            m2.j("MicroMsg.mobileRemit.MobileRemitHistoryRecodUI", "delete HisRcvr id:%s", xm3Var.f414470d);
            zk3.c cVar = new zk3.c(xm3Var.f414470d);
            l lVar = this.f147375e;
            lVar.f147379a.doSceneProgress(cVar, false);
            MobileRemitHistoryRecodUI mobileRemitHistoryRecodUI = lVar.f147379a;
            ((ArrayList) mobileRemitHistoryRecodUI.f147260m).remove(xm3Var);
            mobileRemitHistoryRecodUI.f147262o.notifyDataSetChanged();
            mobileRemitHistoryRecodUI.getClass();
            WCPayTransferToPhoneActionReportStruct wCPayTransferToPhoneActionReportStruct = new WCPayTransferToPhoneActionReportStruct();
            wCPayTransferToPhoneActionReportStruct.f59187d = 14;
            wCPayTransferToPhoneActionReportStruct.k();
        }
    }
}
