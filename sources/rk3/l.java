package rk3;

import android.util.Base64;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import java.util.Iterator;
import nt0.g9;
import wq4.if4;
import wq4.lf4;

/* loaded from: classes9.dex */
public class l implements Runnable {
    public l(p pVar) {
    }

    @Override // java.lang.Runnable
    public void run() {
        lf4 lf4Var = com.tencent.mm.plugin.remittance.model.h.f147537b.f147538a;
        try {
            String str = (String) ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) n0.c(qm4.f.class))).aa().i(y2.USERINFO_WALLET_REMITTANCE_MSGCHECKTASKINFO_STRING_SYNC, null);
            if (!x8.K0(str)) {
                lf4Var.parseFrom(Base64.decode(str, 0));
            }
            Iterator it = lf4Var.f404022d.iterator();
            while (it.hasNext()) {
                if4 if4Var = (if4) it.next();
                int iP = (int) ((if4Var.f401537d - g9.p()) / 1000);
                if (iP < 0) {
                    iP = 0;
                }
                new com.tencent.mm.plugin.remittance.model.g(iP, if4Var).a();
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.MsgCheckTaskMgr", e16, "", new Object[0]);
            lf4Var.f404022d.clear();
        }
    }
}
