package com.tencent.mm.plugin.appbrand.jsapi.lbs;

import com.tencent.map.geolocation.sapp.TencentLocation;
import com.tencent.mm.plugin.appbrand.jsapi.m5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class c extends m5 implements cd1.b {
    private static final int CTRL_INDEX = 341;
    private static final String NAME = "onLocationChange";

    /* renamed from: i */
    public final com.tencent.mm.plugin.appbrand.jsapi.l f76611i;

    public c(com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        this.f76611i = lVar;
    }

    @Override // cd1.b
    public void j(int i16, String str, cd1.a aVar) {
        if (i16 != 0) {
            m2.e("MicroMsg.AppBrand.EventOnLocationChange", "errCode:%d, errStr:%s", Integer.valueOf(i16), str);
            return;
        }
        HashMap map = new HashMap(7);
        map.put("longitude", Double.valueOf(aVar.f22953b));
        map.put("latitude", Double.valueOf(aVar.f22952a));
        map.put(TPReportKeys.Common.COMMON_NETWORK_SPEED, Double.valueOf(aVar.f22955d));
        map.put("accuracy", Double.valueOf(aVar.f22956e));
        map.put("altitude", Double.valueOf(aVar.f22957f));
        map.put("verticalAccuracy", Float.valueOf(0.0f));
        map.put("horizontalAccuracy", Double.valueOf(aVar.f22956e));
        if (!x8.K0(aVar.f22958g)) {
            map.put("buildingId", aVar.f22958g);
            map.put("floorName", aVar.f22959h);
        }
        map.put("provider", aVar.f22954c);
        map.put("indoorLocationType", Integer.valueOf(aVar.f22960i));
        map.put(TencentLocation.EXTRA_DIRECTION, Float.valueOf(aVar.f22961j));
        map.put("steps", Double.valueOf(aVar.f22962k));
        map.put("type", aVar.f22963l);
        String string = new JSONObject(map).toString();
        this.f76611i.getAppId();
        synchronized (this) {
            p(this.f76611i);
            r(string);
            m();
        }
    }
}
