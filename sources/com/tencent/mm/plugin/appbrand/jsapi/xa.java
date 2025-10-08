package com.tencent.mm.plugin.appbrand.jsapi;

import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;

/* loaded from: classes8.dex */
public class xa implements com.tencent.mm.plugin.appbrand.ipc.u {

    /* renamed from: a */
    public final /* synthetic */ l f78999a;

    /* renamed from: b */
    public final /* synthetic */ int f79000b;

    /* renamed from: c */
    public final /* synthetic */ cb f79001c;

    public xa(cb cbVar, l lVar, int i16) {
        this.f79001c = cbVar;
        this.f78999a = lVar;
        this.f79000b = i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.u
    public void onReceiveResult(AppBrandProxyUIProcessTask$ProcessResult appBrandProxyUIProcessTask$ProcessResult) {
        JsApiPrivateAddContact$AddContactResult jsApiPrivateAddContact$AddContactResult = (JsApiPrivateAddContact$AddContactResult) appBrandProxyUIProcessTask$ProcessResult;
        Object[] objArr = new Object[1];
        objArr[0] = Integer.valueOf(jsApiPrivateAddContact$AddContactResult == null ? -1000 : jsApiPrivateAddContact$AddContactResult.f74174d);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiPrivateAddContact", "onReceiveResult resultCode:%d", objArr);
        cb cbVar = this.f79001c;
        int i16 = this.f79000b;
        l lVar = this.f78999a;
        if (jsApiPrivateAddContact$AddContactResult == null) {
            lVar.a(i16, cbVar.o("fail"));
            return;
        }
        int i17 = jsApiPrivateAddContact$AddContactResult.f74174d;
        if (i17 != -2) {
            if (i17 == -1) {
                lVar.a(i16, cbVar.o("fail"));
                return;
            } else if (i17 == 0) {
                lVar.a(i16, cbVar.o("cancel"));
                return;
            } else if (i17 != 1) {
                return;
            }
        }
        lVar.a(i16, cbVar.o("ok"));
    }
}
