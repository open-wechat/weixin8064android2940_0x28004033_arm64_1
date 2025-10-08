package com.tencent.tencentmap.mapsdk.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.tencentmap.mapsdk.maps.exception.InvalidLatLngBoundsException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class LatLngBounds implements Parcelable {
    public static final Parcelable.Creator<LatLngBounds> CREATOR = new Parcelable.Creator<LatLngBounds>() { // from class: com.tencent.tencentmap.mapsdk.maps.model.LatLngBounds.1
        private static LatLngBounds a(Parcel parcel) {
            return LatLngBounds.readFromParcel(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ LatLngBounds createFromParcel(Parcel parcel) {
            return LatLngBounds.readFromParcel(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ LatLngBounds[] newArray(int i16) {
            return new LatLngBounds[i16];
        }

        private static LatLngBounds[] a(int i16) {
            return new LatLngBounds[i16];
        }
    };
    private final double latitudeNorth;
    private final double latitudeSouth;
    private final double longitudeEast;
    private final double longitudeWest;
    public final LatLng northeast;
    public final LatLng southwest;

    public static final class Builder {
        private final List<LatLng> latLngList = new ArrayList();

        public final LatLngBounds build() {
            if (this.latLngList.size() >= 2) {
                return LatLngBounds.fromLatLngs(this.latLngList);
            }
            throw new InvalidLatLngBoundsException(this.latLngList.size());
        }

        public final Builder include(List<LatLng> list) {
            this.latLngList.addAll(list);
            return this;
        }

        public final Builder include(LatLng latLng) {
            this.latLngList.add(latLng);
            return this;
        }
    }

    public LatLngBounds(double d16, double d17, double d18, double d19) {
        this.latitudeNorth = d16;
        this.longitudeEast = d17;
        this.latitudeSouth = d18;
        this.longitudeWest = d19;
        this.northeast = new LatLng(d16, d17);
        this.southwest = new LatLng(d18, d19);
    }

    public static Builder builder() {
        return new Builder();
    }

    private static void checkParams(double d16, double d17, double d18, double d19) {
        if (Double.isNaN(d16) || Double.isNaN(d18)) {
            throw new IllegalArgumentException("latitude must not be NaN");
        }
        if (Double.isNaN(d17) || Double.isNaN(d19)) {
            throw new IllegalArgumentException("longitude must not be NaN");
        }
        if (Double.isInfinite(d17) || Double.isInfinite(d19)) {
            throw new IllegalArgumentException("longitude must not be infinite");
        }
        if (d16 > 90.0d || d16 < -90.0d || d18 > 90.0d || d18 < -90.0d) {
            throw new IllegalArgumentException("latitude must be between -90 and 90");
        }
        if (d16 < d18) {
            throw new IllegalArgumentException("latNorth cannot be less than latSouth");
        }
        if (d17 < d19) {
            throw new IllegalArgumentException("lonEast cannot be less than lonWest");
        }
    }

    private boolean containsLatitude(double d16) {
        return d16 <= this.latitudeNorth && d16 >= this.latitudeSouth;
    }

    private boolean containsLongitude(double d16) {
        return d16 <= this.longitudeEast && d16 >= this.longitudeWest;
    }

    public static LatLngBounds from(double d16, double d17, double d18, double d19) {
        checkParams(d16, d17, d18, d19);
        return new LatLngBounds(d16, d17, d18, d19);
    }

    public static LatLngBounds fromLatLngs(List<? extends LatLng> list) {
        double dMin = Double.MAX_VALUE;
        double dMin2 = 90.0d;
        double dMax = -90.0d;
        double dMax2 = -1.7976931348623157E308d;
        for (LatLng latLng : list) {
            if (latLng != null) {
                double latitude = latLng.getLatitude();
                double longitude = latLng.getLongitude();
                dMin2 = Math.min(dMin2, latitude);
                dMin = Math.min(dMin, longitude);
                dMax = Math.max(dMax, latitude);
                dMax2 = Math.max(dMax2, longitude);
            }
        }
        return new LatLngBounds(dMax, dMax2, dMin2, dMin);
    }

    private LatLngBounds intersectNoParamCheck(double d16, double d17, double d18, double d19) {
        double dMax = Math.max(this.longitudeWest, d19);
        double dMin = Math.min(this.longitudeEast, d17);
        if (dMin < dMax) {
            return null;
        }
        double dMax2 = Math.max(this.latitudeSouth, d18);
        double dMin2 = Math.min(this.latitudeNorth, d16);
        if (dMin2 >= dMax2) {
            return new LatLngBounds(dMin2, dMin, dMax2, dMax);
        }
        return null;
    }

    private static double lat_(int i16, int i17) {
        double dPow = 3.141592653589793d - ((i17 * 6.283185307179586d) / Math.pow(2.0d, i16));
        return Math.toDegrees(Math.atan((Math.exp(dPow) - Math.exp(-dPow)) * 0.5d));
    }

    private static double lon_(int i16, int i17) {
        return ((i17 / Math.pow(2.0d, i16)) * 360.0d) - 180.0d;
    }

    public static LatLngBounds readFromParcel(Parcel parcel) {
        return new LatLngBounds(parcel.readDouble(), parcel.readDouble(), parcel.readDouble(), parcel.readDouble());
    }

    private LatLngBounds unionNoParamCheck(double d16, double d17, double d18, double d19) {
        double d26 = this.latitudeNorth;
        double d27 = d26 < d16 ? d16 : d26;
        double d28 = this.longitudeEast;
        if (d28 < d17) {
            d28 = d17;
        }
        double d29 = this.latitudeSouth;
        if (d29 > d18) {
            d29 = d18;
        }
        double d36 = this.longitudeWest;
        if (d36 > d19) {
            d36 = d19;
        }
        return new LatLngBounds(d27, d28, d29, d36);
    }

    public static LatLngBounds world() {
        return from(90.0d, 180.0d, -90.0d, -180.0d);
    }

    public boolean contains(LatLng latLng) {
        return containsLatitude(latLng.getLatitude()) && containsLongitude(latLng.getLongitude());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LatLngBounds) {
            LatLngBounds latLngBounds = (LatLngBounds) obj;
            if (this.latitudeNorth == latLngBounds.getLatNorth() && this.latitudeSouth == latLngBounds.getLatSouth() && this.longitudeEast == latLngBounds.getLonEast() && this.longitudeWest == latLngBounds.getLonWest()) {
                return true;
            }
        }
        return false;
    }

    public LatLng getCenter() {
        return new LatLng((this.latitudeNorth + this.latitudeSouth) / 2.0d, (this.longitudeEast + this.longitudeWest) / 2.0d);
    }

    public double getLatNorth() {
        return this.latitudeNorth;
    }

    public double getLatSouth() {
        return this.latitudeSouth;
    }

    public double getLatitudeSpan() {
        return Math.abs(this.latitudeNorth - this.latitudeSouth);
    }

    public double getLonEast() {
        return this.longitudeEast;
    }

    public double getLonWest() {
        return this.longitudeWest;
    }

    public double getLongitudeSpan() {
        return Math.abs(this.longitudeEast - this.longitudeWest);
    }

    public LatLng getNorthEast() {
        return new LatLng(this.latitudeNorth, this.longitudeEast);
    }

    public LatLng getNorthWest() {
        return new LatLng(this.latitudeNorth, this.longitudeWest);
    }

    public LatLng getSouthEast() {
        return new LatLng(this.latitudeSouth, this.longitudeEast);
    }

    public LatLng getSouthWest() {
        return new LatLng(this.latitudeSouth, this.longitudeWest);
    }

    public LatLngSpan getSpan() {
        return new LatLngSpan(getLatitudeSpan(), getLongitudeSpan());
    }

    public int hashCode() {
        return (int) (this.latitudeNorth + 90.0d + ((this.latitudeSouth + 90.0d) * 1000.0d) + ((this.longitudeEast + 180.0d) * 1000000.0d) + ((this.longitudeWest + 180.0d) * 1.0E9d));
    }

    public LatLngBounds include(LatLng latLng) {
        return new Builder().include(getNorthEast()).include(getSouthWest()).include(latLng).build();
    }

    public LatLngBounds including(LatLng latLng) {
        return include(latLng);
    }

    public LatLngBounds intersect(LatLngBounds latLngBounds) {
        return intersectNoParamCheck(latLngBounds.getLatNorth(), latLngBounds.getLonEast(), latLngBounds.getLatSouth(), latLngBounds.getLonWest());
    }

    public boolean isEmptySpan() {
        return getLongitudeSpan() == 0.0d || getLatitudeSpan() == 0.0d;
    }

    public LatLng[] toLatLngs() {
        return new LatLng[]{getNorthEast(), getSouthWest()};
    }

    public String toString() {
        return "N:" + this.latitudeNorth + "; E:" + this.longitudeEast + "; S:" + this.latitudeSouth + "; W:" + this.longitudeWest;
    }

    public LatLngBounds union(LatLngBounds latLngBounds) {
        return unionNoParamCheck(latLngBounds.getLatNorth(), latLngBounds.getLonEast(), latLngBounds.getLatSouth(), latLngBounds.getLonWest());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeDouble(this.latitudeNorth);
        parcel.writeDouble(this.longitudeEast);
        parcel.writeDouble(this.latitudeSouth);
        parcel.writeDouble(this.longitudeWest);
    }

    public LatLngBounds intersect(double d16, double d17, double d18, double d19) {
        checkParams(d16, d17, d18, d19);
        return intersectNoParamCheck(d16, d17, d18, d19);
    }

    public static LatLngBounds from(int i16, int i17, int i18) {
        return new LatLngBounds(lat_(i16, i18), lon_(i16, i17 + 1), lat_(i16, i18 + 1), lon_(i16, i17));
    }

    public boolean contains(LatLngBounds latLngBounds) {
        return contains(latLngBounds.getNorthEast()) && contains(latLngBounds.getSouthWest());
    }

    public LatLngBounds union(double d16, double d17, double d18, double d19) {
        checkParams(d16, d17, d18, d19);
        return unionNoParamCheck(d16, d17, d18, d19);
    }

    public LatLngBounds(LatLng latLng, LatLng latLng2) {
        LatLngBounds latLngBoundsBuild = builder().include(latLng).include(latLng2).build();
        this.latitudeNorth = latLngBoundsBuild.latitudeNorth;
        this.latitudeSouth = latLngBoundsBuild.latitudeSouth;
        this.longitudeEast = latLngBoundsBuild.longitudeEast;
        this.longitudeWest = latLngBoundsBuild.longitudeWest;
        this.northeast = latLngBoundsBuild.northeast;
        this.southwest = latLngBoundsBuild.southwest;
    }
}
