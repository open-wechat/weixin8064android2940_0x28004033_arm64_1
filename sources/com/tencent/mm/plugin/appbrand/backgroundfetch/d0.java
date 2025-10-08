package com.tencent.mm.plugin.appbrand.backgroundfetch;

import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes.dex */
class d0 implements com.tencent.mm.ipcinvoker.k0 {
    private d0() {
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        IPCString iPCString = (IPCString) obj;
        if (iPCString == null || x8.K0(iPCString.f64406d)) {
            m2.s("MicroMsg.AppBrand.AppBrandBackgroundFetchDataTokenStorageIPC", "GetCall:data or username is null", null);
            return null;
        }
        try {
            return ((t1) bv4.n0.c(t1.class)).get(iPCString.f64406d);
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrand.AppBrandBackgroundFetchDataTokenStorageIPC", "GetCall fail", e16);
            return null;
        }
    }
}
