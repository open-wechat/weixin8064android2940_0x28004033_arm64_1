package com.tencent.mm.console;

import nt0.y9;

/* loaded from: classes6.dex */
public class f0 implements y9 {
    @Override // nt0.y9
    public void a(com.tencent.mm.network.s sVar) {
        if (sVar == null) {
            return;
        }
        String[] strArrS0 = sVar.S0(true);
        for (int i16 = 0; i16 < strArrS0.length; i16++) {
            String str = strArrS0[i16];
            cx0.d.a(strArrS0[i16]).toString();
        }
        String[] strArrS02 = sVar.S0(false);
        for (int i17 = 0; i17 < strArrS02.length; i17++) {
            String str2 = strArrS02[i17];
            cx0.d.a(strArrS02[i17]).toString();
        }
    }
}
