package com.tencent.mm.plugin.appbrand.luggage.export.functionalpage;

import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class m0 implements w {

    /* renamed from: a, reason: collision with root package name */
    public final t f80761a;

    /* renamed from: b, reason: collision with root package name */
    public final int f80762b;

    public m0(t runtime) {
        kotlin.jvm.internal.o.g(runtime, "runtime");
        this.f80761a = runtime;
        this.f80762b = hashCode() & 65535;
    }

    @Override // com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.w
    public void a(String invokeData) {
        com.tencent.mm.plugin.appbrand.jsapi.m mVar;
        kotlin.jvm.internal.o.g(invokeData, "invokeData");
        m2.j("MicroMsg.AppBrand.FunctionalAPIInvokeManager.WebInvokeProcess", "performInvoke with instance(" + hashCode() + "), appId(" + this.f80761a.f70470m + ") data(" + invokeData + ')', null);
        try {
            JSONObject jSONObject = new JSONObject(invokeData);
            String strOptString = jSONObject.optString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
            String strOptString2 = jSONObject.optString("args");
            String strOptString3 = jSONObject.optString("transitiveData");
            if (!(strOptString == null || strOptString.length() == 0)) {
                if (!(strOptString2 == null || strOptString2.length() == 0)) {
                    String strOptString4 = jSONObject.optString("jsapiType");
                    if (kotlin.jvm.internal.o.b(strOptString4, "appservice")) {
                        com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) this.f80761a.f70473p;
                        kotlin.jvm.internal.o.e(c0Var, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.FunctionalAppService");
                        mVar = (f) c0Var;
                    } else {
                        if (!kotlin.jvm.internal.o.b(strOptString4, "webview")) {
                            kotlin.jvm.internal.o.d(strOptString);
                            d(strOptString3, e.a("fail invalid jsapiType", strOptString));
                            throw new RuntimeException();
                        }
                        p5 pageView = this.f80761a.d0().getPageView();
                        kotlin.jvm.internal.o.e(pageView, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.FunctionalPageView");
                        mVar = (n) pageView;
                    }
                    mVar.P(strOptString, strOptString2, "", this.f80762b);
                    return;
                }
            }
            d(strOptString3, "fail invalid args");
        } catch (RuntimeException unused) {
        } catch (JSONException e16) {
            m2.e("MicroMsg.AppBrand.FunctionalAPIInvokeManager.WebInvokeProcess", "performInvoke, json parse e = " + e16, null);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.w
    public void b(x component, int i16, String callbackStr) {
        kotlin.jvm.internal.o.g(component, "component");
        kotlin.jvm.internal.o.g(callbackStr, "callbackStr");
        m2.j("MicroMsg.AppBrand.FunctionalAPIInvokeManager.WebInvokeProcess", "onPreCallback, instance(" + hashCode() + ", callbackId(" + i16 + "), callbackStr(" + callbackStr + ')', null);
        d(null, callbackStr);
    }

    @Override // com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.w
    public void c(x component, int i16, String data) {
        kotlin.jvm.internal.o.g(component, "component");
        kotlin.jvm.internal.o.g(data, "data");
        if (this.f80762b == i16) {
            d(null, data);
        }
    }

    public final void d(String str, String str2) {
        m2.j("MicroMsg.AppBrand.FunctionalAPIInvokeManager.WebInvokeProcess", "navigateBack, instance(" + hashCode() + "), invokeResult(" + str2 + ')', null);
        t tVar = this.f80761a;
        com.tencent.luggage.sdk.launching.h hVar = tVar.a0().f28797l1;
        if (hVar != null) {
            hVar.a(new ByRuntimeQrcodeResult(str2, str));
            tVar.f2(new r(tVar, tVar.U()));
        }
    }
}
