package com.tencent.mm.plugin.appbrand.extendplugin;

import com.tencent.mm.plugin.appbrand.jsapi.x;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class c implements x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ze.e f73610d;

    public c(b bVar, ze.e eVar) {
        this.f73610d = eVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.x
    public void b() {
        m2.j("MicroMsg.AppBrand.AppBrandInvokeContext", "onForeground", null);
        ze.e eVar = this.f73610d;
        if (eVar != null) {
            eVar.b();
        }
    }
}
