package com.tencent.mm.plugin.appbrand.jsapi.pay;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class v0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 714;
    public static final String NAME = "requestBizSplitBillPayment";

    /* renamed from: g, reason: collision with root package name */
    public final int f77808g = je.a.a(this);

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) lVar;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.JsApiRequestBizSplitBillPayment", "invoke JsApiRequestBizSplitBillPayment!", null);
        if (c0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Aa.JsApiRequestBizSplitBillPayment", "fail:component is null", null);
            return;
        }
        Activity activityP0 = c0Var.p0();
        if (activityP0 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Aa.JsApiRequestBizSplitBillPayment", "fail:context is null", null);
            c0Var.a(i16, o("fail:internal error invalid android context"));
            return;
        }
        String strOptString = jSONObject.optString("orderNo");
        Object[] objArr = new Object[1];
        boolean z16 = x8.f182599a;
        objArr[0] = strOptString == null ? "" : strOptString;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.JsApiRequestBizSplitBillPayment", "pfOrderNo:%s", objArr);
        if (x8.K0(strOptString)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Aa.JsApiRequestBizSplitBillPayment", "fail:context is null", null);
            c0Var.a(i16, o("fail"));
            return;
        }
        ue.h.a(activityP0).f(new u0(this, c0Var, i16));
        Intent intent = new Intent();
        intent.putExtra("pfOrderNo", strOptString);
        intent.putExtra("appid", c0Var.getAppId());
        oq4.l.v(activityP0, ".plugin.aa.ui.LaunchAABeforeUI", intent, this.f77808g);
    }
}
