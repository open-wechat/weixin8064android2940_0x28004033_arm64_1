package com.tencent.mm.plugin.appbrand.service;

/* loaded from: classes8.dex */
public class m implements fk.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f83541a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f83542b;

    public m(j jVar, String str) {
        this.f83542b = jVar;
        this.f83541a = str;
    }

    @Override // fk.o
    public void a() {
        String str = this.f83541a;
        j jVar = this.f83542b;
        if (str != null) {
            jVar.getClass();
            jVar.L0(new j$$c(com.tencent.mm.plugin.appbrand.v8_snapshot.t1.f85575d));
        }
        com.tencent.mm.plugin.appbrand.v8_snapshot.j3.f85495a.p(jVar.H, jVar.I);
    }

    @Override // fk.o
    public void b(long j16, long j17) {
        String str = this.f83541a;
        j jVar = this.f83542b;
        if (str != null) {
            jVar.L0(new j$$b(com.tencent.mm.plugin.appbrand.v8_snapshot.t1.f85575d));
        }
        com.tencent.mm.plugin.appbrand.v8_snapshot.j3.f85495a.o(jVar.H, jVar.I, j16, j17, false, (com.tencent.luggage.sdk.jsapi.component.service.x) jVar.F());
    }
}
