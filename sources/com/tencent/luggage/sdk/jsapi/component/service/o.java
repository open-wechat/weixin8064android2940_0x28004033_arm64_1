package com.tencent.luggage.sdk.jsapi.component.service;

import com.tencent.mm.plugin.appbrand.jsapi.se;
import com.tencent.mm.plugin.appbrand.utils.w2;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class o implements com.tencent.mm.plugin.appbrand.jsruntime.s {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsruntime.t f29011a;

    /* renamed from: b */
    public final /* synthetic */ n f29012b;

    public o(n nVar, com.tencent.mm.plugin.appbrand.jsruntime.t tVar) {
        this.f29012b = nVar;
        this.f29011a = tVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.s
    public void a(String str, String str2) {
        m2.e("Luggage.AppBrandMiniProgramServiceLogicImp", "hy: wxa main context exception %s %s", str, str2);
        String str3 = String.format("{'message':'%s', 'stack': '%s'}", w2.a(str), w2.a(str2));
        se.a(this.f29011a, "onError", str3, 0, 0);
        this.f29012b.F0(str, str2);
        m2.e("MicroMsg.AppBrand.JsRuntimeException", str3, null);
    }
}
