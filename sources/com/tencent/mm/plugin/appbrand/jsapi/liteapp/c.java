package com.tencent.mm.plugin.appbrand.jsapi.liteapp;

import android.content.Context;
import android.view.View;
import bv4.n0;
import com.tencent.liteapp.storage.LiteAppOpenScene;
import com.tencent.liteapp.storage.LiteAppReferrerInfo;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.liteapp.ui.WxaLiteAppBaseView;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.mm.plugin.appbrand.jsapi.coverview.CoverViewContainer;
import com.tencent.mm.plugin.appbrand.jsapi.t;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.plugin.lite.ui.WxaHalfScreenLiteAppView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import i40.d0;
import i40.g0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class c extends c41.d {
    public static final int CTRL_INDEX = 1332;
    public static final String NAME = "insertLiteAppView";

    @Override // c41.d, com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject data, int i16) throws JSONException {
        kotlin.jvm.internal.o.g(data, "data");
        m2.j("MicroMsg.JsApiInsertLiteAppView", "invoke", null);
        B(lVar, data, i16, lVar.getF139120e());
    }

    @Override // c41.i
    public int H(JSONObject data) {
        kotlin.jvm.internal.o.g(data, "data");
        return data.optInt("viewId");
    }

    @Override // c41.d
    public View K(t component, JSONObject data) {
        boolean z16;
        boolean zOptBoolean;
        boolean zOptBoolean2;
        boolean zOptBoolean3;
        boolean zOptBoolean4;
        boolean zOptBoolean5;
        View viewTa;
        kotlin.jvm.internal.o.g(component, "component");
        kotlin.jvm.internal.o.g(data, "data");
        m2.j("MicroMsg.JsApiInsertLiteAppView", "inflateView", null);
        Context f139119d = component.getF139119d();
        JSONObject jSONObjectOptJSONObject = data.optJSONObject("params");
        double dOptDouble = 0.75d;
        boolean z17 = true;
        if (jSONObjectOptJSONObject != null) {
            zOptBoolean = jSONObjectOptJSONObject.optBoolean("isHalfScreen");
            boolean zOptBoolean6 = jSONObjectOptJSONObject.optBoolean("enablePullDown", true);
            zOptBoolean4 = jSONObjectOptJSONObject.optBoolean("enablePullUp", true);
            zOptBoolean2 = jSONObjectOptJSONObject.optBoolean("enableFullscreenPullDown", false);
            dOptDouble = jSONObjectOptJSONObject.optDouble("halfScreenHeightPercent", 0.75d);
            zOptBoolean5 = jSONObjectOptJSONObject.optBoolean("withMask", true);
            zOptBoolean3 = jSONObjectOptJSONObject.optBoolean("autoRotate", false);
            z16 = jSONObjectOptJSONObject.optString("enterType", "").equals(FlattProperty.PROC_PUSH);
            z17 = zOptBoolean6;
        } else {
            z16 = false;
            zOptBoolean = false;
            zOptBoolean2 = false;
            zOptBoolean3 = false;
            zOptBoolean4 = true;
            zOptBoolean5 = true;
        }
        g0 g0Var = (g0) n0.c(g0.class);
        Context f139119d2 = component.getF139119d();
        com.tencent.mm.feature.lite.i iVar = (com.tencent.mm.feature.lite.i) g0Var;
        iVar.getClass();
        if (zOptBoolean) {
            WxaHalfScreenLiteAppView wxaHalfScreenLiteAppView = new WxaHalfScreenLiteAppView(f139119d2);
            wxaHalfScreenLiteAppView.setHeightPercent(dOptDouble);
            wxaHalfScreenLiteAppView.setEnablePullDown(z17);
            wxaHalfScreenLiteAppView.setEnablePullUp(zOptBoolean4);
            wxaHalfScreenLiteAppView.setEnableFullscreenPullDown(zOptBoolean2);
            wxaHalfScreenLiteAppView.setWithMask(zOptBoolean5);
            wxaHalfScreenLiteAppView.setAutoRotate(zOptBoolean3);
            wxaHalfScreenLiteAppView.setLandscape(false);
            wxaHalfScreenLiteAppView.setFullscreenEnter(z16);
            viewTa = wxaHalfScreenLiteAppView;
        } else {
            viewTa = iVar.Ta(f139119d2, false, false, null);
        }
        return new CoverViewContainer(f139119d, viewTa);
    }

    @Override // c41.d
    public void N(t component, int i16, View view, JSONObject data) throws JSONException {
        boolean zOptBoolean;
        kotlin.jvm.internal.o.g(component, "component");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(data, "data");
        m2.j("MicroMsg.JsApiInsertLiteAppView", "onInsertView", null);
        String strOptString = data.optString("appId");
        String strOptString2 = data.optString(WxaLiteAppInfo.KEY_PAGE);
        String strOptString3 = data.optString("query");
        JSONObject jSONObjectOptJSONObject = data.optJSONObject("params");
        JSONObject jSONObject = new JSONObject();
        if (jSONObjectOptJSONObject != null) {
            jSONObject.put("params", jSONObjectOptJSONObject);
            zOptBoolean = jSONObjectOptJSONObject.optBoolean("isTransparent");
        } else {
            zOptBoolean = false;
        }
        WxaLiteAppBaseView wxaLiteAppBaseView = (WxaLiteAppBaseView) ((CoverViewContainer) view).d(WxaLiteAppBaseView.class);
        d0 d0Var = new d0();
        d0Var.f266620a = strOptString;
        d0Var.f266621b = strOptString2;
        d0Var.f266622c = strOptString3;
        d0Var.f266643x = jSONObject;
        d0Var.f266623d = Boolean.valueOf(zOptBoolean);
        LiteAppReferrerInfo liteAppReferrerInfo = new LiteAppReferrerInfo();
        liteAppReferrerInfo.scene = LiteAppOpenScene.WAAPP;
        d0Var.f266644y = liteAppReferrerInfo;
        if (wxaLiteAppBaseView != null) {
            g0 g0Var = (g0) n0.c(g0.class);
            b bVar = new b(component);
            com.tencent.mm.feature.lite.i iVar = (com.tencent.mm.feature.lite.i) g0Var;
            iVar.getClass();
            if (x8.K0(d0Var.f266620a)) {
                bVar.fail();
            } else {
                LiteAppCenter.OpenExtraData openExtraData = new LiteAppCenter.OpenExtraData();
                iVar.pe(wxaLiteAppBaseView, iVar.Ra(d0Var, openExtraData), d0Var.f266636q, d0Var.f266637r, openExtraData, bVar);
            }
        }
    }
}
