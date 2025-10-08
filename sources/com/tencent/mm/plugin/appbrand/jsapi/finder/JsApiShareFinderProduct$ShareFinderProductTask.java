package com.tencent.mm.plugin.appbrand.jsapi.finder;

import com.tencent.mm.feature.finder.live.t4;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import org.json.JSONObject;
import wq4.d24;

/* loaded from: classes.dex */
class JsApiShareFinderProduct$ShareFinderProductTask extends com.tencent.mm.plugin.appbrand.ipc.v implements androidx.lifecycle.x {
    private JsApiShareFinderProduct$ShareFinderProductTask() {
    }

    public /* synthetic */ oh5.f0 b(JsApiShareFinderProduct$ShareFinderProductResult jsApiShareFinderProduct$ShareFinderProductResult, String str) {
        jsApiShareFinderProduct$ShareFinderProductResult.f76393d = str;
        finishProcess(jsApiShareFinderProduct$ShareFinderProductResult);
        return null;
    }

    @androidx.lifecycle.l0(androidx.lifecycle.m.ON_STOP)
    public final void doPause(androidx.lifecycle.y yVar) {
        finishProcess(null);
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.v
    public void handleRequest(AppBrandProxyUIProcessTask$ProcessRequest appBrandProxyUIProcessTask$ProcessRequest) {
        JSONObject jSONObject;
        getActivityContext().getLifecycle().a(this);
        final JsApiShareFinderProduct$ShareFinderProductResult jsApiShareFinderProduct$ShareFinderProductResult = new JsApiShareFinderProduct$ShareFinderProductResult();
        if (!(appBrandProxyUIProcessTask$ProcessRequest instanceof JsApiShareFinderProduct$ShareFinderProductRequest)) {
            m2.s("MicroMsg.Finder.JsApiShareFinderProduct", "handleRequest, request not instance of ShareFinderProductRequest", null);
            finishProcess(jsApiShareFinderProduct$ShareFinderProductResult);
            return;
        }
        try {
            jSONObject = new JSONObject(((JsApiShareFinderProduct$ShareFinderProductRequest) appBrandProxyUIProcessTask$ProcessRequest).f76392d);
        } catch (Throwable unused) {
            jSONObject = null;
        }
        if (jSONObject == null) {
            m2.e("MicroMsg.Finder.JsApiShareFinderProduct", "data is null", null);
            finishProcess(jsApiShareFinderProduct$ShareFinderProductResult);
            return;
        }
        m2.j("MicroMsg.Finder.JsApiShareFinderProduct", "JsApiShareFinderProduct json:" + jSONObject, null);
        d24 d24Var = new d24();
        d24Var.set(0, jSONObject.optString("appId"));
        d24Var.set(1, jSONObject.optString("productID"));
        d24Var.set(2, jSONObject.optString("realProductId"));
        d24Var.set(3, Boolean.valueOf(jSONObject.optString("showShareType").equals("0")));
        d24Var.set(4, jSONObject.optString("esSource"));
        d24Var.set(5, jSONObject.optString("finderLiveToken"));
        d24Var.set(6, jSONObject.optString("finderUsername"));
        d24Var.set(7, jSONObject.optString("entranceGMsgID"));
        d24Var.set(8, jSONObject.optString("promoterKey"));
        d24Var.set(9, Boolean.valueOf(jSONObject.optBoolean("showQRCodeEntrance")));
        d24Var.set(10, Boolean.valueOf(jSONObject.optBoolean("showCopyLinkEntrance")));
        d24Var.set(11, Boolean.valueOf(jSONObject.optBoolean("showComplaintEntrance")));
        d24Var.set(12, jSONObject.optString("liteAppId"));
        d24Var.set(13, jSONObject.optString("liteQuery"));
        d24Var.set(18, 0);
        d24Var.set(20, Boolean.valueOf(jSONObject.optBoolean("canShowGiveGiftEntrance")));
        d24Var.set(21, Boolean.valueOf(jSONObject.optBoolean("hideGiveGiftEntrance", true)));
        d24Var.set(25, Boolean.valueOf(jSONObject.optBoolean("showShareTimeline")));
        d24Var.set(26, Boolean.valueOf(jSONObject.optBoolean("enableShareTimeline")));
        d24Var.set(22, Long.valueOf(x8.E1(jSONObject.optString("cpsProductId", "0"))));
        String strOptString = jSONObject.optString("targetUsername");
        if (!x8.K0(strOptString)) {
            Boolean bool = Boolean.TRUE;
            d24Var.set(3, bool);
            d24Var.set(14, strOptString);
            d24Var.set(23, bool);
            d24Var.set(24, Boolean.FALSE);
        }
        d24Var.set(27, jSONObject.optString("passBuffer"));
        s00.x0 x0Var = (s00.x0) bv4.n0.c(s00.x0.class);
        MMActivity activity = getActivityContext();
        di5.l lVar = new di5.l() { // from class: com.tencent.mm.plugin.appbrand.jsapi.finder.JsApiShareFinderProduct$ShareFinderProductTask$$a
            @Override // di5.l
            public final Object invoke(Object obj) {
                return this.f76390d.b(jsApiShareFinderProduct$ShareFinderProductResult, (String) obj);
            }
        };
        v4 v4Var = (v4) x0Var;
        v4Var.getClass();
        kotlin.jvm.internal.o.g(activity, "activity");
        us4.i.c(new LifecycleScope("MicroMsg.FinderLiveFeatureService", activity, 0, 4, null), null, new t4(d24Var, activity, v4Var, lVar, null), 1, null);
    }
}
