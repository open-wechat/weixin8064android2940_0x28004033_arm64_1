package fq3;

import bv4.n0;
import com.tencent.mm.modelbase.p0;
import com.tencent.mm.modelbase.r0;
import com.tencent.mm.sdk.platformtools.m2;
import nt0.ac;
import yy0.j1;

/* loaded from: classes9.dex */
public class v implements ac {
    @Override // nt0.ac
    public void D0(p0 p0Var) {
        String strG = j1.g(p0Var.f66635a.f395287h);
        if (strG == null || strG.length() == 0) {
            m2.e("ShakeCardEntranceMsgListener", "onReceiveMsg, ShakeCardEntranceMsg msgContent is null", null);
        } else {
            ((eq3.h0) n0.c(eq3.h0.class)).f223136i.post(new u(this, strG, p0Var));
        }
    }

    @Override // nt0.ac
    public void U0(r0 r0Var) {
    }
}
