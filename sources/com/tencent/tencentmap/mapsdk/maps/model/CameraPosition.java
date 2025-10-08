package com.tencent.tencentmap.mapsdk.maps.model;

/* loaded from: classes11.dex */
public final class CameraPosition {
    public final float bearing;
    public LatLng target;
    public final float tilt;
    public final float zoom;

    public CameraPosition(int i16, LatLng latLng, float f16, float f17, float f18) {
        this.target = latLng;
        this.zoom = f16;
        this.tilt = f17;
        this.bearing = f18;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final CameraPosition fromLatLngZoom(LatLng latLng, float f16) {
        return new CameraPosition(latLng, f16, 0.0f, 0.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CameraPosition)) {
            return false;
        }
        CameraPosition cameraPosition = (CameraPosition) obj;
        return this.target.equals(cameraPosition.target) && Float.floatToIntBits(this.zoom) == Float.floatToIntBits(cameraPosition.zoom) && Float.floatToIntBits(this.tilt) == Float.floatToIntBits(cameraPosition.tilt) && Float.floatToIntBits(this.bearing) == Float.floatToIntBits(cameraPosition.bearing);
    }

    public final String toString() {
        return "latlng:" + this.target.latitude + "," + this.target.longitude + ",zoom:" + this.zoom + ",tilt=" + this.tilt + ",bearing:" + this.bearing;
    }

    public static Builder builder(CameraPosition cameraPosition) {
        return new Builder(cameraPosition);
    }

    public static final class Builder {

        /* renamed from: p, reason: collision with root package name */
        private LatLng f201962p;

        /* renamed from: q, reason: collision with root package name */
        private float f201963q;

        /* renamed from: r, reason: collision with root package name */
        private float f201964r;

        /* renamed from: s, reason: collision with root package name */
        private float f201965s;

        public Builder() {
            this.f201964r = Float.MIN_VALUE;
            this.f201965s = Float.MIN_VALUE;
        }

        public final Builder bearing(float f16) {
            this.f201965s = f16;
            return this;
        }

        public final CameraPosition build() {
            return new CameraPosition(this.f201962p, this.f201963q, this.f201964r, this.f201965s);
        }

        public final Builder target(LatLng latLng) {
            this.f201962p = latLng;
            return this;
        }

        public final Builder tilt(float f16) {
            this.f201964r = f16;
            return this;
        }

        public final Builder zoom(float f16) {
            this.f201963q = f16;
            return this;
        }

        public Builder(CameraPosition cameraPosition) {
            this.f201964r = Float.MIN_VALUE;
            this.f201965s = Float.MIN_VALUE;
            this.f201962p = cameraPosition.target;
            this.f201963q = cameraPosition.zoom;
            this.f201964r = cameraPosition.tilt;
            this.f201965s = cameraPosition.bearing;
        }
    }

    public CameraPosition(double d16, double d17, float f16, float f17, float f18) {
        this(new LatLng(d16, d17), f16, f18, f17);
    }

    public CameraPosition(LatLng latLng, float f16, float f17, float f18) {
        this(1, latLng, f16, f17, f18);
    }
}
