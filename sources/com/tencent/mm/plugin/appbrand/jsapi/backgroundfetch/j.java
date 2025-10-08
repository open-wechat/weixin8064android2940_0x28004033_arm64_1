package com.tencent.mm.plugin.appbrand.jsapi.backgroundfetch;

import bv4.n0;
import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.appbrand.backgroundfetch.AppBrandBackgroundFetchDataTokenParcel;
import com.tencent.mm.plugin.appbrand.backgroundfetch.t1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import zc1.k0;

@ve0.a
/* loaded from: classes6.dex */
class j implements com.tencent.mm.ipcinvoker.i<JsApiTriggerBackgroundFetch$TriggerBackgroundFetchParcel, IPCString> {
    private j() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, r rVar) {
        String str;
        AppBrandBackgroundFetchDataTokenParcel appBrandBackgroundFetchDataTokenParcel;
        JsApiTriggerBackgroundFetch$TriggerBackgroundFetchParcel jsApiTriggerBackgroundFetch$TriggerBackgroundFetchParcel = (JsApiTriggerBackgroundFetch$TriggerBackgroundFetchParcel) obj;
        String str2 = jsApiTriggerBackgroundFetch$TriggerBackgroundFetchParcel.f75374e;
        String str3 = jsApiTriggerBackgroundFetch$TriggerBackgroundFetchParcel.f75373d;
        m2.j("MicroMsg.AppBrand.AppBrandBackgroundFetchDataHandler", "forcePeriodFetchData, userName:%s, appId:%s", str2, str3);
        if (!w4.y(a3.f181960a)) {
            m2.s("MicroMsg.AppBrand.AppBrandBackgroundFetchDataHandler", "forcePeriodFetchData, not wifi network", null);
            str = "fail:not wifi network";
        } else if (n0.c(t1.class) == null || !((appBrandBackgroundFetchDataTokenParcel = ((t1) n0.c(t1.class)).get(str2)) == null || x8.K0(appBrandBackgroundFetchDataTokenParcel.f72379e))) {
            k0.a().postToWorker(new com.tencent.mm.plugin.appbrand.backgroundfetch.c(str2, str3));
            str = "ok";
        } else {
            m2.s("MicroMsg.AppBrand.AppBrandBackgroundFetchDataHandler", "forcePeriodFetchData, app(%s) token is empty", str2);
            str = "fail:token not set";
        }
        if (rVar != null) {
            rVar.a(new IPCString(str));
        }
    }
}
