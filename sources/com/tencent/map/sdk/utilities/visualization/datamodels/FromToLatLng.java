package com.tencent.map.sdk.utilities.visualization.datamodels;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.tencentmap.mapsdk.maps.model.LatLng;

/* loaded from: classes11.dex */
public class FromToLatLng implements Parcelable {
    public static final Parcelable.Creator<FromToLatLng> CREATOR = new Parcelable.Creator<FromToLatLng>() { // from class: com.tencent.map.sdk.utilities.visualization.datamodels.FromToLatLng.1
        private static FromToLatLng a(Parcel parcel) {
            return new FromToLatLng(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ FromToLatLng createFromParcel(Parcel parcel) {
            return new FromToLatLng(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ FromToLatLng[] newArray(int i16) {
            return new FromToLatLng[i16];
        }

        private static FromToLatLng[] a(int i16) {
            return new FromToLatLng[i16];
        }
    };
    private static final double DEFAULT_ARC = 45.0d;
    private double mArc;
    private LatLng mEndPoint;
    private LatLng mStartPoint;

    public FromToLatLng(Parcel parcel) {
        this.mStartPoint = (LatLng) parcel.readParcelable(LatLng.class.getClassLoader());
        this.mEndPoint = (LatLng) parcel.readParcelable(LatLng.class.getClassLoader());
        this.mArc = parcel.readDouble();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof FromToLatLng)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        LatLng latLng = this.mStartPoint;
        if (latLng == null || this.mEndPoint == null) {
            FromToLatLng fromToLatLng = (FromToLatLng) obj;
            return fromToLatLng.mStartPoint == null && this.mArc == fromToLatLng.mArc;
        }
        FromToLatLng fromToLatLng2 = (FromToLatLng) obj;
        return latLng.equals(fromToLatLng2.mStartPoint) && this.mEndPoint.equals(fromToLatLng2.mEndPoint) && this.mArc == fromToLatLng2.mArc;
    }

    public double getArc() {
        return this.mArc;
    }

    public LatLng getEndPoint() {
        return this.mEndPoint;
    }

    public LatLng getStartPoint() {
        return this.mStartPoint;
    }

    public int hashCode() {
        LatLng latLng = this.mStartPoint;
        return (latLng == null || this.mEndPoint == null) ? (int) (this.mArc * 1000000.0d) : latLng.hashCode() + this.mEndPoint.hashCode() + ((int) (this.mArc * 1000000.0d));
    }

    public void setArc(double d16) {
        if (d16 <= 0.0d || d16 > 90.0d) {
            this.mArc = DEFAULT_ARC;
        } else {
            this.mArc = d16;
        }
    }

    public void setPoint(LatLng latLng, LatLng latLng2) {
        this.mStartPoint = latLng;
        this.mEndPoint = latLng2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeParcelable(this.mStartPoint, i16);
        parcel.writeParcelable(this.mEndPoint, i16);
        parcel.writeDouble(this.mArc);
    }

    private FromToLatLng(LatLng latLng, LatLng latLng2, double d16) {
        setPoint(latLng, latLng2);
        setArc(d16);
    }

    public FromToLatLng(LatLng latLng, LatLng latLng2) {
        this(latLng, latLng2, DEFAULT_ARC);
    }
}
