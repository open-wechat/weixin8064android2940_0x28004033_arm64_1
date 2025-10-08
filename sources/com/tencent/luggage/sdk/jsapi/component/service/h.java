package com.tencent.luggage.sdk.jsapi.component.service;

import com.tencent.mm.plugin.appbrand.utils.c3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class h implements c3 {

    /* renamed from: a, reason: collision with root package name */
    public final com.tencent.luggage.sdk.jsapi.component.n[] f28939a;

    /* renamed from: b, reason: collision with root package name */
    public final Object[] f28940b = new Object[1];

    /* renamed from: c, reason: collision with root package name */
    public final boolean[] f28941c = new boolean[1];

    /* renamed from: d, reason: collision with root package name */
    public int f28942d = 2;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f28943e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f28944f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f28945g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f28946h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f28947i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ f f28948j;

    public h(f fVar, String str, boolean z16, long j16, long j17, int i16) {
        this.f28948j = fVar;
        this.f28943e = str;
        this.f28944f = z16;
        this.f28945g = j16;
        this.f28946h = j17;
        this.f28947i = i16;
        this.f28939a = new com.tencent.luggage.sdk.jsapi.component.n[]{nVar};
        com.tencent.luggage.sdk.jsapi.component.n nVar = new com.tencent.luggage.sdk.jsapi.component.n();
        nVar.f28882i = str;
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.c3
    public void a(fk.k1 k1Var) {
        this.f28940b[0] = k1Var;
        this.f28939a[0].f28884k = k1Var.sourceLength;
        c();
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.b3
    public void b(String str) {
        this.f28941c[0] = false;
        c();
    }

    public final void c() {
        int i16 = this.f28942d - 1;
        this.f28942d = i16;
        if (i16 == 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            boolean z16 = this.f28944f;
            f fVar = this.f28948j;
            if (z16) {
                long j16 = this.f28945g;
                if (j16 > 0) {
                    m2.j("MicroMsg.AppBrandJSContextInterface[multicontext]", "loadJsFileWithOptions, appId[%s] initialScript[%s] inject done, cost[%d]ms", fVar.f28918d.getAppId(), this.f28943e, Long.valueOf(jCurrentTimeMillis - j16));
                }
            }
            this.f28948j.c(this.f28943e, this.f28944f, this.f28939a, this.f28941c, this.f28940b, this.f28946h, jCurrentTimeMillis);
            jc1.l.h(fVar.f28918d.hashCode() + "", this.f28947i);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.b3
    public void onSuccess(String str) {
        this.f28941c[0] = true;
        c();
    }
}
