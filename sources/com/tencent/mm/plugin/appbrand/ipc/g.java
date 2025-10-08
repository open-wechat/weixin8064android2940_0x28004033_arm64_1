package com.tencent.mm.plugin.appbrand.ipc;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public enum g implements com.tencent.mm.ipcinvoker.t0 {
    INSTANCE;

    @Override // com.tencent.mm.ipcinvoker.t0
    public void h() {
        m2.j("MicroMsg.AppBrandMainProcessService", "onDisconnect: [%s] disconnected, reconnect immediately", a3.f181961b);
        f.a();
    }
}
