package jg5;

import android.graphics.Point;
import com.tencent.mapsdk.raster.model.GeoPoint;
import com.tencent.mapsdk.raster.model.LatLng;
import com.tencent.tencentmap.mapsdk.map.Projection;
import com.tencent.tencentmap.mapsdk.maps.TencentMap;
import com.tencent.tencentmap.mapsdk.maps.model.LatLngBounds;
import com.tencent.tencentmap.mapsdk.maps.model.VisibleRegion;

/* loaded from: classes11.dex */
public class h implements Projection {

    /* renamed from: a, reason: collision with root package name */
    public final com.tencent.tencentmap.mapsdk.maps.Projection f279865a;

    /* renamed from: b, reason: collision with root package name */
    public final TencentMap f279866b;

    public h(TencentMap tencentMap) {
        this.f279865a = tencentMap.getProjection();
        this.f279866b = tencentMap;
    }

    @Override // com.tencent.tencentmap.mapsdk.map.Projection
    public double distanceBetween(LatLng latLng, LatLng latLng2) {
        double longitude = latLng.getLongitude();
        double latitude = latLng.getLatitude();
        double d16 = longitude * 0.01745329251994329d;
        double d17 = latitude * 0.01745329251994329d;
        double longitude2 = latLng2.getLongitude() * 0.01745329251994329d;
        double latitude2 = latLng2.getLatitude() * 0.01745329251994329d;
        double dSin = Math.sin(d16);
        double dSin2 = Math.sin(d17);
        double dCos = Math.cos(d16);
        double dCos2 = Math.cos(d17);
        double dSin3 = Math.sin(longitude2);
        double dSin4 = Math.sin(latitude2);
        double dCos3 = Math.cos(longitude2);
        double dCos4 = Math.cos(latitude2);
        double d18 = (dCos * dCos2) - (dCos3 * dCos4);
        double d19 = (dCos2 * dSin) - (dCos4 * dSin3);
        double d26 = dSin2 - dSin4;
        return Math.asin(Math.sqrt(((d18 * d18) + (d19 * d19)) + (d26 * d26)) / 2.0d) * 1.27420015798544E7d;
    }

    @Override // com.tencent.tencentmap.mapsdk.map.Projection
    public LatLng fromScreenLocation(Point point) {
        return x.a(this.f279865a.fromScreenLocation(point));
    }

    @Override // com.tencent.tencentmap.mapsdk.map.Projection
    public double getLatitudeSpan() {
        VisibleRegion visibleRegion = this.f279865a.getVisibleRegion();
        if (visibleRegion == null) {
            return -1.0d;
        }
        LatLngBounds latLngBounds = visibleRegion.latLngBounds;
        return latLngBounds.southwest.latitude - latLngBounds.northeast.latitude;
    }

    @Override // com.tencent.tencentmap.mapsdk.map.Projection
    public double getLongitudeSpan() {
        VisibleRegion visibleRegion = this.f279865a.getVisibleRegion();
        if (visibleRegion == null) {
            return -1.0d;
        }
        LatLngBounds latLngBounds = visibleRegion.latLngBounds;
        return latLngBounds.southwest.longitude - latLngBounds.northeast.longitude;
    }

    @Override // com.tencent.tencentmap.mapsdk.map.Projection
    public float getScalePerPixel() {
        return (float) this.f279865a.metersPerPixel(this.f279866b.getCameraPosition().target.latitude);
    }

    @Override // com.tencent.tencentmap.mapsdk.map.Projection
    public com.tencent.mapsdk.raster.model.VisibleRegion getVisibleRegion() {
        VisibleRegion visibleRegion = this.f279865a.getVisibleRegion();
        com.tencent.mapsdk.raster.model.LatLngBounds latLngBounds = null;
        if (visibleRegion == null) {
            return null;
        }
        LatLng latLngA = x.a(visibleRegion.nearLeft);
        LatLng latLngA2 = x.a(visibleRegion.nearRight);
        LatLng latLngA3 = x.a(visibleRegion.farLeft);
        LatLng latLngA4 = x.a(visibleRegion.farRight);
        LatLngBounds latLngBounds2 = visibleRegion.latLngBounds;
        if (latLngBounds2 != null && latLngBounds2.northeast != null && latLngBounds2.southwest != null) {
            com.tencent.tencentmap.mapsdk.maps.model.LatLng latLng = latLngBounds2.southwest;
            LatLng latLng2 = new LatLng(latLng.latitude, latLng.longitude);
            com.tencent.tencentmap.mapsdk.maps.model.LatLng latLng3 = latLngBounds2.northeast;
            latLngBounds = new com.tencent.mapsdk.raster.model.LatLngBounds(latLng2, new LatLng(latLng3.latitude, latLng3.longitude));
        }
        return new com.tencent.mapsdk.raster.model.VisibleRegion(latLngA, latLngA2, latLngA3, latLngA4, latLngBounds);
    }

    @Override // com.tencent.tencentmap.mapsdk.map.Projection
    public float metersToEquatorPixels(float f16) {
        return metersToPixels(0.0d, f16);
    }

    @Override // com.tencent.tencentmap.mapsdk.map.Projection
    public float metersToPixels(double d16, double d17) {
        return (float) (d17 / this.f279865a.metersPerPixel(d16));
    }

    @Override // com.tencent.tencentmap.mapsdk.map.Projection
    public Point toPixels(GeoPoint geoPoint, Point point) {
        LatLng latLngG2l = GeoPoint.g2l(geoPoint);
        if (latLngG2l == null) {
            return null;
        }
        return toScreenLocation(latLngG2l);
    }

    @Override // com.tencent.tencentmap.mapsdk.map.Projection
    public Point toScreenLocation(LatLng latLng) {
        return this.f279865a.toScreenLocation(x.f(latLng));
    }
}
