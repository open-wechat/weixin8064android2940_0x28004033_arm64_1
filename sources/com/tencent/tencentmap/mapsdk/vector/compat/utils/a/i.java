package com.tencent.tencentmap.mapsdk.vector.compat.utils.a;

import com.tencent.mapsdk.raster.model.LatLng;

/* loaded from: classes11.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    public static double f202011a = 6378137.0d;

    /* renamed from: b, reason: collision with root package name */
    public final double f202012b;

    public i() {
        this.f202012b = f202011a * 6.283185307179586d;
    }

    public h a(LatLng latLng) {
        double longitude = (latLng.getLongitude() / 360.0d) + 0.5d;
        double dSin = Math.sin(Math.toRadians(latLng.getLatitude()));
        double dLog = ((Math.log((dSin + 1.0d) / (1.0d - dSin)) * 0.5d) / (-6.283185307179586d)) + 0.5d;
        double d16 = this.f202012b;
        return new h(longitude * d16, dLog * d16);
    }

    public i(double d16) {
        this.f202012b = d16;
    }

    public LatLng a(h hVar) {
        double d16 = hVar.f202009a;
        double d17 = this.f202012b;
        return new LatLng(90.0d - Math.toDegrees(Math.atan(Math.exp(((-(0.5d - (hVar.f202010b / d17))) * 2.0d) * 3.141592653589793d)) * 2.0d), ((d16 / d17) - 0.5d) * 360.0d);
    }

    public double a(LatLng latLng, LatLng latLng2) {
        double longitude = latLng.getLongitude();
        double d16 = longitude * 0.01745329251994329d;
        double latitude = latLng.getLatitude() * 0.01745329251994329d;
        double longitude2 = latLng2.getLongitude() * 0.01745329251994329d;
        double latitude2 = latLng2.getLatitude() * 0.01745329251994329d;
        double dSin = Math.sin(d16);
        double dSin2 = Math.sin(latitude);
        double dCos = Math.cos(d16);
        double dCos2 = Math.cos(latitude);
        double dSin3 = Math.sin(longitude2);
        double dSin4 = Math.sin(latitude2);
        double dCos3 = Math.cos(longitude2);
        double dCos4 = Math.cos(latitude2);
        double[] dArr = {dCos * dCos2, dCos2 * dSin, dSin2};
        double d17 = dCos3 * dCos4;
        double d18 = dCos4 * dSin3;
        double d19 = dArr[0];
        double d26 = (d19 - d17) * (d19 - d17);
        double d27 = dArr[1];
        double d28 = dArr[2];
        return Math.asin(Math.sqrt((d26 + ((d27 - d18) * (d27 - d18))) + ((d28 - dSin4) * (d28 - dSin4))) / 2.0d) * this.f202012b * 3.141592653589793d;
    }
}
