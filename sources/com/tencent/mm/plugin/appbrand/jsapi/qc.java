package com.tencent.mm.plugin.appbrand.jsapi;

import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;

/* loaded from: classes6.dex */
public final class qc implements com.tencent.mm.plugin.appbrand.ipc.u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.a f77975a;

    public qc(di5.a aVar) {
        this.f77975a = aVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.u
    public void onReceiveResult(AppBrandProxyUIProcessTask$ProcessResult appBrandProxyUIProcessTask$ProcessResult) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiSetTextStatus", "onReceiveResult, setTextStatus done", null);
        this.f77975a.invoke();
    }
}
