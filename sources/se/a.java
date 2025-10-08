package se;

import com.tencent.map.geolocation.sapp.internal.LocationLogCallback;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public class a implements LocationLogCallback {
    public a(e eVar) {
    }

    @Override // com.tencent.map.geolocation.sapp.internal.LocationLogCallback
    public void onLog(int i16, String str, String str2, Throwable th6) {
        if (i16 == 4) {
            m2.j("MicroMsg.DefaultTencentLocationManager", "tag:%s msg:%s", str, str2);
            return;
        }
        if (i16 == 5) {
            m2.s("MicroMsg.DefaultTencentLocationManager", "tag:%s msg:%s", str, str2);
            return;
        }
        if (i16 != 6) {
            return;
        }
        Object[] objArr = new Object[3];
        objArr[0] = str;
        objArr[1] = str2;
        objArr[2] = th6 != null ? th6.getMessage() : "";
        m2.e("MicroMsg.DefaultTencentLocationManager", "tag:%s msg:%s th:%s", objArr);
    }
}
