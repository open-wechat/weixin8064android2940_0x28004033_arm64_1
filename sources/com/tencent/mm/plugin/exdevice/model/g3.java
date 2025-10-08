package com.tencent.mm.plugin.exdevice.model;

import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;

/* loaded from: classes10.dex */
public class g3 extends com.tencent.mm.network.r0 {
    public g3(l3 l3Var) {
    }

    @Override // com.tencent.mm.network.s0
    public void onNetworkChange(int i16) {
        sm3.l lVar = (sm3.l) ((mm3.e) bv4.n0.c(mm3.e.class));
        lVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Rtos.RtosServiceImpl", "onNetworkChange state " + i16, null);
        if (x8.K0(lVar.f357508f) || x8.K0(lVar.f357507e)) {
            return;
        }
        int i17 = lVar.f357509g.f338139d;
        if (i17 == 1 || i17 == 10) {
            com.tencent.mm.ipcinvoker.d0.f(z9.f182653e, new IPCVoid(), om3.x.class);
        }
    }
}
