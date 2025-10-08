package com.tencent.mm.plugin.appbrand.jsapi;

import com.tencent.mm.ipcinvoker.type.IPCString;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class nb extends f {
    private static final int CTRL_INDEX = 1088;
    private static final String NAME = "recordOperateUserDataInWa";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        String string;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiRecordOperateUserDataInWa", "invoke data " + jSONObject, null);
        if (jSONObject != null && (string = jSONObject.getString("datalist")) != null) {
            df0.a.c(new IPCString(string), mb.f76785d, null, 4, null);
        }
        if (lVar != null) {
            lVar.a(i16, o("ok"));
        }
    }
}
