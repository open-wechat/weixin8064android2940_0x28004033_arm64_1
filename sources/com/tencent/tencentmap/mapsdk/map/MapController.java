package com.tencent.tencentmap.mapsdk.map;

import com.tencent.mapsdk.raster.model.LatLng;

@Deprecated
/* loaded from: classes11.dex */
public interface MapController {
    @Deprecated
    void animateTo(LatLng latLng);

    @Deprecated
    void animateTo(LatLng latLng, long j16, CancelableCallback cancelableCallback);

    @Deprecated
    void animateTo(LatLng latLng, Runnable runnable);

    @Deprecated
    void setCenter(LatLng latLng);

    @Deprecated
    void setZoom(int i16);

    void zoomToSpan(double d16, double d17);

    void zoomToSpan(LatLng latLng, LatLng latLng2);
}
