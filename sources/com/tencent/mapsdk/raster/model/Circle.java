package com.tencent.mapsdk.raster.model;

import android.graphics.DashPathEffect;

/* loaded from: classes11.dex */
public interface Circle extends IOverlay {
    boolean contains(LatLng latLng);

    boolean equals(Object obj);

    LatLng getCenter();

    int getFillColor();

    @Override // com.tencent.mapsdk.raster.model.IOverlay
    String getId();

    int getLevel();

    double getRadius();

    int getStrokeColor();

    boolean getStrokeDash();

    DashPathEffect getStrokeDashPathEffect();

    float getStrokeWidth();

    float getZIndex();

    int hashCode();

    @Override // com.tencent.mapsdk.raster.model.IOverlay
    boolean isVisible();

    @Override // com.tencent.mapsdk.raster.model.IOverlay
    void remove();

    void setCenter(LatLng latLng);

    void setFillColor(int i16);

    void setLevel(int i16);

    void setRadius(double d16);

    void setStrokeColor(int i16);

    void setStrokeDash(boolean z16);

    void setStrokeWidth(float f16);

    @Override // com.tencent.mapsdk.raster.model.IOverlay
    void setVisible(boolean z16);

    void setZIndex(float f16);

    void strokeDashPathEffect(DashPathEffect dashPathEffect);
}
