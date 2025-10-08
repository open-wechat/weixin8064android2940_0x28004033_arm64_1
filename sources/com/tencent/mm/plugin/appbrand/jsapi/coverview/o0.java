package com.tencent.mm.plugin.appbrand.jsapi.coverview;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class o0 extends c41.h {
    private static final int CTRL_INDEX = 447;
    public static final String NAME = "updateScrollView";

    @Override // c41.i
    public int H(JSONObject jSONObject) {
        return jSONObject.getInt("viewId");
    }

    @Override // c41.h
    public boolean K(com.tencent.mm.plugin.appbrand.jsapi.t tVar, int i16, View view, JSONObject jSONObject) throws JSONException {
        if (!(view instanceof WxaScrollView)) {
            m2.s("MicroMsg.JsApiUpdateScrollView", "the view(%s) is not a instance of WxaScrollView", Integer.valueOf(i16));
            return false;
        }
        WxaScrollView wxaScrollView = (WxaScrollView) view;
        w71.t.a(view, jSONObject.optJSONObject("style"));
        try {
            if (jSONObject.getBoolean("needScrollEvent")) {
                wxaScrollView.setOnScrollChangedListener(new n0(this, tVar, jSONObject, i16));
            } else {
                wxaScrollView.setOnScrollChangedListener(null);
            }
        } catch (JSONException unused) {
        }
        jSONObject.optInt("scrollLeft", 0);
        if (jSONObject.has("scrollX")) {
            boolean zOptBoolean = jSONObject.optBoolean("scrollX", true);
            m2.j("MicroMsg.JsApiUpdateScrollView", "scrollHorizontal:%b", Boolean.valueOf(zOptBoolean));
            wxaScrollView.setScrollHorizontal(zOptBoolean);
        }
        if (jSONObject.has("scrollY")) {
            boolean zOptBoolean2 = jSONObject.optBoolean("scrollY", true);
            m2.j("MicroMsg.JsApiUpdateScrollView", "scrollVertical:%b", Boolean.valueOf(zOptBoolean2));
            wxaScrollView.setScrollVertical(zOptBoolean2);
        }
        if (jSONObject.has("scrollX") || jSONObject.has("scrollY")) {
            wxaScrollView.b();
        }
        if (jSONObject.has("scrollTop")) {
            int iJ = zc1.z.j(jSONObject, "scrollTop", wxaScrollView.getScrollY());
            m2.j("MicroMsg.JsApiUpdateScrollView", "scrollTop:%d", Integer.valueOf(iJ));
            wxaScrollView.scrollTo(wxaScrollView.getScrollX(), iJ);
        }
        if (jSONObject.has("hideScrollBar")) {
            boolean zOptBoolean3 = jSONObject.optBoolean("hideScrollBar", false);
            m2.j("MicroMsg.JsApiUpdateScrollView", "hideScrollBar:%b", Boolean.valueOf(zOptBoolean3));
            boolean z16 = !zOptBoolean3;
            wxaScrollView.f75927e.setVerticalScrollBarEnabled(z16);
            wxaScrollView.f75928f.setHorizontalScrollBarEnabled(z16);
        }
        return true;
    }
}
