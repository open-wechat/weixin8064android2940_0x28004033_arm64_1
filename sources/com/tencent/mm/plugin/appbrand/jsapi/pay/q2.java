package com.tencent.mm.plugin.appbrand.jsapi.pay;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class q2 implements com.tencent.mm.plugin.lite.r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RequestMedicalInsurancePayResult f77788a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ RequestMedicalInsurancePayTask f77789b;

    public q2(RequestMedicalInsurancePayResult requestMedicalInsurancePayResult, RequestMedicalInsurancePayTask requestMedicalInsurancePayTask) {
        this.f77788a = requestMedicalInsurancePayResult;
        this.f77789b = requestMedicalInsurancePayTask;
    }

    @Override // com.tencent.mm.plugin.lite.r
    public final boolean onDispatch(long j16, String str, Object obj, int i16) {
        boolean z16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RequestMedicalInsurancePayTask", "actionName:" + str + " data:" + obj, null);
        boolean zB = kotlin.jvm.internal.o.b(str, "reportPayResult");
        RequestMedicalInsurancePayResult requestMedicalInsurancePayResult = this.f77788a;
        if (!zB) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RequestMedicalInsurancePayTask", "wrong actionName", null);
            requestMedicalInsurancePayResult.getClass();
            requestMedicalInsurancePayResult.f77684d = "fail";
        } else if (obj instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) obj;
            try {
                z16 = true;
                if (!jSONObject.has("result")) {
                    z16 = false;
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeGetString", "", e16);
            }
            String string = z16 ? jSONObject.getString("result") : null;
            if (kotlin.jvm.internal.o.b(string, oa.b.SUCCESS)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RequestMedicalInsurancePayTask", oa.b.SUCCESS, null);
                requestMedicalInsurancePayResult.getClass();
                requestMedicalInsurancePayResult.f77684d = oa.b.SUCCESS;
                kotlin.jvm.internal.o.g(jSONObject, "<set-?>");
                requestMedicalInsurancePayResult.f77685e = jSONObject;
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RequestMedicalInsurancePayTask", "fail", null);
                requestMedicalInsurancePayResult.getClass();
                requestMedicalInsurancePayResult.f77684d = "fail";
                kotlin.jvm.internal.o.g(jSONObject, "<set-?>");
                requestMedicalInsurancePayResult.f77685e = jSONObject;
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RequestMedicalInsurancePayTask", "wrong data", null);
            requestMedicalInsurancePayResult.getClass();
            requestMedicalInsurancePayResult.f77684d = "fail";
        }
        RequestMedicalInsurancePayTask requestMedicalInsurancePayTask = this.f77789b;
        requestMedicalInsurancePayTask.finishProcess(requestMedicalInsurancePayResult);
        requestMedicalInsurancePayTask.liteAppCloseWindowEvent.dead();
        return false;
    }
}
