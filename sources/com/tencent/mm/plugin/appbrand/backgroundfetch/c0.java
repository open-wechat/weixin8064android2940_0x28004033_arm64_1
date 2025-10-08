package com.tencent.mm.plugin.appbrand.backgroundfetch;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes.dex */
class c0 implements com.tencent.mm.ipcinvoker.k0 {
    private c0() {
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        IPCString iPCString = (IPCString) obj;
        if (iPCString == null || x8.K0(iPCString.f64406d)) {
            m2.s("MicroMsg.AppBrand.AppBrandBackgroundFetchDataTokenStorageIPC", "DeleteCall:data or username is null", null);
            return new IPCBoolean(false);
        }
        try {
            return new IPCBoolean(((t1) bv4.n0.c(t1.class)).e(iPCString.f64406d));
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrand.AppBrandBackgroundFetchDataTokenStorageIPC", "DeleteCall fail", e16);
            return new IPCBoolean(false);
        }
    }
}
