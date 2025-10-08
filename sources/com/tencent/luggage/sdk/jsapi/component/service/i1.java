package com.tencent.luggage.sdk.jsapi.component.service;

import android.webkit.ValueCallback;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class i1 implements ValueCallback {

    /* renamed from: a */
    public final /* synthetic */ j1 f28961a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsruntime.r f28962b;

    public i1(j1 j1Var, com.tencent.mm.plugin.appbrand.jsruntime.r rVar) {
        this.f28961a = j1Var;
        this.f28962b = rVar;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        this.f28961a.f28967c = obj;
        if (obj == null) {
            m2.e("MicroMsg.AppBrand.JSContextInterfaceSharer", "onJSContextInterfaceInjected, value is null", null);
            return;
        }
        com.tencent.mm.plugin.appbrand.jsruntime.t f139120e = this.f28961a.f28965a.getF139120e();
        com.tencent.mm.plugin.appbrand.jsruntime.y yVar = f139120e != null ? (com.tencent.mm.plugin.appbrand.jsruntime.y) f139120e.r0(com.tencent.mm.plugin.appbrand.jsruntime.y.class) : null;
        if (yVar == null) {
            m2.e("MicroMsg.AppBrand.JSContextInterfaceSharer", "onJSContextInterfaceInjected, addOn is null", null);
        } else {
            yVar.r(new h1(this.f28961a, this.f28962b, obj));
        }
    }
}
