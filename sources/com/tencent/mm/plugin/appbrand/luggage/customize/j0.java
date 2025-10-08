package com.tencent.mm.plugin.appbrand.luggage.customize;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;

/* loaded from: classes.dex */
final class j0 implements com.tencent.mm.ipcinvoker.k0 {
    private j0() {
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        try {
            m2.j("MicroMsg.WxaMapViewFactoryWC", "ipc IsOverseaUserTask", null);
            boolean zEqualsIgnoreCase = "CN".equalsIgnoreCase((String) j1.u().d().l(274436, null));
            boolean z16 = true;
            m2.j("MicroMsg.WxaMapViewFactoryWC", "chinaReg:%b", Boolean.valueOf(zEqualsIgnoreCase));
            if (zEqualsIgnoreCase) {
                z16 = false;
            }
            return new IPCBoolean(z16);
        } catch (Exception e16) {
            m2.n("MicroMsg.WxaMapViewFactoryWC", e16, "ipc IsOverseaUserTask task", new Object[0]);
            return new IPCBoolean(false);
        }
    }
}
