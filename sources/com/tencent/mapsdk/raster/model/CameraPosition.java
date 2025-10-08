package com.tencent.mapsdk.raster.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;

/* loaded from: classes11.dex */
public final class CameraPosition implements Parcelable {
    public static final Parcelable.Creator<CameraPosition> CREATOR = new Parcelable.Creator<CameraPosition>() { // from class: com.tencent.mapsdk.raster.model.CameraPosition.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CameraPosition createFromParcel(Parcel parcel) {
            return new CameraPosition(new LatLng(parcel.readFloat(), parcel.readFloat()), parcel.readFloat(), parcel.readFloat(), parcel.readFloat());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CameraPosition[] newArray(int i16) {
            return new CameraPosition[i16];
        }
    };
    private static final int EMPTY_ZOOMLEVEL = -1;
    private float bearing;
    private float skew;
    private final LatLng target;
    private float zoom;

    public CameraPosition(LatLng latLng, float f16) {
        this(latLng, f16, 0.0f, 0.0f);
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final CameraPosition fromLatLngZoom(LatLng latLng, float f16) {
        return new CameraPosition(latLng, f16);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CameraPosition)) {
            return false;
        }
        CameraPosition cameraPosition = (CameraPosition) obj;
        return getTarget().equals(cameraPosition.getTarget()) && Float.floatToIntBits(getZoom()) == Float.floatToIntBits(cameraPosition.getZoom());
    }

    public float getBearing() {
        return this.bearing;
    }

    public float getSkew() {
        return this.skew;
    }

    public LatLng getTarget() {
        return this.target;
    }

    public float getZoom() {
        return this.zoom;
    }

    public int hashCode() {
        return super.hashCode();
    }

    public String toString() {
        return "target" + this.target + V2TXJSAdapterConstants.PUSHER_KEY_ZOOM + this.zoom;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeFloat((float) this.target.getLatitude());
        parcel.writeFloat((float) this.target.getLongitude());
        parcel.writeFloat(this.zoom);
        parcel.writeFloat(this.skew);
        parcel.writeFloat(this.bearing);
    }

    public CameraPosition(LatLng latLng, float f16, float f17, float f18) {
        this.target = latLng;
        this.zoom = f16;
        this.skew = f17;
        this.bearing = f18;
    }

    public static Builder builder(CameraPosition cameraPosition) {
        return new Builder(cameraPosition);
    }

    public static final class Builder {
        private LatLng target;
        private float zoom = -1.0f;
        private float skew = 0.0f;
        private float bearing = 0.0f;

        public Builder() {
        }

        public Builder bearing(float f16) {
            this.bearing = f16;
            return this;
        }

        public CameraPosition build() {
            return new CameraPosition(this.target, this.zoom, this.skew, this.bearing);
        }

        public Builder skew(float f16) {
            this.skew = f16;
            return this;
        }

        public Builder target(LatLng latLng) {
            this.target = latLng;
            return this;
        }

        public Builder zoom(float f16) {
            this.zoom = f16;
            return this;
        }

        public Builder(CameraPosition cameraPosition) {
            target(cameraPosition.getTarget()).zoom(cameraPosition.getZoom());
        }
    }
}
