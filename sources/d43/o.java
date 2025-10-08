package d43;

import bv4.n0;
import com.tencent.mm.plugin.wallet_core.utils.y1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.wallet_core.ui.r1;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedList;
import rf4.v1;
import wq4.ar3;
import wq4.g86;
import wq4.pu6;
import wq4.q66;
import wq4.r66;
import wq4.v55;

/* loaded from: classes4.dex */
public class o implements a65.a {
    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        m2.j("MicroMsg.QueryWeChatWalletManager", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b), fVar.f66522c);
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            v55 v55Var = (v55) fVar.f66523d;
            r66 r66Var = v55Var.f412279d;
            if (r66Var != null) {
                Iterator it = r66Var.f408800e.iterator();
                while (it.hasNext()) {
                    Iterator it5 = ((ar3) it.next()).f395042e.iterator();
                    while (it5.hasNext()) {
                        q66 q66Var = (q66) it5.next();
                        boolean zEquals = q66Var.f408074i.equals("balance_cell");
                        LinkedList linkedList = q66Var.f408071f;
                        if (zEquals) {
                            if (linkedList != null && linkedList.size() > 0) {
                                String string = y1.e(a3.f181960a, (g86) linkedList.get(0), null).toString();
                                if (!x8.K0(string) && string.length() > 1) {
                                    ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) n0.c(qm4.f.class))).aa().j(y2.USERINFO_NEW_BALANCE_LONG_SYNC, Long.valueOf(r1.l0(string.substring(1), "100")));
                                }
                            }
                        } else if (q66Var.f408074i.equals("lqt_cell") && linkedList != null && linkedList.size() > 0) {
                            String string2 = y1.e(a3.f181960a, (g86) linkedList.get(0), null).toString();
                            if (!x8.K0(string2) && string2.length() > 1) {
                                ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) n0.c(qm4.f.class))).aa().j(y2.USERINFO_NEW_LQT_LONG_SYNC, Long.valueOf(r1.l0(string2.substring(1), "100")));
                            }
                        }
                    }
                }
            }
            try {
                ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) n0.c(qm4.f.class))).aa().j(y2.USERINFO_WALLET_RESP_CACHE_STRING_SYNC, new String(v55Var.toByteArray(), wm5.a.f393986a));
            } catch (IOException e16) {
                m2.n("MicroMsg.QueryWeChatWalletManager", e16, "", new Object[0]);
            }
            pu6 pu6Var = v55Var.f412281f;
            if (pu6Var != null) {
                m2.j("MicroMsg.QueryWeChatWalletManager", "wallet balance: %s", Long.valueOf(pu6Var.f407661d));
                v1 v1VarR = ((pb0.a3) n0.c(pb0.a3.class)).Ma().r();
                v1VarR.field_wallet_balance = v55Var.f412281f.f407661d;
                ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) n0.c(qm4.f.class))).aa().j(y2.USERINFO_NEW_BALANCE_LONG_SYNC, Long.valueOf(v1VarR.field_wallet_balance));
                ((pb0.a3) n0.c(pb0.a3.class)).Ma().H(v1VarR);
            }
        }
        return (v55) fVar.f66523d;
    }
}
