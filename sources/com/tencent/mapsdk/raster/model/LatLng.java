package com.tencent.mapsdk.raster.model;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

/* loaded from: classes11.dex */
public final class LatLng implements Cloneable {

    /* renamed from: df, reason: collision with root package name */
    private static DecimalFormat f33906df = new DecimalFormat("0.000000", new DecimalFormatSymbols(Locale.US));
    private final double latitude;
    private final double longitude;

    public LatLng(double d16, double d17) {
        if (-180.0d > d17 || d17 >= 180.0d) {
            this.longitude = parseDouble(((((d17 - 180.0d) % 360.0d) + 360.0d) % 360.0d) - 180.0d);
        } else {
            this.longitude = parseDouble(d17);
        }
        this.latitude = parseDouble(Math.max(-85.0d, Math.min(85.0d, d16)));
    }

    private static double parseDouble(double d16) {
        return Double.parseDouble(f33906df.format(d16));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LatLng)) {
            return false;
        }
        LatLng latLng = (LatLng) obj;
        return Double.doubleToLongBits(this.latitude) == Double.doubleToLongBits(latLng.latitude) && Double.doubleToLongBits(this.longitude) == Double.doubleToLongBits(latLng.longitude);
    }

    public double getLatitude() {
        return this.latitude;
    }

    public double getLongitude() {
        return this.longitude;
    }

    public int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.latitude);
        int i16 = ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32))) + 31;
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.longitude);
        return (i16 * 31) + ((int) ((jDoubleToLongBits2 >>> 32) ^ jDoubleToLongBits2));
    }

    public String toString() {
        return "lat/lng: (" + this.latitude + "," + this.longitude + ")";
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public LatLng m42clone() {
        return new LatLng(this.latitude, this.longitude);
    }
}
