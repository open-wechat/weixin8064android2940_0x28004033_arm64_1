package pb0;

import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import nt0.ac;

/* loaded from: classes4.dex */
public final class n1 implements ac {
    @Override // nt0.ac
    public void D0(com.tencent.mm.modelbase.p0 addMsgInfo) {
        kotlin.jvm.internal.o.g(addMsgInfo, "addMsgInfo");
        String strG = yy0.j1.g(addMsgInfo.f66635a.f395287h);
        Map mapC = da.c(strG, "sysmsg", null);
        if (mapC == null) {
            return;
        }
        int iO = x8.O((String) mapC.get(".sysmsg.paymsg.PayMsgType"), -1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PayMsgListener", "got a pay msg, type = " + iO, null);
        if (iO != 16) {
            if (iO != 17) {
                if (iO != 37) {
                    return;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PayMsgListener", "receive c2c content update msg: %s", strG);
                rg0.j1.e().j(new m1(mapC));
                return;
            }
            int iO2 = x8.O((String) mapC.get(".sysmsg.paymsg.WalletType"), -1);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PayMsgListener", "MSG_TYPE_WALLET_TYPE_CHANGE,wallet_type=" + iO2, null);
            if (iO2 >= 0) {
                rg0.j1.u().d().w(339975, Integer.valueOf(iO2));
                return;
            }
            return;
        }
        int iO3 = x8.O((String) mapC.get(".sysmsg.paymsg.Flag"), 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PayMsgListener", "MSG_TYPE_WALLET_TYPE_CHANGE,wallet_type=" + iO3, null);
        if (iO3 == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PayMsgListener", "open wallet", null);
            nt0.w1.N();
        } else {
            if (iO3 != 2) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PayMsgListener", "close wallet", null);
            int iP = nt0.w1.p() & (-32769);
            rg0.j1.i();
            rg0.j1.u().d().w(40, Integer.valueOf(iP));
        }
    }

    @Override // nt0.ac
    public void U0(com.tencent.mm.modelbase.r0 msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
    }
}
