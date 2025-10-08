package com.tencent.mapsdk.raster.model;

import android.graphics.Bitmap;
import android.view.View;
import android.view.animation.Animation;
import com.tencent.tencentmap.mapsdk.maps.interfaces.Collision;
import com.tencent.tencentmap.mapsdk.maps.model.MarkerCollisionRelationUnit;

/* loaded from: classes11.dex */
public interface Marker extends IOverlay {
    MarkerCollisionRelationUnit addCollisionUnit(com.tencent.tencentmap.mapsdk.maps.model.MarkerOptions markerOptions);

    void addCollisionUnit();

    boolean equals(Object obj);

    float getAlpha();

    String getContentDescription();

    @Override // com.tencent.mapsdk.raster.model.IOverlay
    String getId();

    int getLevel();

    View getMarkerView();

    LatLng getPosition();

    float getRotation();

    String getSnippet();

    Object getTag();

    String getTitle();

    float getZIndex();

    int hashCode();

    void hideInfoWindow();

    boolean isDraggable();

    boolean isInfoWindowShown();

    @Override // com.tencent.mapsdk.raster.model.IOverlay
    boolean isVisible();

    void refreshInfoWindow();

    @Override // com.tencent.mapsdk.raster.model.IOverlay
    void remove();

    void removeCollisionUnit();

    void removeCollisionUnit(MarkerCollisionRelationUnit markerCollisionRelationUnit);

    void set2Top();

    void setAlpha(float f16);

    void setAnchor(float f16, float f17);

    void setCollisions(Collision... collisionArr);

    void setContentDescription(String str);

    void setDraggable(boolean z16);

    void setGifIcon(Bitmap[] bitmapArr, boolean z16, int i16);

    void setIcon(BitmapDescriptor bitmapDescriptor);

    void setInfoWindowHideAnimation(Animation animation);

    void setInfoWindowOffset(int i16, int i17);

    void setInfoWindowShowAnimation(Animation animation);

    void setLevel(int i16);

    void setMarkerView(View view);

    void setPosition(LatLng latLng);

    void setRotation(float f16);

    void setSnippet(String str);

    void setTag(Object obj);

    void setTitle(String str);

    @Override // com.tencent.mapsdk.raster.model.IOverlay
    void setVisible(boolean z16);

    void setZIndex(float f16);

    void showInfoWindow();
}
