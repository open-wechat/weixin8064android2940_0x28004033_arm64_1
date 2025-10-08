package com.tencent.mm.plugin.appbrand.backgroundfetch;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
class m implements com.tencent.mm.ipcinvoker.k0 {
    private m() {
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        AppBrandBackgroundFetchDataStorageIPC$WxappIdentity appBrandBackgroundFetchDataStorageIPC$WxappIdentity = (AppBrandBackgroundFetchDataStorageIPC$WxappIdentity) obj;
        if (appBrandBackgroundFetchDataStorageIPC$WxappIdentity != null) {
            String str = appBrandBackgroundFetchDataStorageIPC$WxappIdentity.f72368d;
            if (!x8.K0(str)) {
                try {
                    return new IPCBoolean(((s1) bv4.n0.c(s1.class)).S5(str, appBrandBackgroundFetchDataStorageIPC$WxappIdentity.f72369e));
                } catch (Exception e16) {
                    m2.e("MicroMsg.AppBrand.AppBrandBackgroundFetchDataStorageIPC", "DeleteCall fail", e16);
                    return new IPCBoolean(false);
                }
            }
        }
        m2.s("MicroMsg.AppBrand.AppBrandBackgroundFetchDataStorageIPC", "DeleteCall:data or username is null", null);
        return new IPCBoolean(false);
    }
}
