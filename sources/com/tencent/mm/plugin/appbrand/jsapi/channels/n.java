package com.tencent.mm.plugin.appbrand.jsapi.channels;

import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class n implements com.tencent.mm.plugin.appbrand.ipc.u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f75729a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f75730b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o f75731c;

    public n(com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, o oVar) {
        this.f75729a = lVar;
        this.f75730b = i16;
        this.f75731c = oVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.u
    public void onReceiveResult(AppBrandProxyUIProcessTask$ProcessResult appBrandProxyUIProcessTask$ProcessResult) {
        EnterFinderResult enterFinderResult = (EnterFinderResult) appBrandProxyUIProcessTask$ProcessResult;
        if (enterFinderResult == null) {
            m2.s("MicroMsg.AppBrand.JsApiOpenChannelsCommon", "onReceiveResult#IProcessResultReceiver, result is null", null);
            return;
        }
        StringBuilder sb6 = new StringBuilder("onReceiveResult#IProcessResultReceiver, errCode: ");
        int i16 = enterFinderResult.f75676d;
        sb6.append(i16);
        m2.j("MicroMsg.AppBrand.JsApiOpenChannelsCommon", sb6.toString(), null);
        o oVar = this.f75731c;
        this.f75729a.a(this.f75730b, i16 == 0 ? oVar.s("ok", oVar.I(enterFinderResult.f75677e)) : oVar.o(oVar.H("fail:internal error", i16)));
    }
}
