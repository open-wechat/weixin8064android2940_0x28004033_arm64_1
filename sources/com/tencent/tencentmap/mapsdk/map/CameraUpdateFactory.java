package com.tencent.tencentmap.mapsdk.map;

import android.graphics.Point;
import com.tencent.mapsdk.raster.model.CameraPosition;
import com.tencent.mapsdk.raster.model.LatLng;
import com.tencent.mapsdk.raster.model.LatLngBounds;

/* loaded from: classes11.dex */
public final class CameraUpdateFactory {
    public static CameraUpdate newCameraPosition(CameraPosition cameraPosition) {
        CameraParameter cameraParameter = new CameraParameter();
        cameraParameter.cameraUpdate_type = 6;
        cameraParameter.newCameraPosition = cameraPosition;
        return new CameraUpdate(cameraParameter);
    }

    public static CameraUpdate newLatLng(LatLng latLng) {
        CameraParameter cameraParameter = new CameraParameter();
        cameraParameter.cameraUpdate_type = 7;
        cameraParameter.newLatLng = latLng;
        return new CameraUpdate(cameraParameter);
    }

    public static CameraUpdate newLatLngBounds(LatLngBounds latLngBounds, int i16) {
        CameraParameter cameraParameter = new CameraParameter();
        cameraParameter.cameraUpdate_type = 9;
        cameraParameter.newLatLngBounds_bounds = latLngBounds;
        cameraParameter.newLatLngBounds_padding = i16;
        return new CameraUpdate(cameraParameter);
    }

    public static CameraUpdate newLatLngBoundsWithMapCenter(LatLngBounds latLngBounds, LatLng latLng, int i16) {
        CameraParameter cameraParameter = new CameraParameter();
        cameraParameter.cameraUpdate_type = 11;
        cameraParameter.newLatLngBounds_bounds = latLngBounds;
        cameraParameter.newLatLng = latLng;
        cameraParameter.newLatLngBounds_padding = i16;
        return new CameraUpdate(cameraParameter);
    }

    public static CameraUpdate newLatLngZoom(LatLng latLng, float f16) {
        CameraParameter cameraParameter = new CameraParameter();
        cameraParameter.cameraUpdate_type = 8;
        cameraParameter.newLatLngZoom_latlng = latLng;
        cameraParameter.newLatLngZoom_zoom = f16;
        return new CameraUpdate(cameraParameter);
    }

    public static CameraUpdate scrollBy(float f16, float f17) {
        CameraParameter cameraParameter = new CameraParameter();
        cameraParameter.cameraUpdate_type = 2;
        cameraParameter.scrollBy_xPixel = f16;
        cameraParameter.scrollBy_yPixel = f17;
        return new CameraUpdate(cameraParameter);
    }

    public static CameraUpdate zoomBy(float f16) {
        CameraParameter cameraParameter = new CameraParameter();
        cameraParameter.cameraUpdate_type = 4;
        cameraParameter.zoomBy_amount = f16;
        return new CameraUpdate(cameraParameter);
    }

    public static CameraUpdate zoomIn() {
        CameraParameter cameraParameter = new CameraParameter();
        cameraParameter.cameraUpdate_type = 0;
        return new CameraUpdate(cameraParameter);
    }

    public static CameraUpdate zoomOut() {
        CameraParameter cameraParameter = new CameraParameter();
        cameraParameter.cameraUpdate_type = 1;
        return new CameraUpdate(cameraParameter);
    }

    public static CameraUpdate zoomTo(float f16) {
        CameraParameter cameraParameter = new CameraParameter();
        cameraParameter.cameraUpdate_type = 3;
        cameraParameter.zoomTo_zoom = f16;
        return new CameraUpdate(cameraParameter);
    }

    public static CameraUpdate zoomBy(float f16, Point point) {
        CameraParameter cameraParameter = new CameraParameter();
        cameraParameter.cameraUpdate_type = 5;
        cameraParameter.zoomBy_Point_amount = f16;
        cameraParameter.zoomBy_Point_focus = point;
        return new CameraUpdate(cameraParameter);
    }

    public static CameraUpdate newLatLngBounds(LatLngBounds latLngBounds, int i16, int i17, int i18) {
        CameraParameter cameraParameter = new CameraParameter();
        cameraParameter.cameraUpdate_type = 10;
        cameraParameter.newLatLngBounds_dimension_bounds = latLngBounds;
        cameraParameter.newLatLngBounds_dimension_width = i16;
        cameraParameter.newLatLngBounds_dimension_height = i17;
        cameraParameter.newLatLngBounds_dimension_padding = i18;
        return new CameraUpdate(cameraParameter);
    }

    public static CameraUpdate newLatLngBounds(LatLngBounds latLngBounds, int i16, int i17, int i18, int i19) {
        CameraParameter cameraParameter = new CameraParameter();
        cameraParameter.cameraUpdate_type = 12;
        cameraParameter.newLatLngBounds_dimension_bounds = latLngBounds;
        cameraParameter.newLatLngBoundsRects_padLeft = i16;
        cameraParameter.newLatLngBoundsRects_padRight = i17;
        cameraParameter.newLatLngBoundsRects_padTop = i18;
        cameraParameter.newLatLngBoundsRects_padBom = i19;
        return new CameraUpdate(cameraParameter);
    }
}
