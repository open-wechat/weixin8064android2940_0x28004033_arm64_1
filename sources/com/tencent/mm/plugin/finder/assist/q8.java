package com.tencent.mm.plugin.finder.assist;

import android.media.ExifInterface;

/* loaded from: classes9.dex */
public final class q8 {

    /* renamed from: a, reason: collision with root package name */
    public final String f97019a;

    /* renamed from: b, reason: collision with root package name */
    public final Float f97020b;

    /* renamed from: c, reason: collision with root package name */
    public final Float f97021c;

    public q8(ExifInterface exif) {
        kotlin.jvm.internal.o.g(exif, "exif");
        this.f97019a = "Finder.GeoDegree";
        String attribute = exif.getAttribute(androidx.exifinterface.media.ExifInterface.TAG_GPS_LATITUDE);
        String attribute2 = exif.getAttribute(androidx.exifinterface.media.ExifInterface.TAG_GPS_LATITUDE_REF);
        String attribute3 = exif.getAttribute(androidx.exifinterface.media.ExifInterface.TAG_GPS_LONGITUDE);
        String attribute4 = exif.getAttribute(androidx.exifinterface.media.ExifInterface.TAG_GPS_LONGITUDE_REF);
        if (attribute == null || attribute2 == null || attribute3 == null || attribute4 == null) {
            return;
        }
        if (kotlin.jvm.internal.o.b(attribute2, "N")) {
            this.f97020b = a(attribute);
        } else {
            Float fA = a(attribute);
            kotlin.jvm.internal.o.d(fA);
            this.f97020b = Float.valueOf(0 - fA.floatValue());
        }
        if (kotlin.jvm.internal.o.b(attribute4, androidx.exifinterface.media.ExifInterface.LONGITUDE_EAST)) {
            this.f97021c = a(attribute3);
            return;
        }
        Float fA2 = a(attribute3);
        kotlin.jvm.internal.o.d(fA2);
        this.f97021c = Float.valueOf(0 - fA2.floatValue());
    }

    public final Float a(String str) {
        try {
            String[] strArr = (String[]) new wk5.t(",").e(str, 3).toArray(new String[0]);
            String[] strArr2 = (String[]) new wk5.t("/").e(strArr[0], 2).toArray(new String[0]);
            double d16 = Double.parseDouble(strArr2[0]) / Double.parseDouble(strArr2[1]);
            String[] strArr3 = (String[]) new wk5.t("/").e(strArr[1], 2).toArray(new String[0]);
            double d17 = Double.parseDouble(strArr3[0]) / Double.parseDouble(strArr3[1]);
            String[] strArr4 = (String[]) new wk5.t("/").e(strArr[2], 2).toArray(new String[0]);
            return Float.valueOf((float) (d16 + (d17 / 60) + ((Double.parseDouble(strArr4[0]) / Double.parseDouble(strArr4[1])) / 3600)));
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n(this.f97019a, th6, "convertToDegree", new Object[0]);
            return null;
        }
    }

    public String toString() {
        return this.f97020b + ", " + this.f97021c;
    }
}
