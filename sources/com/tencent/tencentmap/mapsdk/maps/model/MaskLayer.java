package com.tencent.tencentmap.mapsdk.maps.model;

/* loaded from: classes11.dex */
public interface MaskLayer {
    String getId();

    MaskLayerOptions getOptions();

    int getZIndex();

    boolean isClickable();

    boolean isVisible();

    void remove();

    void remove(long j16);

    void setOptions(MaskLayerOptions maskLayerOptions);

    void setVisible(boolean z16);

    void setZIndex(int i16);
}
