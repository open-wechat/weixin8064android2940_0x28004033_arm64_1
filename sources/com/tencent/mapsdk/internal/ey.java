package com.tencent.mapsdk.internal;

import android.content.Context;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import com.tencent.map.lib.models.GeoPoint;
import com.tencent.tencentmap.mapsdk.maps.Projection;
import com.tencent.tencentmap.mapsdk.maps.interfaces.Boundable;
import com.tencent.tencentmap.mapsdk.maps.model.LatLng;
import java.util.List;

/* loaded from: classes11.dex */
public interface ey extends Projection {

    public interface a {
        void a(float f16, GeoPoint geoPoint);
    }

    double a(Point point, Point point2);

    float a(LatLng latLng, LatLng latLng2, int i16, int i17, int i18, int i19, LatLng latLng3);

    PointF a(LatLng latLng);

    GeoPoint a(fu fuVar);

    fu a(Context context, LatLng latLng);

    fu a(GeoPoint geoPoint);

    LatLng a(PointF pointF);

    LatLng a(gc gcVar);

    void a(List<? extends Boundable> list, List<GeoPoint> list2, Rect rect, a aVar);

    LatLng[] a();

    gc b(LatLng latLng);

    @Override // com.tencent.tencentmap.mapsdk.maps.Projection
    double metersPerPixel(double d16);

    @Override // com.tencent.tencentmap.mapsdk.maps.Projection
    double metersPerPixel(double d16, double d17);
}
