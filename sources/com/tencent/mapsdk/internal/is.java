package com.tencent.mapsdk.internal;

import com.tencent.map.lib.models.GeoPoint;

/* loaded from: classes11.dex */
public final class is extends ib {

    /* renamed from: g, reason: collision with root package name */
    private GeoPoint f31364g;

    /* renamed from: h, reason: collision with root package name */
    private GeoPoint f31365h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f31366i = false;

    private is(GeoPoint geoPoint, GeoPoint geoPoint2) {
        this.f31364g = null;
        this.f31365h = null;
        if (geoPoint != null) {
            this.f31364g = new GeoPoint(geoPoint.getLatitudeE6(), geoPoint.getLongitudeE6());
        }
        if (geoPoint2 != null) {
            this.f31365h = new GeoPoint(geoPoint2.getLatitudeE6(), geoPoint2.getLongitudeE6());
        }
    }

    @Override // com.tencent.mapsdk.internal.ib
    public final void a(float f16) {
        GeoPoint geoPoint = this.f31365h;
        if (geoPoint == null || this.f31364g == null) {
            return;
        }
        int latitudeE6 = geoPoint.getLatitudeE6() - this.f31364g.getLatitudeE6();
        int longitudeE6 = this.f31365h.getLongitudeE6() - this.f31364g.getLongitudeE6();
        int latitudeE62 = this.f31364g.getLatitudeE6() + ((int) (latitudeE6 * f16));
        int longitudeE62 = this.f31364g.getLongitudeE6() + ((int) (longitudeE6 * f16));
        if (this.f31312f != null) {
            new GeoPoint(latitudeE62, longitudeE62);
        }
    }
}
