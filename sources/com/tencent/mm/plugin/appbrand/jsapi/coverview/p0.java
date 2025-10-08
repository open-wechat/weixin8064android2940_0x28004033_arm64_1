package com.tencent.mm.plugin.appbrand.jsapi.coverview;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class p0 extends c41.h {
    private static final int CTRL_INDEX = 254;
    public static final String NAME = "updateTextView";

    @Override // c41.i
    public int H(JSONObject jSONObject) {
        return jSONObject.getInt("viewId");
    }

    @Override // c41.h
    public boolean K(com.tencent.mm.plugin.appbrand.jsapi.t tVar, int i16, View view, JSONObject jSONObject) throws JSONException {
        if (!(view instanceof CoverViewContainer)) {
            m2.s("MicroMsg.JsApiUpdateTextView", "the view(%s) is not a instance of CoverViewContainer", Integer.valueOf(i16));
            return false;
        }
        com.tencent.mm.plugin.appbrand.widget.s sVar = (com.tencent.mm.plugin.appbrand.widget.s) ((CoverViewContainer) view).d(com.tencent.mm.plugin.appbrand.widget.s.class);
        if (sVar == null) {
            m2.s("MicroMsg.JsApiUpdateTextView", "the target view(%s) is null", Integer.valueOf(i16));
        }
        w71.j.b(sVar, jSONObject.optJSONObject("label"));
        w71.t.a(view, jSONObject.optJSONObject("style"));
        return true;
    }
}
