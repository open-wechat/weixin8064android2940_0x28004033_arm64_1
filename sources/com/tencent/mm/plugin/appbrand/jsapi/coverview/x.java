package com.tencent.mm.plugin.appbrand.jsapi.coverview;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class x extends c41.d {
    private static final int CTRL_INDEX = 446;
    public static final String NAME = "insertScrollView";

    @Override // c41.i
    public int H(JSONObject jSONObject) {
        return jSONObject.getInt("viewId");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0010  */
    @Override // c41.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View K(com.tencent.mm.plugin.appbrand.jsapi.t r3, org.json.JSONObject r4) {
        /*
            r2 = this;
            java.lang.String r0 = "scrollY"
            boolean r1 = r4.has(r0)
            if (r1 == 0) goto L10
            r1 = 1
            boolean r4 = r4.optBoolean(r0, r1)
            if (r4 == 0) goto L10
            goto L11
        L10:
            r1 = 0
        L11:
            com.tencent.mm.plugin.appbrand.jsapi.coverview.WxaScrollView r4 = new com.tencent.mm.plugin.appbrand.jsapi.coverview.WxaScrollView
            android.content.Context r3 = r3.getContext()
            r4.<init>(r3, r1)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.jsapi.coverview.x.K(com.tencent.mm.plugin.appbrand.jsapi.t, org.json.JSONObject):android.view.View");
    }

    @Override // c41.d
    public void N(com.tencent.mm.plugin.appbrand.jsapi.t tVar, int i16, View view, JSONObject jSONObject) throws JSONException {
        m2.j("MicroMsg.JsApiInsertScrollView", "onInsertView(viewId : %s, %s)", Integer.valueOf(i16), jSONObject);
        WxaScrollView wxaScrollView = (WxaScrollView) view;
        boolean zOptBoolean = jSONObject.optBoolean("needScrollEvent");
        String strE = ys4.c.e(jSONObject, "data");
        w71.t.a(view, jSONObject.optJSONObject("style"));
        boolean zOptBoolean2 = jSONObject.optBoolean("independent", false);
        tVar.q(zOptBoolean2).b(i16, true).i("data", strE);
        if (zOptBoolean) {
            wxaScrollView.setOnScrollChangedListener(new v(this, tVar, zOptBoolean2, i16));
        }
        jSONObject.optInt("scrollLeft", 0);
        if (jSONObject.has("scrollX")) {
            boolean zOptBoolean3 = jSONObject.optBoolean("scrollX", true);
            m2.j("MicroMsg.JsApiInsertScrollView", "scrollHorizontal:%b", Boolean.valueOf(zOptBoolean3));
            wxaScrollView.setScrollHorizontal(zOptBoolean3);
        }
        if (jSONObject.has("scrollY")) {
            boolean zOptBoolean4 = jSONObject.optBoolean("scrollY", true);
            m2.j("MicroMsg.JsApiInsertScrollView", "scrollVertical:%b", Boolean.valueOf(zOptBoolean4));
            wxaScrollView.setScrollVertical(zOptBoolean4);
        }
        if (jSONObject.has("scrollX") || jSONObject.has("scrollY")) {
            wxaScrollView.b();
        }
        if (jSONObject.has("hideScrollBar")) {
            boolean zOptBoolean5 = jSONObject.optBoolean("hideScrollBar", false);
            m2.j("MicroMsg.JsApiInsertScrollView", "hideScrollBar:%b", Boolean.valueOf(zOptBoolean5));
            boolean z16 = !zOptBoolean5;
            wxaScrollView.f75927e.setVerticalScrollBarEnabled(z16);
            wxaScrollView.f75928f.setHorizontalScrollBarEnabled(z16);
        }
        if (jSONObject.has("scrollTop")) {
            int iJ = zc1.z.j(jSONObject, "scrollTop", wxaScrollView.getScrollY());
            m2.j("MicroMsg.JsApiInsertScrollView", "scrollTop:%d", Integer.valueOf(iJ));
            wxaScrollView.postDelayed(new w(this, wxaScrollView, iJ), 100L);
        }
    }
}
