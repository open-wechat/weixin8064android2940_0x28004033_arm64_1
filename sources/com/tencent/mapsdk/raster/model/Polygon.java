package com.tencent.mapsdk.raster.model;

import java.util.List;

/* loaded from: classes11.dex */
public interface Polygon extends IOverlay {
    boolean contains(LatLng latLng);

    boolean equals(Object obj);

    int getFillColor();

    @Override // com.tencent.mapsdk.raster.model.IOverlay
    String getId();

    int getLevel();

    List<LatLng> getPoints();

    int getStrokeColor();

    float getStrokeWidth();

    float getZIndex();

    int hashCode();

    @Override // com.tencent.mapsdk.raster.model.IOverlay
    boolean isVisible();

    @Override // com.tencent.mapsdk.raster.model.IOverlay
    void remove();

    void setFillColor(int i16);

    void setLevel(int i16);

    void setPoints(List<LatLng> list);

    void setStrokeColor(int i16);

    void setStrokeWidth(float f16);

    @Override // com.tencent.mapsdk.raster.model.IOverlay
    void setVisible(boolean z16);

    void setZIndex(float f16);
}
