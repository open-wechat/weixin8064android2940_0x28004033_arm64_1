package com.tencent.mm.plugin.appbrand.jsapi.appdownload;

import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class z extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 657;
    public static final String NAME = "cancelDownloadTaskForNative";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        t8 t8Var = (t8) lVar;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("downloadIdArray");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
            new JsApiCancelDownloadTaskForNative$CancelDownloadTask(jSONArrayOptJSONArray, this, t8Var, i16).d();
        } else {
            m2.e("MicroMsg.JsApiCancelDownloadTaskForNative", "doCancelDownloadTask fail, invalid downloadIdArray", null);
            t8Var.a(i16, o("fail"));
        }
    }
}
