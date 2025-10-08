package com.tencent.mm.plugin.appbrand.location;

import com.tencent.mm.ipcinvoker.i;
import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import kotlin.jvm.internal.o;

@ve0.a
/* loaded from: classes8.dex */
class d implements i<IPCString, AppBrandLocationReport$LocationInfoData> {
    private d() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, r rVar) {
        boolean zEquals;
        String requestAppId = ((IPCString) obj).f64406d;
        m2.j("MicroMsg.AppBrandLocationReport", "QueryLocationCacheTask invoke appId:%s, currentAppIdInOfTemporary:%s", requestAppId, a.f80602b);
        o.g(requestAppId, "requestAppId");
        if (!a.f80612l || x8.K0(requestAppId) || x8.K0(a.f80602b)) {
            zEquals = false;
        } else {
            Object[] objArr = {requestAppId, a.f80602b};
            int i16 = uk.b.f373543a;
            m2.j("MicroMsg.AppBrandLocationInfoTemporaryStorage", "requestAppId:%s, appId:%s", objArr);
            zEquals = requestAppId.equals(a.f80602b);
        }
        if (!zEquals) {
            if (rVar != null) {
                rVar.a(new AppBrandLocationReport$LocationInfoData());
                return;
            }
            return;
        }
        if (rVar != null) {
            AppBrandLocationReport$LocationInfoData appBrandLocationReport$LocationInfoData = new AppBrandLocationReport$LocationInfoData();
            appBrandLocationReport$LocationInfoData.f80590d = a.f80602b;
            appBrandLocationReport$LocationInfoData.f80591e = a.f80603c;
            appBrandLocationReport$LocationInfoData.f80592f = a.f80604d;
            appBrandLocationReport$LocationInfoData.f80593g = a.f80606f;
            appBrandLocationReport$LocationInfoData.f80594h = a.f80605e;
            appBrandLocationReport$LocationInfoData.f80595i = a.f80607g;
            appBrandLocationReport$LocationInfoData.f80596m = a.f80608h;
            appBrandLocationReport$LocationInfoData.f80597n = a.f80609i;
            appBrandLocationReport$LocationInfoData.f80598o = a.f80610j;
            appBrandLocationReport$LocationInfoData.f80599p = a.f80611k;
            appBrandLocationReport$LocationInfoData.f80600q = true;
            rVar.a(appBrandLocationReport$LocationInfoData);
            a.f80612l = false;
        }
    }
}
