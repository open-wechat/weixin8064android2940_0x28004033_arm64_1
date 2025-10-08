package com.tencent.mm.plugin.appbrand.jsapi.channels;

import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class s implements com.tencent.mm.plugin.appbrand.ipc.u {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f75736a;

    /* renamed from: b */
    public final /* synthetic */ int f75737b;

    /* renamed from: c */
    public final /* synthetic */ t f75738c;

    public s(com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, t tVar) {
        this.f75736a = lVar;
        this.f75737b = i16;
        this.f75738c = tVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.u
    public void onReceiveResult(AppBrandProxyUIProcessTask$ProcessResult appBrandProxyUIProcessTask$ProcessResult) {
        OpenChannelsLiveCollectionResult openChannelsLiveCollectionResult = (OpenChannelsLiveCollectionResult) appBrandProxyUIProcessTask$ProcessResult;
        if (openChannelsLiveCollectionResult == null) {
            m2.s("MicroMsg.AppBrand.JsApiOpenChannelsLiveCollection", "onReceiveResult#IProcessResultReceiver, result is null", null);
            return;
        }
        StringBuilder sb6 = new StringBuilder("onReceiveResult#IProcessResultReceiver, errCode: ");
        int i16 = openChannelsLiveCollectionResult.f75683d;
        sb6.append(i16);
        m2.j("MicroMsg.AppBrand.JsApiOpenChannelsLiveCollection", sb6.toString(), null);
        t tVar = this.f75738c;
        this.f75736a.a(this.f75737b, i16 == 0 ? tVar.o("ok") : tVar.o("fail:internal error"));
    }
}
