package com.tencent.mapsdk.internal;

import com.tencent.map.lib.models.GeoPoint;
import java.util.List;

/* loaded from: classes11.dex */
public final class ld {
    private static double a(int i16, int i17, int i18, float f16) {
        double d16 = 1.0d - f16;
        return (d16 * d16 * i16) + (2.0f * f16 * d16 * i17) + (f16 * f16 * i18);
    }

    private static float a(int i16, int i17, int i18, int i19, float f16) {
        float f17 = (i17 - i16) * 3.0f;
        float f18 = ((i18 - i17) * 3.0f) - f17;
        float f19 = ((i19 - i16) - f17) - f18;
        float f26 = f16 * f16;
        return (f19 * f26 * f16) + (f18 * f26) + (f17 * f16) + i16;
    }

    private static int a(List<GeoPoint> list, int[] iArr, ey eyVar) {
        int size;
        int i16 = 0;
        if (list == null || (size = list.size()) < 2) {
            return 0;
        }
        int i17 = 0;
        while (i16 < size - 1) {
            GeoPoint geoPoint = list.get(i16);
            int i18 = i16 + 1;
            GeoPoint geoPoint2 = list.get(i18);
            fu fuVarA = eyVar.a(geoPoint);
            fu fuVarA2 = eyVar.a(geoPoint2);
            double d16 = fuVarA2.f30905a - fuVarA.f30905a;
            double d17 = fuVarA2.f30906b - fuVarA.f30906b;
            int iSqrt = (int) Math.sqrt((d16 * d16) + (d17 * d17));
            int iMax = iSqrt / Math.max(4, (iSqrt / 500) * 4);
            iArr[i16] = iMax;
            i17 += iMax;
            i16 = i18;
        }
        return i17;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.util.List<com.tencent.map.lib.models.GeoPoint> a(java.util.List<com.tencent.map.lib.models.GeoPoint> r16, int r17) {
        /*
            Method dump skipped, instructions count: 296
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.internal.ld.a(java.util.List, int):java.util.List");
    }

    private static GeoPoint a(List<GeoPoint> list, float f16) {
        int size;
        if (list == null || list.isEmpty() || !((size = list.size()) == 3 || size == 4)) {
            return null;
        }
        if (size == 3) {
            GeoPoint geoPoint = list.get(0);
            GeoPoint geoPoint2 = list.get(1);
            GeoPoint geoPoint3 = list.get(2);
            if (geoPoint == null || geoPoint2 == null || geoPoint3 == null) {
                return null;
            }
            return new GeoPoint((int) a(geoPoint.getLatitudeE6(), geoPoint2.getLatitudeE6(), geoPoint3.getLatitudeE6(), f16), (int) a(geoPoint.getLongitudeE6(), geoPoint2.getLongitudeE6(), geoPoint3.getLongitudeE6(), f16));
        }
        GeoPoint geoPoint4 = list.get(0);
        GeoPoint geoPoint5 = list.get(1);
        GeoPoint geoPoint6 = list.get(2);
        GeoPoint geoPoint7 = list.get(3);
        if (geoPoint4 != null && geoPoint5 != null && geoPoint6 != null && geoPoint7 != null) {
            return new GeoPoint((int) a(geoPoint4.getLatitudeE6(), geoPoint5.getLatitudeE6(), geoPoint6.getLatitudeE6(), geoPoint7.getLatitudeE6(), f16), (int) a(geoPoint4.getLongitudeE6(), geoPoint5.getLongitudeE6(), geoPoint6.getLongitudeE6(), geoPoint7.getLongitudeE6(), f16));
        }
        return null;
    }

    private static double a(fu fuVar, fu fuVar2) {
        double d16 = fuVar2.f30905a - fuVar.f30905a;
        double d17 = fuVar2.f30906b - fuVar.f30906b;
        return Math.sqrt((d16 * d16) + (d17 * d17));
    }
}
