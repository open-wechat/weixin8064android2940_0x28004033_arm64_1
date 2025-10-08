package com.tencent.mm.plugin.appbrand.jsapi.pay;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class v2 implements com.tencent.mm.plugin.lite.r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RequestMerchantTransferResult f77812a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ RequestMerchantTransferTask f77813b;

    public v2(RequestMerchantTransferResult requestMerchantTransferResult, RequestMerchantTransferTask requestMerchantTransferTask) {
        this.f77812a = requestMerchantTransferResult;
        this.f77813b = requestMerchantTransferTask;
    }

    @Override // com.tencent.mm.plugin.lite.r
    public final boolean onDispatch(long j16, String str, Object obj, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RequestMerchantTransferTask", "actionName:" + str + " data:" + obj, null);
        boolean zB = kotlin.jvm.internal.o.b(str, "reportMerchantTransferResult");
        RequestMerchantTransferResult requestMerchantTransferResult = this.f77812a;
        if (!zB) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RequestMerchantTransferTask", "wrong actionName", null);
            requestMerchantTransferResult.getClass();
            requestMerchantTransferResult.f77695d = "fail";
        } else if (obj instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) obj;
            boolean z16 = true;
            try {
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeGetString", "", e16);
            }
            String string = jSONObject.has("result") ? jSONObject.getString("result") : null;
            if (kotlin.jvm.internal.o.b(string, oa.b.SUCCESS)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RequestMerchantTransferTask", oa.b.SUCCESS, null);
                requestMerchantTransferResult.getClass();
                requestMerchantTransferResult.f77695d = oa.b.SUCCESS;
                requestMerchantTransferResult.f77696e = jSONObject;
            } else {
                try {
                    if (!jSONObject.has("result")) {
                        z16 = false;
                    }
                } catch (Exception e17) {
                    com.tencent.mm.sdk.platformtools.m2.m("safeGetString", "", e17);
                }
                String string2 = z16 ? jSONObject.getString("result") : null;
                if (kotlin.jvm.internal.o.b(string2, "cancel")) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RequestMerchantTransferTask", "cancel", null);
                    requestMerchantTransferResult.getClass();
                    requestMerchantTransferResult.f77695d = "cancel";
                    requestMerchantTransferResult.f77696e = jSONObject;
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RequestMerchantTransferTask", "fail", null);
                    requestMerchantTransferResult.getClass();
                    requestMerchantTransferResult.f77695d = "fail";
                    requestMerchantTransferResult.f77696e = jSONObject;
                }
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RequestMerchantTransferTask", "wrong data", null);
            requestMerchantTransferResult.getClass();
            requestMerchantTransferResult.f77695d = "fail";
        }
        this.f77813b.finishProcess(requestMerchantTransferResult);
        return false;
    }
}
