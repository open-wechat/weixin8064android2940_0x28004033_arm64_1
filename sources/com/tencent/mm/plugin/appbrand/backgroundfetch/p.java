package com.tencent.mm.plugin.appbrand.backgroundfetch;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
class p implements com.tencent.mm.ipcinvoker.k0 {
    private p() {
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        AppBrandBackgroundFetchDataStorageIPC$WxappParams appBrandBackgroundFetchDataStorageIPC$WxappParams = (AppBrandBackgroundFetchDataStorageIPC$WxappParams) obj;
        if (appBrandBackgroundFetchDataStorageIPC$WxappParams == null || x8.K0(appBrandBackgroundFetchDataStorageIPC$WxappParams.f72370d)) {
            m2.s("MicroMsg.AppBrand.AppBrandBackgroundFetchDataStorageIPC", "SetCall:data or username is null", null);
            return new IPCBoolean(false);
        }
        try {
            return new IPCBoolean(((s1) bv4.n0.c(s1.class)).g3(appBrandBackgroundFetchDataStorageIPC$WxappParams.f72370d, appBrandBackgroundFetchDataStorageIPC$WxappParams.f72371e, appBrandBackgroundFetchDataStorageIPC$WxappParams.f72372f, appBrandBackgroundFetchDataStorageIPC$WxappParams.f72373g, appBrandBackgroundFetchDataStorageIPC$WxappParams.f72374h, appBrandBackgroundFetchDataStorageIPC$WxappParams.f72375i, appBrandBackgroundFetchDataStorageIPC$WxappParams.f72376m, appBrandBackgroundFetchDataStorageIPC$WxappParams.f72377n));
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrand.AppBrandBackgroundFetchDataStorageIPC", "SetCall fail", e16);
            return new IPCBoolean(false);
        }
    }
}
