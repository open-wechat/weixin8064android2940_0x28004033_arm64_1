package com.tencent.mm.plugin.appbrand.jsapi.backgroundfetch;

import bv4.n0;
import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.plugin.appbrand.backgroundfetch.t1;
import com.tencent.mm.sdk.platformtools.x8;
import h21.q3;

@ve0.a
/* loaded from: classes.dex */
class f implements com.tencent.mm.ipcinvoker.i<JsApiSetBackgroundFetchToken$SetBackgroundFetchTokenParcel, IPCBoolean> {
    private f() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, r rVar) {
        String str;
        JsApiSetBackgroundFetchToken$SetBackgroundFetchTokenParcel jsApiSetBackgroundFetchToken$SetBackgroundFetchTokenParcel = (JsApiSetBackgroundFetchToken$SetBackgroundFetchTokenParcel) obj;
        if (jsApiSetBackgroundFetchToken$SetBackgroundFetchTokenParcel != null) {
            String str2 = jsApiSetBackgroundFetchToken$SetBackgroundFetchTokenParcel.f75371d;
            if (!x8.K0(str2) && (str = jsApiSetBackgroundFetchToken$SetBackgroundFetchTokenParcel.f75372e) != null) {
                String strE = q3.e(str2);
                if (!x8.K0(strE) && n0.c(t1.class) != null) {
                    ((t1) n0.c(t1.class)).x2(strE, str);
                    rVar.a(new IPCBoolean(true));
                    return;
                }
            }
        }
        rVar.a(new IPCBoolean(false));
    }
}
