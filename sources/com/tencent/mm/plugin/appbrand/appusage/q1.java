package com.tencent.mm.plugin.appbrand.appusage;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;

/* loaded from: classes8.dex */
final class q1 implements com.tencent.mm.ipcinvoker.k0 {
    private q1() {
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        AppIdentity appIdentity = (AppIdentity) obj;
        try {
            return new IPCBoolean(((a6) bv4.n0.c(a6.class)).p0(appIdentity.f71952d, appIdentity.f71953e));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrandLocalUsageStorageIPCImpl", e16, "ipc removeUsage", new Object[0]);
            return new IPCBoolean(false);
        }
    }
}
