package com.tencent.mm.plugin.appbrand.page;

/* loaded from: classes8.dex */
public class g implements com.tencent.mm.plugin.appbrand.utils.b3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.luggage.sdk.jsapi.component.n f81535a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f81536b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f81537c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f81538d;

    public g(a aVar, com.tencent.luggage.sdk.jsapi.component.n nVar, long j16, int i16) {
        this.f81538d = aVar;
        this.f81535a = nVar;
        this.f81536b = j16;
        this.f81537c = i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.b3
    public void b(String str) {
        this.f81538d.a0(this.f81535a, false, this.f81536b, System.currentTimeMillis(), null);
        jc1.l.h(this.f81538d.H(), this.f81537c);
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.b3
    public void onSuccess(String str) {
        this.f81538d.a0(this.f81535a, true, this.f81536b, System.currentTimeMillis(), null);
        jc1.l.h(this.f81538d.H(), this.f81537c);
    }
}
