package wy2;

import com.tencent.mm.modelbase.p0;
import com.tencent.mm.modelbase.r0;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import nt0.ac;
import nt0.n8;
import yy0.j1;

/* loaded from: classes4.dex */
public class w implements ac {
    @Override // nt0.ac
    public void D0(p0 p0Var) {
        m2.j("WCONotifyListener", "WCONotify onRecieveMsg", null);
        String strG = j1.g(p0Var.f66635a.f395287h);
        if (strG == null || strG.length() == 0) {
            m2.e("WCONotifyListener", "WCONotify onReceiveMsg, msgContent is null", null);
            return;
        }
        Map mapC = da.c(strG, "sysmsg", null);
        if (mapC == null) {
            m2.e("WCONotifyListener", "WCONotify onReceiveMsg, values is null", null);
            return;
        }
        if (mapC.containsKey(".sysmsg.WCONotify.NotifyGetBalance")) {
            int iO = x8.O((String) mapC.get(".sysmsg.WCONotify.NotifyGetBalance"), 0);
            m2.j("WCONotifyListener", "WCONotify NotifyGetBalance: %d", Integer.valueOf(iO));
            if (iO > 0) {
                n8.e().g(new yy2.g(2));
            }
        }
    }

    @Override // nt0.ac
    public void U0(r0 r0Var) {
    }
}
