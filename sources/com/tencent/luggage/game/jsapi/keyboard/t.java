package com.tencent.luggage.game.jsapi.keyboard;

import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.x3;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class t extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 463;
    private static final String NAME = "updateKeyboard";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        x3.h(new s(this, (t8) lVar, jSONObject.optString("value"), i16));
    }
}
