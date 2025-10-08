package com.tencent.mapsdk.internal;

import android.view.animation.Interpolator;
import com.tencent.map.lib.models.GeoPoint;
import com.tencent.mapsdk.internal.im;

/* loaded from: classes11.dex */
public final class ir extends im {

    /* renamed from: i, reason: collision with root package name */
    private GeoPoint f31361i = null;

    /* renamed from: j, reason: collision with root package name */
    private GeoPoint f31362j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f31363k;

    public ir(GeoPoint geoPoint) {
        this.f31362j = null;
        this.f31363k = false;
        if (geoPoint != null) {
            this.f31362j = new GeoPoint(geoPoint.getLatitudeE6(), geoPoint.getLongitudeE6());
            this.f31363k = true;
        }
    }

    @Override // com.tencent.mapsdk.internal.im
    public final void a(float f16, Interpolator interpolator) {
        GeoPoint geoPoint = this.f31362j;
        if (geoPoint == null || this.f31361i == null) {
            return;
        }
        int latitudeE6 = geoPoint.getLatitudeE6() - this.f31361i.getLatitudeE6();
        int longitudeE6 = this.f31362j.getLongitudeE6() - this.f31361i.getLongitudeE6();
        float interpolation = interpolator.getInterpolation(f16);
        int latitudeE62 = this.f31361i.getLatitudeE6() + ((int) (latitudeE6 * interpolation));
        int longitudeE62 = this.f31361i.getLongitudeE6() + ((int) (longitudeE6 * interpolation));
        if (1.0f - f16 < 1.0E-4d) {
            latitudeE62 = this.f31362j.getLatitudeE6();
            longitudeE62 = this.f31362j.getLongitudeE6();
        }
        im.b bVar = this.f31348h;
        if (bVar != null) {
            bVar.a(latitudeE62, longitudeE62);
        }
    }

    @Override // com.tencent.mapsdk.internal.im
    public final boolean a(GeoPoint geoPoint, GeoPoint geoPoint2) {
        if (!super.a((GeoPoint) null, (GeoPoint) null)) {
            return false;
        }
        if (geoPoint != null) {
            this.f31361i = new GeoPoint(geoPoint.getLatitudeE6(), geoPoint.getLongitudeE6());
        }
        if (this.f31363k || geoPoint2 == null) {
            return true;
        }
        this.f31362j = new GeoPoint(geoPoint2.getLatitudeE6(), geoPoint2.getLongitudeE6());
        return true;
    }
}
