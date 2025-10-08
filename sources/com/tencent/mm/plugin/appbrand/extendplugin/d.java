package com.tencent.mm.plugin.appbrand.extendplugin;

import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.jsapi.v;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class d implements v {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ze.e f73611d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f73612e;

    public d(b bVar, ze.e eVar, l lVar) {
        this.f73611d = eVar;
        this.f73612e = lVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.v
    public void c() {
        m2.j("MicroMsg.AppBrand.AppBrandInvokeContext", "onBackground", null);
        ze.e eVar = this.f73611d;
        if (eVar != null) {
            eVar.a(h81.h.b(this.f73612e.getAppId()));
        }
    }
}
