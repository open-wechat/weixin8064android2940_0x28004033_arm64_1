package com.tencent.mm.plugin.appbrand.backgroundfetch;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class d implements ru0.c {

    /* renamed from: d */
    public final /* synthetic */ long f72391d;

    /* renamed from: e */
    public final /* synthetic */ ru0.e f72392e;

    /* renamed from: f */
    public final /* synthetic */ e f72393f;

    public d(e eVar, long j16, ru0.e eVar2) {
        this.f72393f = eVar;
        this.f72391d = j16;
        this.f72392e = eVar2;
    }

    @Override // ru0.c
    public boolean onGetLocation(boolean z16, float f16, float f17, int i16, double d16, double d17, double d18) {
        e eVar = this.f72393f;
        eVar.f72396e.f72461n = System.currentTimeMillis() - this.f72391d;
        m2.j("MicroMsg.AppBrand.AppBrandBackgroundFetchDataHandler", "preFetchDataWithLocation, location resp, isOk:%b, longitude:%f, latitude:%f, cost:%d", Boolean.valueOf(z16), Float.valueOf(f16), Float.valueOf(f17), Long.valueOf(eVar.f72396e.f72461n));
        ((ru0.p) this.f72392e).k(this);
        if (!z16) {
            eVar.f72396e.f72458k = 2;
            m2.e("MicroMsg.AppBrand.AppBrandBackgroundFetchDataHandler", "preFetchDataWithLocation fail, get location error", null);
            h.e(eVar.f72398g, eVar.f72399h, eVar.f72400i, eVar.f72401m, eVar.f72402n, eVar.f72403o, null, eVar.f72396e, eVar.f72404p);
            return false;
        }
        g gVar = new g(null);
        gVar.f72417a = f16;
        gVar.f72418b = f17;
        h.e(eVar.f72398g, eVar.f72399h, eVar.f72400i, eVar.f72401m, eVar.f72402n, eVar.f72403o, gVar, eVar.f72396e, eVar.f72404p);
        return false;
    }
}
