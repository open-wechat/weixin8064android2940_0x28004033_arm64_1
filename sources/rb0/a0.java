package rb0;

import com.tencent.mm.modelbase.p0;
import com.tencent.mm.modelbase.r0;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.i1;
import com.tencent.mm.wallet_core.ui.r1;
import java.util.Map;
import java.util.regex.Pattern;
import nt0.ac;
import nt0.z9;
import rf4.a1;
import rf4.n1;
import rf4.o1;
import rf4.p1;
import yy0.j1;

/* loaded from: classes10.dex */
public class a0 implements ac {
    @Override // nt0.ac
    public void D0(p0 p0Var) {
        if (p1.f345096a == null) {
            p1.f345096a = new p1();
        }
        p1 p1Var = p1.f345096a;
        p1Var.getClass();
        String strG = j1.g(p0Var.f66635a.f395287h);
        Map mapC = da.c(strG, "sysmsg", null);
        int iO = x8.O((String) mapC.get(".sysmsg.paymsg.PayMsgType"), -1);
        boolean z16 = true;
        Object[] objArr = new Object[1];
        if (iO < 0) {
            m2.s("MicroMsg.WalletPushNotifyManager", "hy: paymsgtype error. maybe not found in xml", null);
        } else {
            m2.j("MicroMsg.WalletPushNotifyManager", "handle paymsg type: %s", Integer.valueOf(iO));
            if (iO == 12) {
                int iO2 = x8.O((String) mapC.get(".sysmsg.paymsg.avail_balance"), -1);
                long jU = x8.U((String) mapC.get(".sysmsg.paymsg.balance_version"), -1L);
                o1 o1Var = new o1(p1Var, x8.U((String) mapC.get(".sysmsg.paymsg.time_out"), 7200L), jU, iO2, iO, mapC);
                Pattern pattern = r1.f200865a;
                rg0.j1.i();
                rg0.j1.n().f345592b.g(new z9(new i1(new String[]{"wallet_balance_version", "wallet_balance_last_update_time", "wallet_balance"}, o1Var), null));
            } else {
                z16 = false;
                if (iO == 43) {
                    a1 a1VarB = a1.b(mapC);
                    if (a1VarB != null) {
                        objArr[0] = a1VarB;
                    }
                    a1.c(strG);
                }
            }
        }
        if (z16) {
            return;
        }
        x3.h(new n1(iO, mapC, objArr));
    }

    @Override // nt0.ac
    public void U0(r0 r0Var) {
    }
}
