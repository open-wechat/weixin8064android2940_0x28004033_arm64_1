package com.tencent.mm.plugin.appbrand.jsapi.backgroundfetch;

import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class k extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 685;
    public static final String NAME = "triggerBackgroundFetch";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        c0 c0Var = (c0) lVar;
        AppBrandInitConfigWC appBrandInitConfigWCA0 = c0Var.I0().a0();
        String str = appBrandInitConfigWCA0.f72848d;
        String str2 = appBrandInitConfigWCA0.f28810x;
        if (x8.K0(str) || x8.K0(str2)) {
            c0Var.a(i16, o("fail"));
        } else {
            com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new JsApiTriggerBackgroundFetch$TriggerBackgroundFetchParcel(str, str2), j.class, new h(this, c0Var, i16));
        }
    }
}
