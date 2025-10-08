package com.tencent.mm.plugin.appbrand.jsapi.finder;

import com.tencent.mm.plugin.appbrand.t8;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class p extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = -2;
    public static final String NAME = "getFinderAccount";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        new JsApiGetFinderAccount$GetFinderAccountTask((t8) lVar, i16).d();
    }
}
