package com.tencent.mm.plugin.appbrand.jsapi.pay;

/* loaded from: classes8.dex */
public final class w2 implements i40.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RequestMerchantTransferResult f77819a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ RequestMerchantTransferTask f77820b;

    public w2(RequestMerchantTransferResult requestMerchantTransferResult, RequestMerchantTransferTask requestMerchantTransferTask) {
        this.f77819a = requestMerchantTransferResult;
        this.f77820b = requestMerchantTransferTask;
    }

    @Override // i40.f0
    public void fail() {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RequestMerchantTransferTask", "start liteApp fail", null);
        RequestMerchantTransferResult requestMerchantTransferResult = this.f77819a;
        requestMerchantTransferResult.getClass();
        requestMerchantTransferResult.f77695d = "fail";
        this.f77820b.finishProcess(requestMerchantTransferResult);
    }

    @Override // i40.f0
    public void success() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RequestMerchantTransferTask", "start liteApp success", null);
    }
}
