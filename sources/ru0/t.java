package ru0;

import com.tencent.map.geolocation.sapp.TencentLocation;
import com.tencent.map.geolocation.sapp.TencentLocationListener;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Map;
import nt0.kc;
import rg0.j1;

/* loaded from: classes11.dex */
public abstract class t implements TencentLocationListener {

    /* renamed from: a */
    public final Map f349634a;

    public t() {
        HashMap map = new HashMap();
        this.f349634a = map;
        map.put("gps", 0);
        map.put("network", 1);
    }

    public abstract void a(boolean z16, double d16, double d17, int i16, double d18, double d19, double d26, String str, String str2, int i17);

    @Override // com.tencent.map.geolocation.sapp.TencentLocationListener
    public void onLocationChanged(TencentLocation tencentLocation, int i16, String str) {
        if (tencentLocation == null) {
            a(false, 0.0d, 0.0d, 0, 0.0d, 0.0d, 0.0d, null, null, 0);
            return;
        }
        int iE = kc.e();
        m2.j("MicroMsg.SLocationListenerWgs84", "lat=%f, lng=%f, accuracy=%f errcode=%d, areastat=%d, speed=%f, bearing=%f, reason=%s, provider=%s,changeTime=%s", Double.valueOf(tencentLocation.getLatitude()), Double.valueOf(tencentLocation.getLongitude()), Float.valueOf(tencentLocation.getAccuracy()), Integer.valueOf(i16), tencentLocation.getAreaStat(), Float.valueOf(tencentLocation.getSpeed()), Float.valueOf(tencentLocation.getBearing()), str, tencentLocation.getProvider(), Integer.valueOf(iE));
        Map map = this.f349634a;
        if (i16 != 0) {
            a(false, tencentLocation.getLatitude(), tencentLocation.getLongitude(), ((Integer) ((HashMap) map).get(tencentLocation.getProvider())).intValue(), tencentLocation.getSpeed(), tencentLocation.getAccuracy(), tencentLocation.getAltitude(), tencentLocation.getIndoorBuildingId(), tencentLocation.getIndoorBuildingFloor(), tencentLocation.getIndoorLocationType());
            return;
        }
        if (j1.b().m()) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append((int) tencentLocation.getAccuracy());
            stringBuffer.append(",");
            stringBuffer.append(((HashMap) map).get(tencentLocation.getProvider()));
            stringBuffer.append(",");
            stringBuffer.append(tencentLocation.getLatitude());
            stringBuffer.append(",");
            stringBuffer.append(tencentLocation.getLongitude());
            stringBuffer.append(",");
            stringBuffer.append(iE);
            j1.u().d().w(68109, stringBuffer.toString());
        }
        a(true, tencentLocation.getLatitude(), tencentLocation.getLongitude(), ((Integer) ((HashMap) map).get(tencentLocation.getProvider())).intValue(), tencentLocation.getSpeed(), tencentLocation.getAccuracy(), tencentLocation.getAltitude(), tencentLocation.getIndoorBuildingId(), tencentLocation.getIndoorBuildingFloor(), tencentLocation.getIndoorLocationType());
    }

    @Override // com.tencent.map.geolocation.sapp.TencentLocationListener
    public void onStatusUpdate(String str, int i16, String str2) {
    }
}
