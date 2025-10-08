package com.tencent.mapsdk.internal;

import android.graphics.Point;
import android.location.Location;
import com.tencent.map.lib.models.GeoPoint;
import com.tencent.tencentmap.mapsdk.maps.model.LatLng;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public final class kr {

    /* renamed from: a, reason: collision with root package name */
    public static final int f31612a = 256;

    /* renamed from: b, reason: collision with root package name */
    public static final int f31613b = 20;

    /* renamed from: c, reason: collision with root package name */
    public static final double f31614c = 4.272282972352698E7d;

    /* renamed from: d, reason: collision with root package name */
    private static final int f31615d = 20037508;

    /* renamed from: e, reason: collision with root package name */
    private static final int f31616e = 30240971;

    /* renamed from: f, reason: collision with root package name */
    private static final double f31617f = 111319.49077777778d;

    /* renamed from: g, reason: collision with root package name */
    private static final double f31618g = 0.017453292519943295d;

    /* renamed from: h, reason: collision with root package name */
    private static final double f31619h = 0.008726646259971648d;

    /* renamed from: i, reason: collision with root package name */
    private static final double f31620i = 114.59155902616465d;

    private static int a(double d16) {
        return (int) ((d16 * f31617f) + 2.0037508E7d);
    }

    private static int b(int i16) {
        return i16 + f31616e;
    }

    private static double c(double d16) {
        return (d16 * 3.141592653589793d) / 180.0d;
    }

    private static int d(int i16) {
        return i16 - f31616e;
    }

    private static double e(int i16) {
        return (i16 - f31615d) / f31617f;
    }

    private static double f(int i16) {
        return (Math.atan(Math.exp(((i16 - f31616e) / f31617f) * 0.017453292519943295d)) * f31620i) - 90.0d;
    }

    private static int a(int i16) {
        return i16 + f31615d;
    }

    private static int b(double d16) {
        return (int) (((Math.log(Math.tan((d16 + 90.0d) * f31619h)) / 0.017453292519943295d) * f31617f) + 3.0240971E7d);
    }

    private static int c(int i16) {
        return i16 - f31615d;
    }

    private static Point d(GeoPoint geoPoint) {
        if (geoPoint == null) {
            throw new IllegalArgumentException("point is null");
        }
        double longitudeE6 = geoPoint.getLongitudeE6() / 1000000.0d;
        double dLog = Math.log(Math.tan(((geoPoint.getLatitudeE6() / 1000000.0d) + 90.0d) * f31619h)) / 0.01745329238474369d;
        Point point = new Point();
        point.x = (int) (((longitudeE6 + 180.0d) / 360.0d) * 2.68435456E8d);
        point.y = (int) (((180.0d - dLog) / 360.0d) * 2.68435456E8d);
        return point;
    }

    private static float a(GeoPoint geoPoint, GeoPoint geoPoint2) {
        if (geoPoint != null && geoPoint2 != null) {
            return (float) a(geoPoint.getLatitudeE6() / 1000000.0d, geoPoint.getLongitudeE6() / 1000000.0d, geoPoint2.getLatitudeE6() / 1000000.0d, geoPoint2.getLongitudeE6() / 1000000.0d);
        }
        throw new IllegalArgumentException("point is null");
    }

    private static void b(double d16, double d17, double d18, double d19, float[] fArr) {
        double d26;
        double d27;
        double d28 = (0.017453292519943295d * d19) - (d17 * 0.017453292519943295d);
        double dAtan = Math.atan(Math.tan(d16 * 0.017453292519943295d) * 0.996647189328169d);
        double dAtan2 = Math.atan(Math.tan(d18 * 0.017453292519943295d) * 0.996647189328169d);
        double dCos = Math.cos(dAtan);
        double dCos2 = Math.cos(dAtan2);
        double dSin = Math.sin(dAtan);
        double dSin2 = Math.sin(dAtan2);
        double d29 = dCos * dCos2;
        double d36 = dSin * dSin2;
        double d37 = d28;
        int i16 = 0;
        double dCos3 = 0.0d;
        double d38 = 0.0d;
        double dSin3 = 0.0d;
        double dAtan22 = 0.0d;
        double d39 = 0.0d;
        while (true) {
            if (i16 >= 20) {
                d26 = dSin;
                d27 = dSin2;
                break;
            }
            dCos3 = Math.cos(d37);
            dSin3 = Math.sin(d37);
            double d46 = dCos2 * dSin3;
            double d47 = (dCos * dSin2) - ((dSin * dCos2) * dCos3);
            d26 = dSin;
            double dSqrt = Math.sqrt((d46 * d46) + (d47 * d47));
            d27 = dSin2;
            double d48 = d36 + (d29 * dCos3);
            dAtan22 = Math.atan2(dSqrt, d48);
            double d49 = dSqrt == 0.0d ? 0.0d : (d29 * dSin3) / dSqrt;
            double d56 = 1.0d - (d49 * d49);
            double d57 = d56 == 0.0d ? 0.0d : d48 - ((d36 * 2.0d) / d56);
            double d58 = 0.006739496756586903d * d56;
            double d59 = ((d58 / 16384.0d) * (((((320.0d - (175.0d * d58)) * d58) - 768.0d) * d58) + 4096.0d)) + 1.0d;
            double d66 = (d58 / 1024.0d) * ((d58 * (((74.0d - (47.0d * d58)) * d58) - 128.0d)) + 256.0d);
            double d67 = 2.0955066698943685E-4d * d56 * (((4.0d - (d56 * 3.0d)) * 0.0033528106718309896d) + 4.0d);
            double d68 = d57 * d57;
            double d69 = d66 * dSqrt * (d57 + ((d66 / 4.0d) * ((((d68 * 2.0d) - 1.0d) * d48) - ((((d66 / 6.0d) * d57) * (((dSqrt * 4.0d) * dSqrt) - 3.0d)) * ((d68 * 4.0d) - 3.0d)))));
            double d76 = d28 + ((1.0d - d67) * 0.0033528106718309896d * d49 * (dAtan22 + (dSqrt * d67 * (d57 + (d67 * d48 * (((2.0d * d57) * d57) - 1.0d))))));
            if (Math.abs((d76 - d37) / d76) < 1.0E-12d) {
                d39 = d69;
                d38 = d59;
                break;
            }
            i16++;
            dSin = d26;
            dSin2 = d27;
            d39 = d69;
            d37 = d76;
            d38 = d59;
        }
        fArr[0] = (float) (d38 * 6356752.3142d * (dAtan22 - d39));
        if (fArr.length > 1) {
            double d77 = d27 * dCos;
            double d78 = d26;
            fArr[1] = (float) (((float) Math.atan2(dCos2 * dSin3, d77 - ((d78 * dCos2) * dCos3))) * 57.29577951308232d);
            if (fArr.length > 2) {
                fArr[2] = (float) (((float) Math.atan2(dCos * dSin3, ((-d78) * dCos2) + (d77 * dCos3))) * 57.29577951308232d);
            }
        }
    }

    private static Point c(GeoPoint geoPoint) {
        if (geoPoint != null) {
            return new Point(a(geoPoint.getLongitudeE6() / 1000000.0d) - f31615d, b(geoPoint.getLatitudeE6() / 1000000.0d) - f31616e);
        }
        throw new IllegalArgumentException("point is null");
    }

    private static Point c(int i16, int i17) {
        return new Point(a(i16 / 1000000.0d) - f31615d, b(i17 / 1000000.0d) - f31616e);
    }

    private static void a(double d16, double d17, double d18, double d19, float[] fArr) {
        Location.distanceBetween(d16, d17, d18, d19, fArr);
        fArr[0] = (float) a(d16, d17, d18, d19);
    }

    private static GeoPoint d(int i16, int i17) {
        return new GeoPoint((int) (Math.toDegrees((Math.atan(Math.exp(3.141592653589793d - (i17 / 4.272282972352698E7d))) - 0.7853981633974483d) * 2.0d) * 1000000.0d), (int) (Math.toDegrees((i16 / 4.272282972352698E7d) - 3.141592653589793d) * 1000000.0d));
    }

    private static double a(double d16, double d17, double d18, double d19) {
        double dC = c(d18 - d16);
        double dC2 = c(d19 - d17);
        double d26 = dC / 2.0d;
        double d27 = dC2 / 2.0d;
        double dSin = (Math.sin(d26) * Math.sin(d26)) + (Math.sin(d27) * Math.sin(d27) * Math.cos(c(d16)) * Math.cos(c(d18)));
        return Math.atan2(Math.sqrt(dSin), Math.sqrt(1.0d - dSin)) * 2.0d * 6371.0d * 1000.0d;
    }

    private static GeoPoint a(int i16, int i17) {
        return new GeoPoint((int) (f(i17) * 1000000.0d), (int) (e(i16) * 1000000.0d));
    }

    public static LatLng a(GeoPoint geoPoint) {
        if (geoPoint == null) {
            return null;
        }
        return new LatLng(geoPoint.getLatitudeE6() / 1000000.0d, geoPoint.getLongitudeE6() / 1000000.0d);
    }

    private static Point b(GeoPoint geoPoint) {
        if (geoPoint != null) {
            return new Point(a(geoPoint.getLongitudeE6() / 1000000.0d), b(geoPoint.getLatitudeE6() / 1000000.0d));
        }
        throw new IllegalArgumentException("point is null");
    }

    public static List<LatLng> a(List<GeoPoint> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<GeoPoint> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(a(it.next()));
        }
        return arrayList;
    }

    private static GeoPoint b(int i16, int i17) {
        return new GeoPoint((int) (f(i17 + f31616e) * 1000000.0d), (int) (e(i16 + f31615d) * 1000000.0d));
    }

    private static float b(GeoPoint geoPoint, GeoPoint geoPoint2) {
        if (geoPoint == null || geoPoint2 == null) {
            return 0.0f;
        }
        float[] fArr = new float[10];
        double latitudeE6 = geoPoint.getLatitudeE6() / 1000000.0d;
        double longitudeE6 = geoPoint.getLongitudeE6() / 1000000.0d;
        double latitudeE62 = geoPoint2.getLatitudeE6() / 1000000.0d;
        double longitudeE62 = geoPoint2.getLongitudeE6() / 1000000.0d;
        Location.distanceBetween(latitudeE6, longitudeE6, latitudeE62, longitudeE62, fArr);
        fArr[0] = (float) a(latitudeE6, longitudeE6, latitudeE62, longitudeE62);
        return fArr[1];
    }
}
