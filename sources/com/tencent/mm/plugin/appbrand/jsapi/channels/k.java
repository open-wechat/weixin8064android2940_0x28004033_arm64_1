package com.tencent.mm.plugin.appbrand.jsapi.channels;

import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class k implements com.tencent.mm.plugin.appbrand.ipc.u {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f75715a;

    /* renamed from: b */
    public final /* synthetic */ int f75716b;

    /* renamed from: c */
    public final /* synthetic */ l f75717c;

    public k(com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, l lVar2) {
        this.f75715a = lVar;
        this.f75716b = i16;
        this.f75717c = lVar2;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.u
    public void onReceiveResult(AppBrandProxyUIProcessTask$ProcessResult appBrandProxyUIProcessTask$ProcessResult) throws JSONException {
        String strO;
        OpenFinderFeedResult openFinderFeedResult = (OpenFinderFeedResult) appBrandProxyUIProcessTask$ProcessResult;
        if (openFinderFeedResult == null) {
            m2.s("MicroMsg.AppBrand.JsApiOpenChannelsActivity", "onReceiveResult#IProcessResultReceiver, result is null", null);
            return;
        }
        int iOrdinal = openFinderFeedResult.f75690d.ordinal();
        com.tencent.mm.plugin.appbrand.jsapi.l component = this.f75715a;
        l lVar = this.f75717c;
        if (iOrdinal == 0) {
            StringBuilder sb6 = new StringBuilder("onReceiveResult#IProcessResultReceiver, errCode: ");
            int i16 = openFinderFeedResult.f75691e;
            sb6.append(i16);
            m2.j("MicroMsg.AppBrand.JsApiOpenChannelsActivity", sb6.toString(), null);
            if (i16 == 0) {
                strO = lVar.o("ok");
            } else {
                lVar.getClass();
                strO = lVar.o("fail:internal error");
            }
            component.a(this.f75716b, strO);
            return;
        }
        if (iOrdinal != 1) {
            return;
        }
        JSONObject navigateBackInfo = openFinderFeedResult.f75692f;
        lVar.getClass();
        try {
            navigateBackInfo.put("feedId", navigateBackInfo.optString("feedID"));
        } catch (Exception e16) {
            m2.s("MicroMsg.AppBrand.JsApiOpenChannelsActivity", "preProcessNavigateBackInfo, fail since " + e16, null);
        }
        kotlin.jvm.internal.o.g(component, "component");
        kotlin.jvm.internal.o.g(navigateBackInfo, "navigateBackInfo");
        m2.j("MicroMsg.AppBrand.JsApiOpenChannelsActivity", "dispatch#JsEventOnNavigateBackFromChannelsActivity, navigateBackInfo: " + navigateBackInfo, null);
        h0 h0Var = new h0();
        h0Var.u(component);
        h0Var.f76779f = navigateBackInfo.toString();
        h0Var.m();
    }
}
