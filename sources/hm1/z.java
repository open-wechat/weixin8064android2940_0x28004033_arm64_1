package hm1;

import com.tencent.mm.modelbase.p0;
import com.tencent.mm.modelbase.r0;
import com.tencent.mm.sdk.platformtools.m2;
import gm1.t0;
import nt0.ac;
import yy0.j1;

/* loaded from: classes8.dex */
public class z implements ac {
    @Override // nt0.ac
    public void D0(p0 p0Var) {
        String strG = j1.g(p0Var.f66635a.f395287h);
        if (strG == null || strG.length() == 0) {
            m2.e("MicroMsg.SubCoreCard.notifyShareCardListener", "onReceiveMsg, msgContent is null", null);
        } else {
            t0.Ma().f254531y.post(new y(this, strG, p0Var));
        }
    }

    @Override // nt0.ac
    public void U0(r0 r0Var) {
    }
}
