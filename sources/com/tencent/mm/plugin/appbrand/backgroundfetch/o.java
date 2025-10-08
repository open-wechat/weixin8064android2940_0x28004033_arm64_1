package com.tencent.mm.plugin.appbrand.backgroundfetch;

import com.tencent.mm.ipcinvoker.type.IPCLong;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
class o implements com.tencent.mm.ipcinvoker.k0 {
    private o() {
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        AppBrandBackgroundFetchDataStorageIPC$WxappIdentity appBrandBackgroundFetchDataStorageIPC$WxappIdentity = (AppBrandBackgroundFetchDataStorageIPC$WxappIdentity) obj;
        if (appBrandBackgroundFetchDataStorageIPC$WxappIdentity != null) {
            String str = appBrandBackgroundFetchDataStorageIPC$WxappIdentity.f72368d;
            if (!x8.K0(str)) {
                try {
                    return new IPCLong(((s1) bv4.n0.c(s1.class)).T3(str, appBrandBackgroundFetchDataStorageIPC$WxappIdentity.f72369e));
                } catch (Exception e16) {
                    m2.e("MicroMsg.AppBrand.AppBrandBackgroundFetchDataStorageIPC", "GetUpdateTimeCall fail", e16);
                    return new IPCLong(0L);
                }
            }
        }
        m2.s("MicroMsg.AppBrand.AppBrandBackgroundFetchDataStorageIPC", "GetUpdateTimeCall:data or username is null", null);
        return new IPCLong(0L);
    }
}
