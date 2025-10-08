package com.tencent.mm.plugin.appbrand.jsapi;

import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;

/* loaded from: classes6.dex */
public final class fb implements com.tencent.mm.plugin.appbrand.ipc.u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.a f76233a;

    public fb(di5.a aVar) {
        this.f76233a = aVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.u
    public void onReceiveResult(AppBrandProxyUIProcessTask$ProcessResult appBrandProxyUIProcessTask$ProcessResult) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiPublishWeChatStateDirectly", "onReceiveResult, setTextStatus done", null);
        this.f76233a.invoke();
    }
}
