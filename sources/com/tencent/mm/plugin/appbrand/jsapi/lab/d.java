package com.tencent.mm.plugin.appbrand.jsapi.lab;

import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class d extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 557;
    public static final String NAME = "getLabInfo";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        if (jSONObject == null) {
            m2.e("MicroMsg.JsApiGetLabInfo", "fail:data is null", null);
            lVar.a(i16, o("fail:invalid data"));
            return;
        }
        String strOptString = jSONObject.optString("labId");
        if (!x8.K0(strOptString)) {
            com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new IPCString(strOptString), c.class, new a(this, lVar, i16));
        } else {
            m2.e("MicroMsg.JsApiGetLabInfo", "fail:labId is null", null);
            lVar.a(i16, o("fail:invalid data"));
        }
    }
}
