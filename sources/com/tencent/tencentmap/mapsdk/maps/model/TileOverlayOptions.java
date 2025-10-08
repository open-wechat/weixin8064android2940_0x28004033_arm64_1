package com.tencent.tencentmap.mapsdk.maps.model;

import com.tencent.tencentmap.mapsdk.maps.TencentMapContext;

/* loaded from: classes11.dex */
public final class TileOverlayOptions {
    public static final int MAX_DATA_LEVEL = 20;
    public static final int MAX_VISIBLE_LEVEL = 22;
    public static final int MIN_DATA_LEVEL = 3;
    private volatile String mDiskCacheDir;
    private int mMaxMemoryCacheSize;
    private TileProvider mTileProvider;
    private volatile String mVersionInfo;
    private int mZIndex = 1;
    private int mMinDataLevel = 3;
    private int mMaxDataLevel = 18;
    private int mMinVisibleLevel = 3;
    private int mMaxVisibleLevel = 18;
    private boolean mDisplayHD = true;
    private boolean mReuseTile = false;
    private int mLevelOffset = 1;

    public final TileOverlayOptions betterQuality(boolean z16) {
        displayHD(z16);
        if (!z16) {
            levelOffset(0);
        }
        return this;
    }

    public final TileOverlayOptions dataLevelRange(int i16, int i17) {
        if (i16 >= 3 && i16 <= Math.max(i17, 20)) {
            this.mMinDataLevel = i16;
        }
        if (i17 <= 20 && i17 >= Math.max(3, i16)) {
            this.mMaxDataLevel = i17;
        }
        return this;
    }

    public final TileOverlayOptions diskCacheDir(String str) {
        this.mDiskCacheDir = str;
        return this;
    }

    public final TileOverlayOptions displayHD(boolean z16) {
        this.mDisplayHD = z16;
        return this;
    }

    public final String getDiskCacheDir() {
        return this.mDiskCacheDir;
    }

    public final int getLevelOffset() {
        return this.mLevelOffset;
    }

    public final int getMaxDataLevel() {
        return this.mMaxDataLevel;
    }

    public final int getMaxMemoryCacheSize(TencentMapContext tencentMapContext) {
        int i16 = this.mMaxMemoryCacheSize;
        return i16 == 0 ? tencentMapContext.getScreenPixels() * 4 : i16;
    }

    public final int getMaxVisibleLevel() {
        return this.mMaxVisibleLevel;
    }

    public final int getMinDataLevel() {
        return this.mMinDataLevel;
    }

    public final int getMinVisibleLevel() {
        return this.mMinVisibleLevel;
    }

    public final TileProvider getTileProvider() {
        return this.mTileProvider;
    }

    public final String getVersionInfo() {
        return this.mVersionInfo;
    }

    public final int getZIndex() {
        return this.mZIndex;
    }

    public final boolean isBetterQuality() {
        return isDisplayHD();
    }

    public final boolean isDisplayHD() {
        return this.mDisplayHD;
    }

    public final boolean isReuseTile() {
        return this.mReuseTile;
    }

    public final TileOverlayOptions levelOffset(int i16) {
        if (i16 < -2) {
            i16 = -2;
        }
        if (i16 > 2) {
            i16 = 2;
        }
        this.mLevelOffset = i16;
        return this;
    }

    public final TileOverlayOptions maxMemoryCacheSize(int i16) {
        this.mMaxMemoryCacheSize = i16;
        return this;
    }

    public final TileOverlayOptions reuseTile(boolean z16) {
        this.mReuseTile = z16;
        return this;
    }

    public final TileOverlayOptions tileProvider(TileProvider tileProvider) {
        this.mTileProvider = tileProvider;
        return this;
    }

    public final String toString() {
        return "TileOverlayOptions{mTileProvider=" + this.mTileProvider + ", mDiskCacheDir='" + this.mDiskCacheDir + "', mVersionInfo='" + this.mVersionInfo + "', mZIndex=" + this.mZIndex + ", mMinDataLevel=" + this.mMinDataLevel + ", mMaxDataLevel=" + this.mMaxDataLevel + ", mDisplayHD=" + this.mDisplayHD + ", mReuseTile=" + this.mReuseTile + ", mMaxMemoryCacheSize=" + this.mMaxMemoryCacheSize + ", mLevelOffset=" + this.mLevelOffset + '}';
    }

    public final TileOverlayOptions versionInfo(String str) {
        this.mVersionInfo = str;
        return this;
    }

    public final TileOverlayOptions visibleLevelRange(int i16, int i17) {
        if (i16 >= 3 && i16 <= Math.max(i17, 22)) {
            this.mMinVisibleLevel = i16;
        }
        if (i17 <= 22 && i17 >= Math.max(3, i16)) {
            this.mMaxVisibleLevel = i17;
        }
        return this;
    }

    public final TileOverlayOptions zIndex(int i16) {
        this.mZIndex = i16;
        return this;
    }
}
