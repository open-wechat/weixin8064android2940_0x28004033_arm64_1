package com.tencent.mm.plugin.appbrand.luggage.export.functionalpage;

import android.app.Activity;
import android.util.SparseArray;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.plugin.appbrand.jsapi.d8;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class b0 implements w {

    /* renamed from: a, reason: collision with root package name */
    public final t f80676a;

    /* renamed from: b, reason: collision with root package name */
    public int f80677b;

    /* renamed from: c, reason: collision with root package name */
    public final SparseArray f80678c;

    public b0(t runtime) {
        kotlin.jvm.internal.o.g(runtime, "runtime");
        this.f80676a = runtime;
        this.f80678c = new SparseArray();
    }

    @Override // com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.w
    public void a(String invokeData) {
        com.tencent.mm.plugin.appbrand.jsapi.m mVar;
        kotlin.jvm.internal.o.g(invokeData, "invokeData");
        m2.j("MicroMsg.AppBrand.FunctionalAPIInvokeManager.LegacySDKInvokeProcess", "performInvoke with instance(" + hashCode() + ") appId(" + this.f80676a.f70470m + ") data(" + invokeData + ')', null);
        try {
            JSONObject jSONObject = new JSONObject(invokeData);
            String strOptString = jSONObject.optString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
            String strOptString2 = jSONObject.optString("args");
            String strOptString3 = jSONObject.optString("transitiveData");
            if (!(strOptString == null || strOptString.length() == 0)) {
                if (!(strOptString2 == null || strOptString2.length() == 0)) {
                    String strOptString4 = jSONObject.optString("jsapiType");
                    if (kotlin.jvm.internal.o.b(strOptString4, "appservice")) {
                        com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) this.f80676a.f70473p;
                        kotlin.jvm.internal.o.e(c0Var, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.FunctionalAppService");
                        mVar = (f) c0Var;
                    } else {
                        if (!kotlin.jvm.internal.o.b(strOptString4, "webview")) {
                            kotlin.jvm.internal.o.d(strOptString);
                            d(strOptString3, e.a("fail invalid jsapiType", strOptString));
                            throw new RuntimeException();
                        }
                        p5 pageView = this.f80676a.d0().getPageView();
                        kotlin.jvm.internal.o.e(pageView, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.FunctionalPageView");
                        mVar = (n) pageView;
                    }
                    int i16 = this.f80677b + 1;
                    this.f80677b = i16;
                    this.f80678c.put(i16, new y(strOptString3));
                    mVar.P(strOptString, strOptString2, "", i16);
                    return;
                }
            }
            d(strOptString3, "fail invalid args");
        } catch (RuntimeException unused) {
        } catch (JSONException e16) {
            m2.e("MicroMsg.AppBrand.FunctionalAPIInvokeManager.LegacySDKInvokeProcess", "performInvoke, json parse e = " + e16, null);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.w
    public void b(x component, int i16, String callbackStr) throws JSONException {
        kotlin.jvm.internal.o.g(component, "component");
        kotlin.jvm.internal.o.g(callbackStr, "callbackStr");
        m2.j("MicroMsg.AppBrand.FunctionalAPIInvokeManager.LegacySDKInvokeProcess", "onPreCallback, instance(" + hashCode() + ", callbackId(" + i16 + "), callbackStr(" + callbackStr + ')', null);
        c(component, i16, callbackStr);
    }

    @Override // com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.w
    public void c(x component, int i16, String data) throws JSONException {
        kotlin.jvm.internal.o.g(component, "component");
        kotlin.jvm.internal.o.g(data, "data");
        SparseArray sparseArray = this.f80678c;
        a0 a0Var = (a0) sparseArray.get(i16, null);
        if (a0Var instanceof y) {
            sparseArray.remove(i16);
            d(((y) a0Var).f80768a, data);
        } else if (a0Var instanceof z) {
            sparseArray.remove(i16);
            t tVar = this.f80676a;
            Activity activityU = tVar.U();
            if (activityU != null) {
                activityU.moveTaskToBack(true);
            }
            tVar.O();
        }
    }

    public final void d(String str, String str2) throws JSONException {
        m2.j("MicroMsg.AppBrand.FunctionalAPIInvokeManager.LegacySDKInvokeProcess", "navigateBack, instance(" + hashCode() + "), invokeResult(" + str2 + ')', null);
        int i16 = this.f80677b + 1;
        this.f80677b = i16;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("data", str2);
        jSONObject2.put("transitiveData", str);
        jSONObject.put(WxaLiteAppInfo.KEY_EXTRA_DATA, jSONObject2);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        this.f80678c.put(i16, z.f80769a);
        ((com.tencent.mm.plugin.appbrand.service.c0) this.f80676a.f70473p).P(d8.NAME, string, "", i16);
    }
}
