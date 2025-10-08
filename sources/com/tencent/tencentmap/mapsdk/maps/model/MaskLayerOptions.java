package com.tencent.tencentmap.mapsdk.maps.model;

/* loaded from: classes11.dex */
public class MaskLayerOptions {
    private int mColor = 0;
    private long mAnimationDuration = 0;
    private int mZIndex = 0;

    public MaskLayerOptions animationDuration(long j16) {
        this.mAnimationDuration = j16;
        return this;
    }

    public MaskLayerOptions color(int i16) {
        this.mColor = i16;
        return this;
    }

    public long getAnimationDuration() {
        return this.mAnimationDuration;
    }

    public int getColor() {
        return this.mColor;
    }

    public int getZIndex() {
        return this.mZIndex;
    }

    public MaskLayerOptions zIndex(int i16) {
        this.mZIndex = i16;
        return this;
    }
}
