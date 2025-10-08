package com.tencent.tencentmap.mapsdk.map;

/* loaded from: classes11.dex */
public interface UiSettings {

    @Deprecated
    public static final int LOGO_POSITION_CENTER_BOTTOM = 4;

    @Deprecated
    public static final int LOGO_POSITION_CENTER_TOP = 5;
    public static final int LOGO_POSITION_LEFT_BOTTOM = 0;
    public static final int LOGO_POSITION_LEFT_TOP = 3;
    public static final int LOGO_POSITION_RIGHT_BOTTOM = 1;
    public static final int LOGO_POSITION_RIGHT_TOP = 2;
    public static final int SCALEVIEW_POSITION_CENTER_BOTTOM = 1;
    public static final int SCALEVIEW_POSITION_LEFT_BOTTOM = 0;
    public static final int SCALEVIEW_POSITION_RIGHT_BOTTOM = 2;

    boolean isAnimationEnabled();

    boolean isCompassEnabled();

    boolean isIndoorLevelPickerEnabled();

    boolean isRotateGesturesEnabled();

    boolean isScaleControlsEnabled();

    boolean isTiltGesturesEnabled();

    void setAllGesturesEnabled(boolean z16);

    void setAnimationEnabled(boolean z16);

    void setCompassEnabled(boolean z16);

    void setIndoorLevelPickerEnabled(boolean z16);

    void setLogoPosition(int i16);

    void setLogoPosition(int i16, int[] iArr);

    void setLogoScale(float f16);

    void setRotateGesturesEnabled(boolean z16);

    void setScaleControlsEnabled(boolean z16);

    void setScaleViewPositionWithMargin(int i16, int i17, int i18, int i19, int i26);

    void setScrollGesturesEnabled(boolean z16);

    void setTiltGesturesEnabled(boolean z16);

    void setZoomGesturesEnabled(boolean z16);
}
