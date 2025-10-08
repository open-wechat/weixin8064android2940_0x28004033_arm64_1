package com.tencent.map.sdk.comps.vis;

import com.tencent.tencentmap.mapsdk.maps.interfaces.Builder;

/* loaded from: classes11.dex */
public class VisualLayerOptionsBuilder implements Builder<VisualLayerOptions> {
    protected final VisualLayerOptions mLayerOptions;

    public VisualLayerOptionsBuilder(VisualLayerOptions visualLayerOptions) {
        this.mLayerOptions = visualLayerOptions;
    }

    public VisualLayerOptionsBuilder setAlpha(float f16) {
        this.mLayerOptions.mAlpha = f16;
        return this;
    }

    public VisualLayerOptionsBuilder setClickEnable(boolean z16) {
        this.mLayerOptions.mClickEnabled = z16;
        return this;
    }

    public VisualLayerOptionsBuilder setLevel(int i16) {
        this.mLayerOptions.mLevel = i16;
        return this;
    }

    public VisualLayerOptionsBuilder setTimeInterval(int i16) {
        this.mLayerOptions.mTimeInternal = i16;
        return this;
    }

    public VisualLayerOptionsBuilder setZIndex(int i16) {
        this.mLayerOptions.mZIndex = i16;
        return this;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.interfaces.Builder
    public VisualLayerOptions build() {
        return this.mLayerOptions;
    }
}
