package com.tencent.mm.plugin.appbrand.app;

import com.tencent.mm.plugin.appbrand.ui.bd;

/* loaded from: classes8.dex */
public final class ma extends sd.d {

    /* renamed from: b */
    public wc.c f70845b = null;

    public ma() {
        je.g.b("WeChatMultiProcessInitDelegateImpl<init>", new ka(this));
    }

    @Override // sd.e, wc.c
    public void a(wc.b bVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeChatMultiProcessInitDelegateImpl", "onInitComponent %s", com.tencent.mm.app.z.f51272c);
        super.a(bVar);
        this.f70845b.a(bVar);
    }

    @Override // sd.e, wc.c
    public void b(wc.d dVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeChatMultiProcessInitDelegateImpl", "onInitialize %s", com.tencent.mm.app.z.f51272c);
        je.g.b("NanoSdkLuggageInitDelegate", new sd.b(this, dVar));
        je.g.b("FullSdkLuggageInitDelegate", new sd.c(this, dVar));
        this.f70845b.b(dVar);
        dVar.b(bd.class, com.tencent.mm.plugin.appbrand.ui.t8.INSTANCE);
        dVar.b(zc1.n0.class, oa.INSTANCE);
        dVar.a(com.tencent.mm.plugin.appbrand.profile.a.class, new q91.c());
        dVar.a(com.tencent.mm.plugin.appbrand.profile.c.class, new q91.d());
        dVar.b(vd.a.class, new com.tencent.mm.plugin.appbrand.luggage.customize.b());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeChatMultiProcessInitDelegateImpl", "onInitialize register WxaEntryPagePathKeyGetter", null);
        dVar.b(h21.h2.class, new j61.k2());
        dVar.b(com.tencent.mm.plugin.appbrand.networking.c0.class, com.tencent.mm.plugin.appbrand.networking.m0.INSTANCE);
        vn.n1.f384854f = new la(this);
    }
}
