package com.tencent.mm.plugin.appbrand.jsapi.liteapp;

import android.view.View;
import com.tencent.mm.plugin.appbrand.jsapi.t;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class r extends c41.h {
    public static final int CTRL_INDEX = 1334;
    public static final String NAME = "updateLiteAppView";

    @Override // c41.h, com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject data, int i16) throws JSONException {
        kotlin.jvm.internal.o.g(data, "data");
        m2.j("MicroMsg.JsApiUpdateLiteAppView", "invoke", null);
        B(lVar, data, i16, lVar.getJsRuntime());
    }

    @Override // c41.i
    public int H(JSONObject data) {
        kotlin.jvm.internal.o.g(data, "data");
        return data.getInt("viewId");
    }

    @Override // c41.h
    public boolean K(t tVar, int i16, View view, JSONObject jSONObject) {
        m2.j("MicroMsg.JsApiUpdateLiteAppView", "onUpdateView(viewId : %s, %s)", Integer.valueOf(i16), jSONObject);
        return true;
    }
}
