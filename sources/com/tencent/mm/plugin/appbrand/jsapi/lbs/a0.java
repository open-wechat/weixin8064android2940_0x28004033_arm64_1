package com.tencent.mm.plugin.appbrand.jsapi.lbs;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
class a0 implements com.tencent.mm.ipcinvoker.k0 {
    private a0() {
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        JsApiGetLastLocationCacheWC$LocationData jsApiGetLastLocationCacheWC$LocationData = new JsApiGetLastLocationCacheWC$LocationData();
        if (bv4.n0.h(o20.g.class)) {
            ((n20.e) ((o20.g) bv4.n0.c(o20.g.class))).getClass();
            ru0.p pVarD = ru0.p.d();
            if (pVarD == null || !pVarD.f()) {
                m2.e("MicroMsg.JsApiGetLastLocationCacheWC", "isGetWgs84LocationIn10Minutes false", null);
            } else {
                pVarD.e(new z(this, jsApiGetLastLocationCacheWC$LocationData));
                m2.j("MicroMsg.JsApiGetLastLocationCacheWC", "getWgs84FromCache latitude:%f, longitude:%f", Double.valueOf(jsApiGetLastLocationCacheWC$LocationData.f76602d), Double.valueOf(jsApiGetLastLocationCacheWC$LocationData.f76603e));
            }
        } else {
            m2.e("MicroMsg.JsApiGetLastLocationCacheWC", "isFeatureServiceRegistered false for ILocationGeoService", null);
        }
        return jsApiGetLastLocationCacheWC$LocationData;
    }
}
