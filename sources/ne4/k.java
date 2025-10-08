package ne4;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.t2;
import com.tencent.mm.storage.y2;
import cs.u0;
import ds.s0;
import ht4.y0;
import me4.f1;
import rg0.j1;

/* loaded from: classes7.dex */
public class k implements t2 {
    @Override // com.tencent.mm.storage.t2
    public void g(int i16, y0 y0Var, Object obj) {
        f1 f1VarAa = f1.aa();
        f1VarAa.getClass();
        if (x8.o1(obj, 0) == 339975) {
            j1.i();
            int iIntValue = ((Integer) j1.u().d().l(339975, 0)).intValue();
            if (iIntValue != f1VarAa.f304516d) {
                ((u0) ((s0) n0.c(s0.class))).aa();
                f1VarAa.f304516d = iIntValue;
                return;
            }
            return;
        }
        y2 y2Var = y2.USERINFO_WALLET_REGION_TYPE_INT_SYNC;
        if (y2Var.equals(obj)) {
            j1.i();
            int iIntValue2 = ((Integer) j1.u().d().m(y2Var, 0)).intValue();
            if (iIntValue2 != f1VarAa.f304517e) {
                ((u0) ((s0) n0.c(s0.class))).aa();
                f1VarAa.f304517e = iIntValue2;
            }
        }
    }
}
