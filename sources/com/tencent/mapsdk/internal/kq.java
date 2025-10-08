package com.tencent.mapsdk.internal;

import com.tencent.tencentmap.mapsdk.maps.model.LatLng;

/* loaded from: classes11.dex */
public final class kq {
    private static double a(LatLng latLng, LatLng latLng2) {
        double d16 = latLng.longitude;
        double d17 = d16 * 0.01745329251994329d;
        double d18 = latLng.latitude * 0.01745329251994329d;
        double d19 = latLng2.longitude * 0.01745329251994329d;
        double d26 = latLng2.latitude * 0.01745329251994329d;
        double dSin = Math.sin(d17);
        double dSin2 = Math.sin(d18);
        double dCos = Math.cos(d17);
        double dCos2 = Math.cos(d18);
        double dSin3 = Math.sin(d19);
        double dSin4 = Math.sin(d26);
        double dCos3 = Math.cos(d19);
        double dCos4 = Math.cos(d26);
        double[] dArr = {dCos * dCos2, dCos2 * dSin, dSin2};
        double d27 = dCos3 * dCos4;
        double d28 = dCos4 * dSin3;
        double d29 = dArr[0];
        double d36 = (d29 - d27) * (d29 - d27);
        double d37 = dArr[1];
        double d38 = d36 + ((d37 - d28) * (d37 - d28));
        double d39 = dArr[2];
        return Math.asin(Math.sqrt(d38 + ((d39 - dSin4) * (d39 - dSin4))) / 2.0d) * 1.27420015798544E7d;
    }

    private static LatLng b(LatLng latLng, LatLng latLng2) {
        return new LatLng((latLng.latitude * 2.0d) - latLng2.latitude, (latLng.longitude * 2.0d) - latLng2.longitude);
    }
}
