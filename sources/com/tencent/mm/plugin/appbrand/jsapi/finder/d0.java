package com.tencent.mm.plugin.appbrand.jsapi.finder;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.f5;

/* loaded from: classes.dex */
public final class d0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1395;
    public static final String NAME = "openFinderChattingUI";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        t8 t8Var = (t8) lVar;
        if (jSONObject == null || t8Var == null) {
            return;
        }
        m2.j("MicroMsg.JsApiOpenFinderChattingUI", "Invoke openFinderChattingUI with params " + jSONObject, null);
        String strOptString = jSONObject.optString("toUsername");
        int iOptInt = jSONObject.optInt("sourceType", 0);
        Context f139119d = t8Var.getF139119d();
        kotlin.jvm.internal.o.f(f139119d, "getContext(...)");
        kotlin.jvm.internal.o.d(strOptString);
        if (a3.q()) {
            m2.j("OpenFinderChattingUIProxy", "enterFinderChattingUI from main process", null);
            ((f5) bv4.n0.c(f5.class)).getClass();
            b32.a1.f11528a.j(f139119d, strOptString, iOptInt);
        } else {
            m2.j("OpenFinderChattingUIProxy", "enterFinderChattingUI from appbrand process", null);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("userName", strOptString);
            jSONObject2.put("sourceType", iOptInt);
            String string = jSONObject2.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            OpenFinderChattingUIProxy$OpenFinderChattingUIRequest openFinderChattingUIProxy$OpenFinderChattingUIRequest = new OpenFinderChattingUIProxy$OpenFinderChattingUIRequest(string);
            Map map = com.tencent.mm.plugin.appbrand.ipc.d.f73986a;
            AppBrandProcessProxyUI.N6(f139119d, AppBrandProcessProxyUI.class, openFinderChattingUIProxy$OpenFinderChattingUIRequest, null, null);
        }
        String str = TextUtils.isEmpty(null) ? "ok" : null;
        if (str == null) {
            str = "";
        }
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put("errno", 0);
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        t8Var.a(i16, u(str, jSONObject3));
    }
}
