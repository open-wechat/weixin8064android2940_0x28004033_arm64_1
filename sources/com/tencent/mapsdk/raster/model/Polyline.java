package com.tencent.mapsdk.raster.model;

import java.util.List;

/* loaded from: classes11.dex */
public interface Polyline extends IOverlay {
    boolean equals(Object obj);

    void eraseTo(int i16, LatLng latLng);

    int getColor();

    @Override // com.tencent.mapsdk.raster.model.IOverlay
    String getId();

    int getLevel();

    List<LatLng> getPoints();

    float getWidth();

    float getZIndex();

    int hashCode();

    boolean isDottedLine();

    boolean isGeodesic();

    @Override // com.tencent.mapsdk.raster.model.IOverlay
    boolean isVisible();

    @Override // com.tencent.mapsdk.raster.model.IOverlay
    void remove();

    void setColor(int i16);

    void setColorTexture(BitmapDescriptor bitmapDescriptor);

    void setDottedLine(boolean z16);

    void setEraseable(boolean z16);

    void setGeodesic(boolean z16);

    void setLevel(int i16);

    void setPoints(List<LatLng> list);

    @Override // com.tencent.mapsdk.raster.model.IOverlay
    void setVisible(boolean z16);

    void setWidth(float f16);

    void setZIndex(float f16);
}
