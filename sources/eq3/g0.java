package eq3;

import com.tencent.mm.sdk.platformtools.u2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i7;
import com.tencent.mm.storage.o7;
import com.tencent.mm.storage.p3;

/* loaded from: classes7.dex */
public class g0 implements i7 {
    public g0(h0 h0Var) {
    }

    @Override // com.tencent.mm.storage.i7
    public void c(p3 p3Var, o7 o7Var) {
        if (p3Var != null) {
            String strL1 = p3Var.l1();
            u2 u2Var = d3.F2;
            if (strL1 != null && strL1.equalsIgnoreCase("pc_share")) {
                p3Var.e2("");
            }
        }
    }
}
