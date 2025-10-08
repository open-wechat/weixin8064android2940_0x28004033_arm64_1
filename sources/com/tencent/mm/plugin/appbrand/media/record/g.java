package com.tencent.mm.plugin.appbrand.media.record;

import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;

/* loaded from: classes10.dex */
final class g implements com.tencent.mm.ipcinvoker.k0 {
    private g() {
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        try {
            m2.j("MicroMsg.Record.AppBrandRecordClientService", "ipc updateDeviceInfo", null);
            return new IPCString(j1.u().j().q0(77825));
        } catch (Exception e16) {
            m2.n("MicroMsg.Record.AppBrandRecordClientService", e16, "ipc updateDeviceInfo task", new Object[0]);
            return new IPCString("");
        }
    }
}
