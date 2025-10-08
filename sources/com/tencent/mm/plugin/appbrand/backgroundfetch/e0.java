package com.tencent.mm.plugin.appbrand.backgroundfetch;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes.dex */
class e0 implements com.tencent.mm.ipcinvoker.k0 {
    private e0() {
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        AppBrandBackgroundFetchDataTokenStorageIPC$WxappParams appBrandBackgroundFetchDataTokenStorageIPC$WxappParams = (AppBrandBackgroundFetchDataTokenStorageIPC$WxappParams) obj;
        if (appBrandBackgroundFetchDataTokenStorageIPC$WxappParams != null) {
            String str = appBrandBackgroundFetchDataTokenStorageIPC$WxappParams.f72380d;
            if (!x8.K0(str)) {
                try {
                    return new IPCBoolean(((t1) bv4.n0.c(t1.class)).x2(str, appBrandBackgroundFetchDataTokenStorageIPC$WxappParams.f72381e));
                } catch (Exception e16) {
                    m2.e("MicroMsg.AppBrand.AppBrandBackgroundFetchDataTokenStorageIPC", "SetCall fail", e16);
                    return new IPCBoolean(false);
                }
            }
        }
        m2.s("MicroMsg.AppBrand.AppBrandBackgroundFetchDataTokenStorageIPC", "SetCall:data or username is null", null);
        return new IPCBoolean(false);
    }
}
