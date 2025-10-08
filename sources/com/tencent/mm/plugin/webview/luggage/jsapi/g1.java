package com.tencent.mm.plugin.webview.luggage.jsapi;

import com.tencent.mm.ipcinvoker.type.IPCInteger;

/* loaded from: classes.dex */
class g1 implements com.tencent.mm.ipcinvoker.k0 {
    private g1() {
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        int i16 = 0;
        int iDa = bv4.n0.c(c63.f.class) != null ? ((d63.n) ((c63.f) bv4.n0.c(c63.f.class))).da(16) : 0;
        if (iDa != 0) {
            i16 = 1;
            if (iDa != 1) {
                i16 = 2;
            }
        }
        IPCInteger iPCInteger = new IPCInteger();
        iPCInteger.f64404d = i16;
        return iPCInteger;
    }
}
