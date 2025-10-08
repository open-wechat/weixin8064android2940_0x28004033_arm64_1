package com.tencent.mm.plugin.appbrand.jsapi;

import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;

/* loaded from: classes8.dex */
public class z2 implements com.tencent.mm.plugin.appbrand.ipc.u {

    /* renamed from: a */
    public final /* synthetic */ a3 f79021a;

    public z2(a3 a3Var) {
        this.f79021a = a3Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.u
    public void onReceiveResult(AppBrandProxyUIProcessTask$ProcessResult appBrandProxyUIProcessTask$ProcessResult) {
        if (appBrandProxyUIProcessTask$ProcessResult instanceof JsApiAddToFavorites$IPCFavResult) {
            int i16 = ((JsApiAddToFavorites$IPCFavResult) appBrandProxyUIProcessTask$ProcessResult).f74098d;
            a3 a3Var = this.f79021a;
            if (i16 == 0) {
                a3Var.f74262a.a(a3Var.f74268g, a3Var.f74269h.o("ok"));
            } else {
                a3Var.f74262a.a(a3Var.f74268g, a3Var.f74269h.o(String.format("fail internal error:%d", Integer.valueOf(i16))));
            }
        }
    }
}
