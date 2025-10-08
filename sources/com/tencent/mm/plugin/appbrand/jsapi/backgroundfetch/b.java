package com.tencent.mm.plugin.appbrand.jsapi.backgroundfetch;

import bv4.n0;
import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.appbrand.backgroundfetch.AppBrandBackgroundFetchDataTokenParcel;
import com.tencent.mm.plugin.appbrand.backgroundfetch.t1;
import com.tencent.mm.sdk.platformtools.x8;
import h21.q3;

@ve0.a
/* loaded from: classes.dex */
class b implements com.tencent.mm.ipcinvoker.i<IPCString, IPCString> {
    private b() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, r rVar) {
        AppBrandBackgroundFetchDataTokenParcel appBrandBackgroundFetchDataTokenParcel;
        IPCString iPCString = (IPCString) obj;
        if (iPCString != null && !x8.K0(iPCString.f64406d)) {
            String strE = q3.e(iPCString.f64406d);
            if (!x8.K0(strE) && n0.c(t1.class) != null && (appBrandBackgroundFetchDataTokenParcel = ((t1) n0.c(t1.class)).get(strE)) != null && !x8.K0(appBrandBackgroundFetchDataTokenParcel.f72379e)) {
                rVar.a(new IPCString(appBrandBackgroundFetchDataTokenParcel.f72379e));
                return;
            }
        }
        rVar.a(new IPCString());
    }
}
