package com.tencent.mm.plugin.appbrand.service;

/* loaded from: classes8.dex */
public class n implements com.tencent.mm.plugin.appbrand.jsruntime.d0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f83549a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f83550b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f83551c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsruntime.t f83552d;

    public n(j jVar, boolean z16, String str, long j16, com.tencent.mm.plugin.appbrand.jsruntime.t tVar) {
        this.f83549a = z16;
        this.f83550b = str;
        this.f83551c = j16;
        this.f83552d = tVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.d0
    public void a() {
        com.tencent.mm.plugin.appbrand.report.quality.c.f83077a.l(this.f83549a ? com.tencent.mm.plugin.appbrand.task.v0.WASERVICE : null, this.f83550b, this.f83551c, com.tencent.mm.plugin.appbrand.report.j0.a(this.f83552d));
    }
}
