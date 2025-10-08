package com.tencent.tencentmap.mapsdk.maps.model;

/* loaded from: classes11.dex */
public class AoiLayerOptions {
    private int mMinLevel = -1;
    private int mMaxLevel = -1;

    public int getMaxLevel() {
        return this.mMaxLevel;
    }

    public int getMinLevel() {
        return this.mMinLevel;
    }

    public AoiLayerOptions setDisplayLevel(int i16, int i17) {
        if (i16 >= 0 && i17 >= 0 && i16 <= i17) {
            if (i16 < 3) {
                i16 = 3;
            }
            if (i17 > 20) {
                i17 = 20;
            }
            this.mMinLevel = i16;
            this.mMaxLevel = i17;
        }
        return this;
    }
}
