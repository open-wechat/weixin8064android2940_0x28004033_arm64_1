package com.tencent.mm.plugin.appbrand.jsapi.pay;

/* loaded from: classes8.dex */
public final class r2 implements i40.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RequestMedicalInsurancePayResult f77793a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ RequestMedicalInsurancePayTask f77794b;

    public r2(RequestMedicalInsurancePayResult requestMedicalInsurancePayResult, RequestMedicalInsurancePayTask requestMedicalInsurancePayTask) {
        this.f77793a = requestMedicalInsurancePayResult;
        this.f77794b = requestMedicalInsurancePayTask;
    }

    @Override // i40.f0
    public void fail() {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RequestMedicalInsurancePayTask", "start liteApp fail", null);
        RequestMedicalInsurancePayResult requestMedicalInsurancePayResult = this.f77793a;
        requestMedicalInsurancePayResult.getClass();
        requestMedicalInsurancePayResult.f77684d = "fail";
        this.f77794b.finishProcess(requestMedicalInsurancePayResult);
    }

    @Override // i40.f0
    public void success() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RequestMedicalInsurancePayTask", "start liteApp success", null);
    }
}
