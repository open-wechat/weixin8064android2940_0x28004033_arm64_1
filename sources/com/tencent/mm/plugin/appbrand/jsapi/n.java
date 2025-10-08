package com.tencent.mm.plugin.appbrand.jsapi;

/* loaded from: classes8.dex */
public class n implements wc.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f77497a;

    public n(m mVar) {
        this.f77497a = mVar;
    }

    @Override // wc.d
    public void a(Class cls, uc.d dVar) {
    }

    @Override // wc.d
    public void b(Class cls, uc.b bVar) {
        if (cls == null || bVar == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandComponentImpl", "registerCustomize failed, clazz(%s) or customize(%s) is null.", cls, bVar);
            return;
        }
        wg0.e eVar = this.f77497a.f76751o;
        eVar.getClass();
        eVar.a(cls, new wg0.f(bVar));
    }
}
