package com.tencent.mm.plugin.appbrand.appusage;

import com.tencent.mm.ipcinvoker.type.IPCInteger;

/* loaded from: classes6.dex */
final class k1 implements com.tencent.mm.ipcinvoker.k0 {
    private k1() {
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        try {
            return new IPCInteger(((a6) bv4.n0.c(a6.class)).getCount());
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrandLocalUsageStorageIPCImpl", e16, "ipc getCount", new Object[0]);
            return new IPCInteger(0);
        }
    }
}
