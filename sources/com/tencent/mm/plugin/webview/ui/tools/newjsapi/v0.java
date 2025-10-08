package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.os.Bundle;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.HashMap;

/* loaded from: classes4.dex */
public final class v0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176440d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f176441e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(gj4.j jVar, gj4.y2 y2Var) {
        super(0);
        this.f176440d = jVar;
        this.f176441e = y2Var;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.plugin.webview.stub.v0 v0Var;
        HashMap map = new HashMap();
        ((q90.g) ((r90.q3) bv4.n0.c(r90.q3.class))).fa();
        map.put("imei", "");
        ((q90.e) ((r90.p3) bv4.n0.c(r90.p3.class))).getClass();
        SnsMethodCalculate.markStartTimeMs("isReportOAID", "com.tencent.mm.feature.sns.AdDeviceIdSwitchHelperService");
        boolean zB = yq3.a.b();
        SnsMethodCalculate.markEndTimeMs("isReportOAID", "com.tencent.mm.feature.sns.AdDeviceIdSwitchHelperService");
        gj4.j jVar = this.f176440d;
        if (zB) {
            String strQ8 = ((q90.g) ((r90.q3) bv4.n0.c(r90.q3.class))).q8();
            if (com.tencent.mm.sdk.platformtools.x8.K0(strQ8) && (v0Var = jVar.f247398c) != null) {
                try {
                    strQ8 = v0Var.f1(112, new Bundle()).getString("oaid", "");
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiGetAdIdInfo", "getOaid ex " + e16.getMessage(), null);
                }
            }
            kotlin.jvm.internal.o.d(strQ8);
            map.put("oaid", strQ8);
        }
        gj4.y2 y2Var = this.f176441e;
        if (((HashMap) y2Var.f247333a).containsKey("waidPkg")) {
            Object obj = ((HashMap) y2Var.f247333a).get("waidPkg");
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.String");
            String str = (String) obj;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetAdIdInfo", "waidPkg=".concat(str), null);
            ((q90.f5) ((r90.w4) bv4.n0.c(r90.w4.class))).getClass();
            SnsMethodCalculate.markStartTimeMs("getAppWaid", "com.tencent.mm.feature.sns.WaidHelperService");
            String strD = d14.c.d(str);
            SnsMethodCalculate.markEndTimeMs("getAppWaid", "com.tencent.mm.feature.sns.WaidHelperService");
            kotlin.jvm.internal.o.f(strD, "getAppWaid(...)");
            map.put("waid", strD);
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiGetAdIdInfo", "no waidPkg param", null);
        }
        map.put("devIdInfo", ((q90.g) ((r90.q3) bv4.n0.c(r90.q3.class))).da());
        jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":ok", map);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1896, 21);
        return oh5.f0.f319900a;
    }
}
