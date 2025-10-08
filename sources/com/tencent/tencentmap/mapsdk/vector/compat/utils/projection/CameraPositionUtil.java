package com.tencent.tencentmap.mapsdk.vector.compat.utils.projection;

import com.tencent.mapsdk.raster.model.CameraPosition;
import com.tencent.mapsdk.raster.model.LatLng;
import com.tencent.tencentmap.mapsdk.vector.compat.utils.a.h;
import com.tencent.tencentmap.mapsdk.vector.compat.utils.a.i;

/* loaded from: classes11.dex */
public class CameraPositionUtil {
    public static CameraPosition a(LatLng[] latLngArr, double d16, double d17) {
        int i16;
        double latitude = Double.MAX_VALUE;
        double latitude2 = Double.MIN_VALUE;
        double longitude = Double.MIN_VALUE;
        double longitude2 = Double.MAX_VALUE;
        for (LatLng latLng : latLngArr) {
            if (latLng.getLatitude() < latitude) {
                latitude = latLng.getLatitude();
            }
            if (latLng.getLongitude() < longitude2) {
                longitude2 = latLng.getLongitude();
            }
            if (latLng.getLatitude() > latitude2) {
                latitude2 = latLng.getLatitude();
            }
            if (latLng.getLongitude() > longitude) {
                longitude = latLng.getLongitude();
            }
        }
        i iVar = new i();
        h hVarA = iVar.a(new LatLng(latitude, longitude2));
        h hVarA2 = iVar.a(new LatLng(latitude2, longitude));
        double d18 = 2.0d;
        h hVar = new h((hVarA.f202009a + hVarA2.f202009a) / 2.0d, (hVarA.f202010b + hVarA2.f202010b) / 2.0d);
        int i17 = 20;
        while (true) {
            if (i17 < 0) {
                i16 = 0;
                break;
            }
            double dPow = 156543.0339d / Math.pow(d18, i17);
            double d19 = (hVarA2.f202009a - hVarA.f202009a) / dPow;
            double d26 = ((-hVarA2.f202010b) + hVarA.f202010b) / dPow;
            if (d19 <= d16 && d26 <= d17) {
                i16 = i17;
                break;
            }
            i17--;
            d18 = 2.0d;
        }
        LatLng latLngA = iVar.a(hVar);
        CameraPosition.Builder builder = new CameraPosition.Builder();
        builder.target(latLngA).zoom(i16);
        return builder.build();
    }

    public static CameraPosition getCameraPosition(LatLng[] latLngArr, double d16, double d17) {
        return a(latLngArr, d16, d17);
    }
}
