package com.tencent.tencentmap.mapsdk.maps.model;

import android.graphics.Rect;

/* loaded from: classes11.dex */
public interface IntersectionOverlay {
    void remove();

    void setBounds(Rect rect);

    void setDarkMode(boolean z16);

    void setData(byte[] bArr);

    void setDistance(int i16);

    void setRoundedCorner(boolean z16);

    void setVisibility(boolean z16);
}
