package com.tencent.mm.plugin.appbrand.ad.ui;

import com.tencent.mm.plugin.appbrand.service.c0;
import g11.p;

/* loaded from: classes8.dex */
public class i implements p {

    /* renamed from: a */
    public final /* synthetic */ AppBrandAdUI f70630a;

    public i(AppBrandAdUI appBrandAdUI) {
        this.f70630a = appBrandAdUI;
    }

    @Override // g11.p
    public void a(String str) {
        if (this.f70630a.f70607f == null || !"menu".equalsIgnoreCase(str)) {
            return;
        }
        com.tencent.mm.plugin.appbrand.ad.jsapi.k kVar = new com.tencent.mm.plugin.appbrand.ad.jsapi.k();
        kVar.f70595i = str;
        kVar.x((c0) this.f70630a.f70607f.f70473p);
        com.tencent.mm.plugin.appbrand.ad.jsapi.i iVar = new com.tencent.mm.plugin.appbrand.ad.jsapi.i();
        iVar.f70591i = str;
        iVar.x((c0) this.f70630a.f70607f.f70473p);
    }

    @Override // g11.p
    public void onDetach() {
    }
}
