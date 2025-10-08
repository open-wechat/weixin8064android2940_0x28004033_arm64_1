package mq4;

import com.tencent.mm.autogen.events.WalletQueryHbStatusEvent;
import com.tencent.mm.autogen.events.WalletQueryRemittanceStatusEvent;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import dl.w10;
import java.util.ArrayList;
import java.util.Iterator;
import nt0.w1;

/* loaded from: classes7.dex */
public abstract class w {
    public static boolean a(i8 i8Var) {
        boolean z16;
        rn0.q qVarU;
        if (i8Var.getType() == 419430449) {
            if (i8Var.J0() == 0 && (qVarU = rn0.q.u(i8Var.X1())) != null) {
                rn0.n nVar = (rn0.n) qVarU.x(rn0.n.class);
                if (d3.E4(i8Var.V0()) && !w1.s().equals(nVar.f347372c)) {
                    return false;
                }
                WalletQueryRemittanceStatusEvent walletQueryRemittanceStatusEvent = new WalletQueryRemittanceStatusEvent();
                walletQueryRemittanceStatusEvent.f52312g.f214534a = qVarU.K0;
                walletQueryRemittanceStatusEvent.e();
                int i16 = walletQueryRemittanceStatusEvent.f52313h.f214618a;
                if (i16 <= 0) {
                    i16 = qVarU.H0;
                }
                if (i16 >= 0 && (i16 == 1 || i16 == 21 || i16 == 7 || i16 == 27)) {
                    return true;
                }
            }
        } else if (i8Var.getType() == 436207665 && i8Var.J0() == 0) {
            String strJ = i8Var.j();
            rn0.q qVarU2 = strJ != null ? rn0.q.u(strJ) : null;
            if (qVarU2 != null) {
                if (!"1001".equals(qVarU2.f347461o1) && !d3.E4(i8Var.V0())) {
                    WalletQueryHbStatusEvent walletQueryHbStatusEvent = new WalletQueryHbStatusEvent();
                    if (!x8.K0(qVarU2.f347465p1)) {
                        walletQueryHbStatusEvent.f52310g.f214315a = qVarU2.f347465p1;
                        walletQueryHbStatusEvent.e();
                        w10 w10Var = walletQueryHbStatusEvent.f52311h;
                        int i17 = w10Var.f214438b;
                        if (w10Var.f214439c == 0) {
                            return true;
                        }
                    }
                } else if (d3.E4(i8Var.V0())) {
                    String strS = w1.s();
                    int iO = -1;
                    if (x8.L0(qVarU2.C1)) {
                        z16 = false;
                        if (!z16) {
                        }
                    } else {
                        Iterator it = ((ArrayList) qVarU2.C1).iterator();
                        while (it.hasNext()) {
                            String[] strArrSplit = ((String) it.next()).split(",");
                            if (strArrSplit.length == 3 && strArrSplit[0].equals(strS)) {
                                iO = x8.O(strArrSplit[2], -1);
                                z16 = true;
                                break;
                            }
                        }
                        z16 = false;
                        if (!z16 && iO == 1) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
