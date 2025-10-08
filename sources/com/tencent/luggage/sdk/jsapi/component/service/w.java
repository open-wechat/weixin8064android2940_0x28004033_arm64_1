package com.tencent.luggage.sdk.jsapi.component.service;

import android.util.Pair;
import com.tencent.mm.plugin.appbrand.jsapi.m5;
import com.tencent.mm.plugin.appbrand.page.k2;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class w extends k2 {

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ x f29058i;

    public w(x xVar) {
        this.f29058i = xVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.n0, com.tencent.mm.plugin.appbrand.jsapi.m5
    public /* bridge */ /* synthetic */ m5 t(Map map) throws JSONException {
        t(map);
        return this;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.n0
    /* renamed from: w */
    public com.tencent.mm.plugin.appbrand.jsapi.n0 t(Map map) throws JSONException {
        JSONObject jSONObject = new JSONObject(map);
        ge.n nVarI0 = this.f29058i.I0();
        try {
            Pair pairD = com.tencent.mm.plugin.appbrand.report.model.j.d((com.tencent.luggage.sdk.jsapi.component.b) nVarI0.d0().getCurrentPage().getCurrentPageView());
            int iIntValue = ((Integer) pairD.first).intValue();
            String str = (String) pairD.second;
            jSONObject.put("targetAction", iIntValue);
            jSONObject.put("targetPagePath", str);
            jSONObject.put("usedState", nVarI0.H1().f82715h);
            jSONObject.put("isEntrance", nVarI0.d0().getReporter().h().c(nVarI0.d0().getCurrentUrl()));
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrandPageVisitStatisticsHelper", "fillEventOnAppEnterBackground ex = %s", e16);
        }
        this.f76779f = jSONObject.toString();
        return this;
    }
}
