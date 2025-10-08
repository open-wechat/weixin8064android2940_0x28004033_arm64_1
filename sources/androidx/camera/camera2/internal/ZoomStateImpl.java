package androidx.camera.camera2.internal;

import androidx.camera.core.ZoomState;

/* loaded from: classes13.dex */
class ZoomStateImpl implements ZoomState {
    private float mLinearZoom;
    private final float mMaxZoomRatio;
    private final float mMinZoomRatio;
    private float mZoomRatio;

    public ZoomStateImpl(float f16, float f17) {
        this.mMaxZoomRatio = f16;
        this.mMinZoomRatio = f17;
    }

    private float getPercentageByRatio(float f16) {
        float f17 = this.mMaxZoomRatio;
        float f18 = this.mMinZoomRatio;
        if (f17 == f18) {
            return 0.0f;
        }
        if (f16 == f17) {
            return 1.0f;
        }
        if (f16 == f18) {
            return 0.0f;
        }
        float f19 = 1.0f / f18;
        return ((1.0f / f16) - f19) / ((1.0f / f17) - f19);
    }

    private float getRatioByPercentage(float f16) {
        if (f16 == 1.0f) {
            return this.mMaxZoomRatio;
        }
        if (f16 == 0.0f) {
            return this.mMinZoomRatio;
        }
        float f17 = this.mMaxZoomRatio;
        float f18 = this.mMinZoomRatio;
        double d16 = 1.0f / f18;
        double d17 = 1.0d / (d16 + (((1.0f / f17) - d16) * f16));
        double d18 = f18;
        double d19 = f17;
        if (d17 < d18) {
            d17 = d18;
        } else if (d17 > d19) {
            d17 = d19;
        }
        return (float) d17;
    }

    @Override // androidx.camera.core.ZoomState
    public float getLinearZoom() {
        return this.mLinearZoom;
    }

    @Override // androidx.camera.core.ZoomState
    public float getMaxZoomRatio() {
        return this.mMaxZoomRatio;
    }

    @Override // androidx.camera.core.ZoomState
    public float getMinZoomRatio() {
        return this.mMinZoomRatio;
    }

    @Override // androidx.camera.core.ZoomState
    public float getZoomRatio() {
        return this.mZoomRatio;
    }

    public void setLinearZoom(float f16) {
        if (f16 <= 1.0f && f16 >= 0.0f) {
            this.mLinearZoom = f16;
            this.mZoomRatio = getRatioByPercentage(f16);
        } else {
            throw new IllegalArgumentException("Requested linearZoom " + f16 + " is not within valid range [0..1]");
        }
    }

    public void setZoomRatio(float f16) {
        if (f16 <= this.mMaxZoomRatio && f16 >= this.mMinZoomRatio) {
            this.mZoomRatio = f16;
            this.mLinearZoom = getPercentageByRatio(f16);
            return;
        }
        throw new IllegalArgumentException("Requested zoomRatio " + f16 + " is not within valid range [" + this.mMinZoomRatio + " , " + this.mMaxZoomRatio + "]");
    }
}
