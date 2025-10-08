package e43;

import bv4.n0;
import com.tencent.mm.modelbase.j1;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.storage.y2;
import nt0.w1;
import tq4.lf;

/* loaded from: classes4.dex */
public class s implements j1 {
    @Override // com.tencent.mm.modelbase.j1
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        d43.r rVarAa = d43.r.aa();
        rVarAa.getClass();
        if (i17 == 0 && i16 == 0 && !rVarAa.f208131f && w1.J()) {
            rVarAa.f208131f = true;
            boolean z16 = false;
            if ((lf.f366626g & (-256)) == 637534720) {
                rg0.j1.i();
                if (637534720 != ((Integer) rg0.j1.u().d().l(270343, 0)).intValue()) {
                    z16 = true;
                }
            }
            if (z16 && w1.H()) {
                ((w20.e) ((x20.i) n0.c(x20.i.class))).getClass();
                ke0.a.g().r(262156, true);
                rg0.j1.i();
                rg0.j1.u().d().w(270343, 637534720);
                rg0.j1.i();
                rg0.j1.u().d().x(y2.USERINFO_WALLET_ENTRY_REDDOT_PUSH_DATE_LONG_SYNC, Long.valueOf(System.currentTimeMillis()));
            }
        }
    }
}
