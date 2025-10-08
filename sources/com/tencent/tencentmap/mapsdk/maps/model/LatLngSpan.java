package com.tencent.tencentmap.mapsdk.maps.model;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes11.dex */
public class LatLngSpan implements Parcelable {
    public static final Parcelable.Creator<LatLngSpan> CREATOR = new Parcelable.Creator<LatLngSpan>() { // from class: com.tencent.tencentmap.mapsdk.maps.model.LatLngSpan.1
        private static LatLngSpan a(Parcel parcel) {
            return new LatLngSpan(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ LatLngSpan createFromParcel(Parcel parcel) {
            return new LatLngSpan(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ LatLngSpan[] newArray(int i16) {
            return new LatLngSpan[i16];
        }

        private static LatLngSpan[] a(int i16) {
            return new LatLngSpan[i16];
        }
    };
    private double mLatitudeSpan;
    private double mLongitudeSpan;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LatLngSpan) {
            LatLngSpan latLngSpan = (LatLngSpan) obj;
            if (this.mLongitudeSpan == latLngSpan.getLongitudeSpan() && this.mLatitudeSpan == latLngSpan.getLatitudeSpan()) {
                return true;
            }
        }
        return false;
    }

    public double getLatitudeSpan() {
        return this.mLatitudeSpan;
    }

    public double getLongitudeSpan() {
        return this.mLongitudeSpan;
    }

    public int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.mLatitudeSpan);
        int i16 = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.mLongitudeSpan);
        return (i16 * 31) + ((int) ((jDoubleToLongBits2 >>> 32) ^ jDoubleToLongBits2));
    }

    public void setLatitudeSpan(double d16) {
        this.mLatitudeSpan = d16;
    }

    public void setLongitudeSpan(double d16) {
        this.mLongitudeSpan = d16;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeDouble(this.mLatitudeSpan);
        parcel.writeDouble(this.mLongitudeSpan);
    }

    private LatLngSpan(Parcel parcel) {
        this.mLatitudeSpan = parcel.readDouble();
        this.mLongitudeSpan = parcel.readDouble();
    }

    public LatLngSpan(double d16, double d17) {
        this.mLatitudeSpan = d16;
        this.mLongitudeSpan = d17;
    }
}
