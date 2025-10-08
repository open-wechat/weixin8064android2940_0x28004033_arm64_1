package com.tencent.mm.plugin.appbrand.jsapi;

import com.tencent.mm.plugin.appbrand.jsapi.base.ReportSubmitFormTask;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class rb extends f {
    public static final int CTRL_INDEX = 66;
    public static final String NAME = "reportSubmitForm";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        com.tencent.mm.plugin.appbrand.page.h7 h7Var = (com.tencent.mm.plugin.appbrand.page.h7) lVar;
        ReportSubmitFormTask reportSubmitFormTask = new ReportSubmitFormTask(h7Var.T1().i0());
        reportSubmitFormTask.f75384f = 1;
        reportSubmitFormTask.f75386h = com.tencent.mm.sdk.platformtools.z2.a(ym5.l.j(new String[]{h7Var.getAppId(), rj.v.a(h7Var.T1().a0().f28811x0), "" + System.currentTimeMillis()}, '#'));
        reportSubmitFormTask.f75387i = h7Var.f1();
        reportSubmitFormTask.d();
        HashMap map = new HashMap();
        map.put("formId", reportSubmitFormTask.f75386h);
        com.tencent.mm.plugin.appbrand.i6 i6VarA = com.tencent.mm.plugin.appbrand.i6.a(h7Var.getAppId());
        if (i6VarA != null) {
            i6VarA.f73905a = reportSubmitFormTask.f75386h;
        }
        h7Var.a(i16, r("ok", map));
    }
}
