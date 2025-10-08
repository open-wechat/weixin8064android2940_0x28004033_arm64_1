package com.tencent.mm.plugin.appbrand.jsapi.liteapp;

import android.view.View;
import com.tencent.liteapp.ui.WxaLiteAppBaseView;
import com.tencent.mm.plugin.appbrand.jsapi.coverview.CoverViewContainer;
import com.tencent.mm.plugin.appbrand.jsapi.t;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class q extends c41.f {
    public static final int CTRL_INDEX = 1333;
    public static final String NAME = "removeLiteAppView";

    @Override // c41.f, com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject data, int i16) throws JSONException {
        kotlin.jvm.internal.o.g(data, "data");
        m2.j("MicroMsg.JsApiRemoveLiteAppView", "invoke", null);
        B(lVar, data, i16, lVar.getF139120e());
    }

    @Override // c41.i
    public int H(JSONObject data) {
        kotlin.jvm.internal.o.g(data, "data");
        return data.getInt("viewId");
    }

    @Override // c41.f
    public boolean J(t tVar, int i16, View view, JSONObject jSONObject) {
        m2.j("MicroMsg.JsApiRemoveLiteAppView", "onRemoveView(viewId : %s, %s)", Integer.valueOf(i16), jSONObject);
        kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.jsapi.coverview.CoverViewContainer");
        WxaLiteAppBaseView wxaLiteAppBaseView = (WxaLiteAppBaseView) ((CoverViewContainer) view).d(WxaLiteAppBaseView.class);
        if (wxaLiteAppBaseView == null) {
            return true;
        }
        wxaLiteAppBaseView.g();
        return true;
    }
}
