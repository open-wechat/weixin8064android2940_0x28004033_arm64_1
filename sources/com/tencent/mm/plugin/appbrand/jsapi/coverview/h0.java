package com.tencent.mm.plugin.appbrand.jsapi.coverview;

import android.view.View;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class h0 extends c41.f {
    private static final int CTRL_INDEX = 811;
    public static final String NAME = "removeImagePreviewer";

    @Override // c41.i
    public int H(JSONObject jSONObject) {
        return jSONObject.getInt("viewId");
    }

    @Override // c41.f
    public boolean J(com.tencent.mm.plugin.appbrand.jsapi.t tVar, int i16, View view, JSONObject jSONObject) {
        tVar.getCustomViewContainer().a(i16);
        return true;
    }
}
