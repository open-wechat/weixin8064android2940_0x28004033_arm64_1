package com.tencent.mapsdk.internal;

import com.tencent.tencentmap.mapsdk.maps.model.LatLng;
import com.tencent.tencentmap.mapsdk.maps.model.LatLngBounds;
import java.util.List;

/* loaded from: classes11.dex */
public final class lf {

    /* renamed from: a, reason: collision with root package name */
    public static double f31727a = 6378137.0d;

    /* renamed from: b, reason: collision with root package name */
    public static final double f31728b = 111319.49079327357d;

    /* renamed from: c, reason: collision with root package name */
    public static final double f31729c = 0.017453292519943295d;

    /* renamed from: d, reason: collision with root package name */
    private static final double f31730d = 6378137.0d * 6.283185307179586d;

    /* renamed from: e, reason: collision with root package name */
    private static final double f31731e = 0.017453292519943295d;

    /* renamed from: f, reason: collision with root package name */
    private static final double f31732f = 2.68435456E8d;

    public static boolean a(LatLng latLng, List<LatLng> list, double d16) {
        long j16;
        double dAbs;
        List<LatLng> list2 = list;
        if (latLng == null || list2 == null || list.size() == 0 || d16 <= 0.0d) {
            return false;
        }
        double d17 = d16 / 2.0d;
        LatLngBounds latLngBoundsBuild = LatLngBounds.builder().include(list2).build();
        double lonEast = latLngBoundsBuild.getLonEast() + d16;
        if (LatLngBounds.from(latLngBoundsBuild.getLatNorth() + d16, lonEast, latLngBoundsBuild.getLatSouth() - d16, latLngBoundsBuild.getLonWest() - d16).contains(latLng)) {
            int i16 = 0;
            while (i16 < list.size() - 1) {
                a aVarA = a.a(list2.get(i16));
                int i17 = i16 + 1;
                a aVarA2 = a.a(list2.get(i17));
                a aVarA3 = a.a(latLng);
                a aVar = new a();
                aVar.f31733a = aVarA2.f31733a - aVarA.f31733a;
                aVar.f31734b = aVarA2.f31734b - aVarA.f31734b;
                a aVar2 = new a();
                aVar2.f31733a = aVarA3.f31733a - aVarA2.f31733a;
                aVar2.f31734b = aVarA3.f31734b - aVarA2.f31734b;
                a aVar3 = new a();
                double d18 = aVarA3.f31733a - aVarA.f31733a;
                aVar3.f31733a = d18;
                double d19 = aVarA3.f31734b - aVarA.f31734b;
                aVar3.f31734b = d19;
                double d26 = aVar.f31733a;
                double d27 = aVar2.f31733a * d26;
                double d28 = d17;
                double d29 = aVar.f31734b;
                double d36 = (d26 * d18) + (d29 * d19);
                if (d27 + (aVar2.f31734b * d29) > 0.0d) {
                    double d37 = aVarA3.f31734b - aVarA2.f31734b;
                    double d38 = aVarA3.f31733a - aVarA2.f31733a;
                    dAbs = Math.sqrt((d38 * d38) + (d37 * d37));
                    j16 = 0;
                } else {
                    j16 = 0;
                    if (d36 < 0.0d) {
                        double d39 = aVarA3.f31734b - aVarA.f31734b;
                        double d46 = aVarA3.f31733a - aVarA.f31733a;
                        dAbs = Math.sqrt((d46 * d46) + (d39 * d39));
                    } else {
                        dAbs = Math.abs((d26 * d19) - (d29 * d18)) / Math.sqrt((d26 * d26) + (d29 * d29));
                    }
                }
                if (dAbs <= d28) {
                    return true;
                }
                list2 = list;
                d17 = d28;
                i16 = i17;
            }
        }
        return false;
    }

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        double f31733a;

        /* renamed from: b, reason: collision with root package name */
        double f31734b;

        private a(double d16, double d17) {
            this.f31733a = d16;
            this.f31734b = d17;
        }

        public static a a(LatLng latLng) {
            return new a(latLng.x(), latLng.y());
        }

        public a() {
        }
    }

    private static LatLngBounds a(LatLngBounds latLngBounds, double d16) {
        double lonEast = latLngBounds.getLonEast() + d16;
        return LatLngBounds.from(latLngBounds.getLatNorth() + d16, lonEast, latLngBounds.getLatSouth() - d16, latLngBounds.getLonWest() - d16);
    }

    public static double a(double d16, double d17) {
        return (d16 * (f31732f / f31730d)) / Math.cos(d17 * 0.017453292519943295d);
    }

    public static double a(List<LatLng> list) {
        double dCos = 0.0d;
        if (list == null || list.size() < 3) {
            return 0.0d;
        }
        int size = list.size();
        int i16 = 0;
        while (i16 < size) {
            LatLng latLng = list.get(i16);
            i16++;
            LatLng latLng2 = list.get(i16 % size);
            double dCos2 = latLng.longitude * 111319.49079327357d * Math.cos(latLng.latitude * 0.017453292519943295d);
            double d16 = latLng.latitude * 111319.49079327357d;
            dCos += (dCos2 * (latLng2.latitude * 111319.49079327357d)) - (((latLng2.longitude * 111319.49079327357d) * Math.cos(latLng2.latitude * 0.017453292519943295d)) * d16);
        }
        return Math.abs(dCos / 2.0d);
    }

    private static double a(a aVar, a aVar2, a aVar3) {
        a aVar4 = new a();
        aVar4.f31733a = aVar2.f31733a - aVar.f31733a;
        aVar4.f31734b = aVar2.f31734b - aVar.f31734b;
        a aVar5 = new a();
        aVar5.f31733a = aVar3.f31733a - aVar2.f31733a;
        aVar5.f31734b = aVar3.f31734b - aVar2.f31734b;
        a aVar6 = new a();
        double d16 = aVar3.f31733a - aVar.f31733a;
        aVar6.f31733a = d16;
        double d17 = aVar3.f31734b - aVar.f31734b;
        aVar6.f31734b = d17;
        double d18 = aVar4.f31733a;
        double d19 = aVar5.f31733a * d18;
        double d26 = aVar4.f31734b;
        double d27 = (d18 * d16) + (d26 * d17);
        if (d19 + (aVar5.f31734b * d26) > 0.0d) {
            double d28 = aVar3.f31734b - aVar2.f31734b;
            double d29 = aVar3.f31733a - aVar2.f31733a;
            return Math.sqrt((d29 * d29) + (d28 * d28));
        }
        if (d27 < 0.0d) {
            double d36 = aVar3.f31734b - aVar.f31734b;
            double d37 = aVar3.f31733a - aVar.f31733a;
            return Math.sqrt((d37 * d37) + (d36 * d36));
        }
        return Math.abs((d18 * d17) - (d26 * d16)) / Math.sqrt((d18 * d18) + (d26 * d26));
    }
}
