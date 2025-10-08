package com.tencent.mm.plugin.appbrand.jsapi.lbs;

import com.tencent.map.geolocation.sapp.TencentLocation;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class d0 implements cd1.b {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f76614d;

    /* renamed from: e */
    public final /* synthetic */ String f76615e;

    /* renamed from: f */
    public final /* synthetic */ boolean f76616f;

    /* renamed from: g */
    public final /* synthetic */ int f76617g;

    /* renamed from: h */
    public final /* synthetic */ e0 f76618h;

    public d0(e0 e0Var, com.tencent.mm.plugin.appbrand.jsapi.l lVar, String str, boolean z16, int i16) {
        this.f76618h = e0Var;
        this.f76614d = lVar;
        this.f76615e = str;
        this.f76616f = z16;
        this.f76617g = i16;
    }

    @Override // cd1.b
    public void j(int i16, String str, cd1.a aVar) {
        m2.j("MicroMsg.JsApiGetLocation", "errCode:%d, errStr:%s, location:%s", Integer.valueOf(i16), str, aVar);
        e0 e0Var = this.f76618h;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f76614d;
        e0Var.E(lVar, i16, str, aVar);
        int i17 = this.f76617g;
        if (i16 != 0) {
            HashMap map = new HashMap(1);
            map.put("errCode", Integer.valueOf(i16));
            lVar.a(i17, e0Var.r("fail:" + str, map));
            return;
        }
        HashMap map2 = new HashMap(4);
        map2.put("type", this.f76615e);
        map2.put("latitude", Double.valueOf(aVar.f22952a));
        map2.put("longitude", Double.valueOf(aVar.f22953b));
        map2.put(TPReportKeys.Common.COMMON_NETWORK_SPEED, Double.valueOf(aVar.f22955d));
        map2.put("accuracy", Double.valueOf(aVar.f22956e));
        if (this.f76616f) {
            map2.put("altitude", Double.valueOf(aVar.f22957f));
        }
        map2.put("provider", aVar.f22954c);
        map2.put("verticalAccuracy", 0);
        map2.put("horizontalAccuracy", Double.valueOf(aVar.f22956e));
        if (!x8.K0(aVar.f22958g)) {
            map2.put("buildingId", aVar.f22958g);
            map2.put("floorName", aVar.f22959h);
        }
        map2.put("indoorLocationType", Integer.valueOf(aVar.f22960i));
        map2.put(TencentLocation.EXTRA_DIRECTION, Float.valueOf(aVar.f22961j));
        map2.put("steps", Double.valueOf(aVar.f22962k));
        lVar.a(i17, e0Var.r("ok", map2));
    }
}
