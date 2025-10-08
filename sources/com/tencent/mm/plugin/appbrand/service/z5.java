package com.tencent.mm.plugin.appbrand.service;

import com.tencent.mm.appbrand.commonjni.AppBrandCommonBindingJni;
import com.tencent.mm.plugin.appbrand.t8;

/* loaded from: classes8.dex */
public final class z5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ b6 f83655d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z5(b6 b6Var) {
        super(0);
        this.f83655d = b6Var;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.luggage.sdk.jsapi.component.service.z zVar;
        com.tencent.luggage.sdk.jsapi.component.service.e eVarN;
        AppBrandCommonBindingJni appBrandCommonBindingJni;
        t8 t8Var = this.f83655d.f83470a;
        com.tencent.luggage.sdk.jsapi.component.service.x xVar = t8Var instanceof com.tencent.luggage.sdk.jsapi.component.service.x ? (com.tencent.luggage.sdk.jsapi.component.service.x) t8Var : null;
        if (xVar != null && (zVar = xVar.L) != null && (eVarN = zVar.N()) != null && (appBrandCommonBindingJni = eVarN.f28912a) != null) {
            return appBrandCommonBindingJni;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaServiceDevToolsLogicImpl", "inspectorAccessible#get, inspectorAccessible is null", null);
        return null;
    }
}
