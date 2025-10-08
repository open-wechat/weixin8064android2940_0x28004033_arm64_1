package com.tencent.mm.plugin.appbrand.jsapi;

import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;

/* loaded from: classes8.dex */
public final class ib implements com.tencent.mm.plugin.appbrand.ipc.u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.q f76523a;

    public ib(di5.q qVar) {
        this.f76523a = qVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.u
    public void onReceiveResult(AppBrandProxyUIProcessTask$ProcessResult appBrandProxyUIProcessTask$ProcessResult) {
        e64.r0 r0Var;
        PublishTextStatusResult publishTextStatusResult = (PublishTextStatusResult) appBrandProxyUIProcessTask$ProcessResult;
        if (publishTextStatusResult.f74243f != null) {
            r0Var = new e64.r0();
            r0Var.parseFrom(publishTextStatusResult.f74243f);
        } else {
            r0Var = null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiPublishWechatStateActivity", "onReceiveResult, publishTextStatus done," + publishTextStatusResult.f74241d + ' ' + publishTextStatusResult.f74242e + ' ' + r0Var, null);
        this.f76523a.invoke(Integer.valueOf(publishTextStatusResult.f74241d), publishTextStatusResult.f74242e, r0Var);
    }
}
