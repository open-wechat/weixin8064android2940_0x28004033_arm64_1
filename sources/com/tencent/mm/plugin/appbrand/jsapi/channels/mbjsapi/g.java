package com.tencent.mm.plugin.appbrand.jsapi.channels.mbjsapi;

import com.tencent.mm.plugin.appbrand.jsapi.channels.u;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class g extends u {
    @Override // com.tencent.mm.plugin.appbrand.jsapi.channels.r, com.tencent.mm.plugin.appbrand.jsapi.channels.o
    public String E() {
        return "autoOpenFinderLive";
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.channels.r, com.tencent.mm.plugin.appbrand.jsapi.channels.o
    public boolean J(JSONObject extInfoJsonObj, JSONObject jSONObject) throws JSONException {
        o.g(extInfoJsonObj, "extInfoJsonObj");
        extInfoJsonObj.put("feedID", extInfoJsonObj.optString("feedId"));
        extInfoJsonObj.put("nonceID", extInfoJsonObj.optString("nonceId"));
        extInfoJsonObj.put("showRecommend", extInfoJsonObj.optBoolean("showRecommend", true));
        return true;
    }
}
