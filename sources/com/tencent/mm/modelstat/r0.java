package com.tencent.mm.modelstat;

import rg0.j1;

/* loaded from: classes10.dex */
public class r0 extends com.tencent.mm.network.r0 {
    public r0(w0 w0Var) {
    }

    @Override // com.tencent.mm.network.s0
    public void onNetworkChange(int i16) {
        if (i16 == 4 || i16 == 6) {
            j1.e().k(new q0(this), 3000L);
        }
    }
}
