package com.tencent.map.sdk.utilities.visualization.datamodels;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.tencentmap.mapsdk.maps.model.LatLng;

/* loaded from: classes11.dex */
public class TimeLatLng implements Parcelable {
    public static final Parcelable.Creator<TimeLatLng> CREATOR = new Parcelable.Creator<TimeLatLng>() { // from class: com.tencent.map.sdk.utilities.visualization.datamodels.TimeLatLng.1
        private static TimeLatLng a(Parcel parcel) {
            return new TimeLatLng(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ TimeLatLng createFromParcel(Parcel parcel) {
            return new TimeLatLng(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ TimeLatLng[] newArray(int i16) {
            return new TimeLatLng[i16];
        }

        private static TimeLatLng[] a(int i16) {
            return new TimeLatLng[i16];
        }
    };
    private static final int DEFAULT_TIME = 0;
    private LatLng mPoint;
    private int mTime;

    public TimeLatLng(Parcel parcel) {
        this.mPoint = (LatLng) parcel.readParcelable(LatLng.class.getClassLoader());
        this.mTime = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof TimeLatLng)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        LatLng latLng = this.mPoint;
        if (latLng != null) {
            TimeLatLng timeLatLng = (TimeLatLng) obj;
            return latLng.equals(timeLatLng.mPoint) && this.mTime == timeLatLng.mTime;
        }
        TimeLatLng timeLatLng2 = (TimeLatLng) obj;
        return timeLatLng2.mPoint == null && this.mTime == timeLatLng2.mTime;
    }

    public LatLng getPoint() {
        return this.mPoint;
    }

    public int getTime() {
        return this.mTime;
    }

    public int hashCode() {
        LatLng latLng = this.mPoint;
        return latLng != null ? latLng.hashCode() + ((int) (this.mTime * 1000000.0d)) : (int) (this.mTime * 1000000.0d);
    }

    public void setPoint(LatLng latLng) {
        this.mPoint = latLng;
    }

    public void setTime(int i16) {
        if (i16 >= 0) {
            this.mTime = i16;
        } else {
            this.mTime = 0;
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeParcelable(this.mPoint, i16);
        parcel.writeInt(this.mTime);
    }

    public TimeLatLng(LatLng latLng, int i16) {
        setPoint(latLng);
        setTime(i16);
    }

    public TimeLatLng(LatLng latLng) {
        this(latLng, 0);
    }
}
