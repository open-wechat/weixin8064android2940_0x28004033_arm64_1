package com.tencent.mm.plugin.game.luggage.jsapi;

import android.os.Bundle;
import org.json.JSONException;
import org.json.JSONObject;

@ve0.a
/* loaded from: classes.dex */
class n4 implements com.tencent.mm.ipcinvoker.j {
    private n4() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        Bundle bundle = (Bundle) obj;
        Long lValueOf = Long.valueOf(bundle.getLong("appUuid"));
        Long lValueOf2 = Long.valueOf(bundle.getLong("pageId"));
        String string = bundle.getString("data");
        try {
            ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).xd(lValueOf.longValue(), lValueOf2.longValue(), "app.postmessage", new JSONObject(string));
            rVar.a(null);
        } catch (JSONException unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiSendMessageToLiteApp", "json exception %s", string);
        }
    }
}
