package com.tencent.mapsdk.raster.model;

import android.view.View;
import android.view.animation.Animation;
import com.tencent.tencentmap.mapsdk.maps.model.MarkerCollisionItem;
import com.tencent.tencentmap.mapsdk.maps.model.MarkerCollisionRelation;

/* loaded from: classes11.dex */
public final class MarkerOptions {
    private int anchorOffsetX;
    private int anchorOffsetY;
    private BitmapDescriptor bitmapDescriptor;
    private String contentDescription;
    private Animation hidingAnination;

    /* renamed from: id, reason: collision with root package name */
    protected String f33907id;
    private Animation infoWindowHideAnimation;
    private Animation infoWindowShowAnimation;
    private LatLng latLng;
    private MarkerCollisionItem[] mCollisions;
    private IndoorInfo mIndoorInfo;
    private View markerView;
    private Animation showingAnination;
    private String snippet;
    private Object tag;
    private String title;
    private int zIndex;
    private boolean isDraggable = false;
    private boolean isVisible = true;
    private boolean isGps = false;
    private float anchorU = 0.5f;
    private float anchorV = 1.0f;
    private float alpha = 1.0f;
    private float rotation = 0.0f;
    private boolean isFlat = false;
    private boolean isClockwise = true;
    private int iLevel = OverlayLevel.OverlayLevelAboveLabels;
    private MarkerCollisionRelation collisionRelation = MarkerCollisionRelation.ALONE;

    public MarkerOptions alpha(float f16) {
        this.alpha = f16;
        return this;
    }

    public MarkerOptions anchor(float f16, float f17) {
        this.anchorU = f16;
        this.anchorV = f17;
        return this;
    }

    public MarkerOptions clockwise(boolean z16) {
        this.isClockwise = z16;
        return this;
    }

    public MarkerOptions contentDescription(String str) {
        this.contentDescription = str;
        return this;
    }

    public MarkerOptions draggable(boolean z16) {
        this.isDraggable = z16;
        return this;
    }

    public MarkerOptions flat(boolean z16) {
        this.isFlat = z16;
        return this;
    }

    public float getAlpha() {
        return this.alpha;
    }

    public float getAnchorU() {
        return this.anchorU;
    }

    public float getAnchorV() {
        return this.anchorV;
    }

    public MarkerCollisionRelation getCollisionRelation() {
        return this.collisionRelation;
    }

    public MarkerCollisionItem[] getCollisions() {
        return this.mCollisions;
    }

    public String getContentDescription() {
        return this.contentDescription;
    }

    public Animation getHidingAnination() {
        return this.hidingAnination;
    }

    public BitmapDescriptor getIcon() {
        return this.bitmapDescriptor;
    }

    public IndoorInfo getIndoorInfo() {
        return this.mIndoorInfo;
    }

    public Animation getInfoWindowHideAnimation() {
        return this.infoWindowHideAnimation;
    }

    public int getInfoWindowOffsetX() {
        return this.anchorOffsetX;
    }

    public Animation getInfoWindowShowAnimation() {
        return this.infoWindowShowAnimation;
    }

    public int getInfowindowOffsetY() {
        return this.anchorOffsetY;
    }

    public int getLevel() {
        return this.iLevel;
    }

    public View getMarkerView() {
        return this.markerView;
    }

    public LatLng getPosition() {
        return this.latLng;
    }

    public float getRotation() {
        return this.rotation;
    }

    public Animation getShowingAnination() {
        return this.showingAnination;
    }

    public String getSnippet() {
        return this.snippet;
    }

    public Object getTag() {
        return this.tag;
    }

    public String getTitle() {
        return this.title;
    }

    public int getZIndex() {
        return this.zIndex;
    }

    public MarkerOptions icon(BitmapDescriptor bitmapDescriptor) {
        this.bitmapDescriptor = bitmapDescriptor;
        return this;
    }

    public MarkerOptions indoorInfo(IndoorInfo indoorInfo) {
        this.mIndoorInfo = indoorInfo;
        return this;
    }

    public MarkerOptions infoWindowHideAnimation(Animation animation) {
        this.infoWindowHideAnimation = animation;
        return this;
    }

    public MarkerOptions infoWindowOffset(int i16, int i17) {
        this.anchorOffsetX = i16;
        this.anchorOffsetY = i17;
        return this;
    }

    public MarkerOptions infoWindowShowAnimation(Animation animation) {
        this.infoWindowShowAnimation = animation;
        return this;
    }

    public boolean isClockwise() {
        return this.isClockwise;
    }

    public boolean isDraggable() {
        return this.isDraggable;
    }

    public boolean isFlat() {
        return this.isFlat;
    }

    public boolean isGps() {
        return this.isGps;
    }

    public boolean isVisible() {
        return this.isVisible;
    }

    public MarkerOptions level(int i16) {
        if (i16 >= OverlayLevel.OverlayLevelAboveRoads && i16 <= OverlayLevel.OverlayLevelAboveLabels) {
            this.iLevel = i16;
        }
        return this;
    }

    public MarkerOptions markerView(View view) {
        this.markerView = view;
        return this;
    }

    public MarkerOptions position(LatLng latLng) {
        this.latLng = latLng;
        return this;
    }

    public MarkerOptions rotation(float f16) {
        this.rotation = f16;
        return this;
    }

    public void setCollisions(MarkerCollisionItem... markerCollisionItemArr) {
        this.mCollisions = markerCollisionItemArr;
    }

    public MarkerOptions setHidingAnination(Animation animation) {
        this.hidingAnination = animation;
        return this;
    }

    public void setMarkerCollisionRelation(MarkerCollisionRelation markerCollisionRelation) {
        this.collisionRelation = markerCollisionRelation;
    }

    public MarkerOptions setShowingAnination(Animation animation) {
        this.showingAnination = animation;
        return this;
    }

    public MarkerOptions snippet(String str) {
        this.snippet = str;
        return this;
    }

    public MarkerOptions tag(Object obj) {
        this.tag = obj;
        return this;
    }

    public MarkerOptions title(String str) {
        this.title = str;
        return this;
    }

    public MarkerOptions visible(boolean z16) {
        this.isVisible = z16;
        return this;
    }

    public MarkerOptions zIndex(int i16) {
        this.zIndex = i16;
        return this;
    }
}
