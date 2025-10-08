package com.tencent.mm.plugin.appbrand.jsapi.file;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class r2 extends e3 {
    @Override // com.tencent.mm.plugin.appbrand.jsapi.file.e3, com.tencent.mm.plugin.appbrand.jsapi.file.l
    public v b(com.tencent.mm.plugin.appbrand.jsapi.l lVar, String str, JSONObject jSONObject) throws JSONException {
        try {
            jSONObject.put("append", true);
            return super.b(lVar, str, jSONObject);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.UnitAppendFile", "call with path(%s), put append fail ex = %s", str, e16);
            return new v("fail ERR_OP_FAIL", new Object[0]);
        }
    }
}
