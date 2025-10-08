package com.tencent.mm.plugin.appbrand.keylogger;

import com.tencent.mm.ipcinvoker.k0;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;

/* loaded from: classes.dex */
final class e0 implements k0 {
    private e0() {
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        if (j1.a()) {
            return new IPCString(j1.u().h());
        }
        m2.s("MicroMsg.DefaultKeyStepLogger", "IPCGetAccPath not accHasReady", null);
        return new IPCString(null);
    }
}
