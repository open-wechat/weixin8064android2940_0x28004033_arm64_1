package com.tencent.map.lib.models;

import android.graphics.Bitmap;
import com.tencent.tencentmap.mapsdk.maps.model.LatLngBounds;

/* loaded from: classes11.dex */
public class GroundOverlayInfo {
    protected Bitmap mBitmap;
    protected int mBitmapHeight;
    protected int mBitmapWidth;
    protected LatLngBounds mLatLngBounds;
    protected int mZIndex;
    protected float mAlpha = 1.0f;
    protected boolean mVisibility = true;
    protected int mLevel = 1;

    public boolean checkValid() {
        return this.mBitmap != null;
    }

    public void setAlpha(float f16) {
        this.mAlpha = f16;
    }

    public void setBitmap(Bitmap bitmap) {
        this.mBitmap = bitmap;
        if (bitmap != null) {
            this.mBitmapWidth = bitmap.getWidth();
            this.mBitmapHeight = bitmap.getHeight();
        }
    }

    public void setLatLngBounds(LatLngBounds latLngBounds) {
        this.mLatLngBounds = latLngBounds;
    }

    public void setLevel(int i16) {
        this.mLevel = i16;
    }

    public void setVisibility(boolean z16) {
        this.mVisibility = z16;
    }

    public void setZIndex(int i16) {
        this.mZIndex = i16;
    }
}
