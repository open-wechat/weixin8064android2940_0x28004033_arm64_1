package com.tencent.mm.plugin.appbrand.jsapi.lbs;

/* loaded from: classes8.dex */
public class z implements ru0.c {

    /* renamed from: d */
    public final /* synthetic */ JsApiGetLastLocationCacheWC$LocationData f76699d;

    public z(a0 a0Var, JsApiGetLastLocationCacheWC$LocationData jsApiGetLastLocationCacheWC$LocationData) {
        this.f76699d = jsApiGetLastLocationCacheWC$LocationData;
    }

    @Override // ru0.c
    public boolean onGetLocation(boolean z16, float f16, float f17, int i16, double d16, double d17, double d18) {
        JsApiGetLastLocationCacheWC$LocationData jsApiGetLastLocationCacheWC$LocationData = this.f76699d;
        jsApiGetLastLocationCacheWC$LocationData.f76602d = f17;
        jsApiGetLastLocationCacheWC$LocationData.f76603e = f16;
        return false;
    }
}
