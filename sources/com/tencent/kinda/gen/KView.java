package com.tencent.kinda.gen;

/* loaded from: classes15.dex */
public interface KView {
    void accessibilityClickFrom(KView kView);

    void accessibilityStatesType(StatesType statesType);

    void accessibilityTraitsType(TraitsType traitsType);

    void addBlurEffect(int i16);

    void autoHeight();

    void autoWidth();

    KPoint convertPointToScreen(KPoint kPoint);

    KPoint convertPointToView(KPoint kPoint, KView kView);

    void expandHitSize(float f16, float f17);

    float getAbsoluteOriginXInScreen();

    float getAbsoluteOriginXInScreenDP();

    float getAbsoluteOriginYInScreen();

    float getAbsoluteOriginYInScreenDP();

    String getAccessibilityString();

    boolean getAccessible();

    Align getAlignSelf();

    float getAlpha();

    float getAspectRatio();

    DynamicColor getBackgroundColor();

    DynamicColor getBorderColor();

    DynamicColor getBorderPressedColor();

    float getBorderWidth();

    float getBottom();

    float getBottomLeftCornerRadius();

    float getBottomPercent();

    float getBottomRightCornerRadius();

    boolean getClickable();

    float getCornerRadius();

    boolean getDisableHighlightDarkMode();

    boolean getEnableHighLight();

    float getFlexBasis();

    float getFlexGrow();

    float getFlexShrink();

    float getFrameOriginX();

    float getFrameOriginY();

    float getHeight();

    float getHeightPercent();

    boolean getIsRefreshing();

    float getLeft();

    float getLeftPercent();

    float getMarginBottom();

    float getMarginBottomPercent();

    float getMarginLeft();

    float getMarginLeftPercent();

    float getMarginRight();

    float getMarginRightPercent();

    float getMarginTop();

    float getMarginTopPercent();

    float getMaxHeight();

    float getMaxWidth();

    float getMinHeight();

    float getMinWidth();

    float getPaddingBottom();

    float getPaddingBottomPercent();

    float getPaddingLeft();

    float getPaddingLeftPercent();

    float getPaddingRight();

    float getPaddingRightPercent();

    float getPaddingTop();

    float getPaddingTopPercent();

    PositionType getPositionType();

    String getReportId();

    float getRight();

    float getRightPercent();

    float getRotation();

    float getScaleX();

    float getScaleY();

    boolean getSecure();

    DynamicColor getShadowColor();

    float getShadowOffset();

    float getShadowRadius();

    boolean getSupportDynamicSize();

    float getTop();

    float getTopLeftCornerRadius();

    float getTopPercent();

    float getTopRightCornerRadius();

    float getTranslateX();

    float getTranslateY();

    String getViewId();

    Visible getVisible();

    float getWidth();

    float getWidthPercent();

    void initWithPlatformDelegate(IUIPagePlatformDelegate iUIPagePlatformDelegate);

    void removeBlurEffect();

    void requestFrameImpl(VoidKRectCallback voidKRectCallback);

    void requestLayout();

    void setAccessibilityString(String str);

    void setAccessible(boolean z16);

    void setAlignSelf(Align align);

    void setAlpha(float f16);

    void setAspectRatio(float f16);

    void setBackgroundColor(DynamicColor dynamicColor);

    void setBorderColor(DynamicColor dynamicColor);

    void setBorderPressedColor(DynamicColor dynamicColor);

    void setBorderWidth(float f16);

    void setBottom(float f16);

    void setBottomLeftCornerRadius(float f16);

    void setBottomPercent(float f16);

    void setBottomRightCornerRadius(float f16);

    void setClickable(boolean z16);

    void setCornerRadius(float f16);

    void setDisableHighlightDarkMode(boolean z16);

    void setEnableHighLight(boolean z16);

    void setFlexBasis(float f16);

    void setFlexGrow(float f16);

    void setFlexShrink(float f16);

    void setFrameImpl(KRect kRect, VoidCallback voidCallback);

    void setHeight(float f16);

    void setHeightPercent(float f16);

    void setIsRefreshing(boolean z16);

    void setLeft(float f16);

    void setLeftPercent(float f16);

    void setMarginBottom(float f16);

    void setMarginBottomPercent(float f16);

    void setMarginLeft(float f16);

    void setMarginLeftPercent(float f16);

    void setMarginRight(float f16);

    void setMarginRightPercent(float f16);

    void setMarginTop(float f16);

    void setMarginTopPercent(float f16);

    void setMaxHeight(float f16);

    void setMaxWidth(float f16);

    void setMinHeight(float f16);

    void setMinWidth(float f16);

    void setOnClickCallback(KViewOnClickCallback kViewOnClickCallback);

    void setOnLongClickCallback(KViewOnLongClickCallback kViewOnLongClickCallback);

    void setOnTouchCallback(KViewOnTouchCallback kViewOnTouchCallback);

    void setPaddingBottom(float f16);

    void setPaddingBottomPercent(float f16);

    void setPaddingLeft(float f16);

    void setPaddingLeftPercent(float f16);

    void setPaddingRight(float f16);

    void setPaddingRightPercent(float f16);

    void setPaddingTop(float f16);

    void setPaddingTopPercent(float f16);

    void setPositionType(PositionType positionType);

    void setReportId(String str);

    void setRight(float f16);

    void setRightPercent(float f16);

    void setRotation(float f16);

    void setScaleX(float f16);

    void setScaleY(float f16);

    void setSecure(boolean z16);

    void setShadowColor(DynamicColor dynamicColor);

    void setShadowOffset(float f16);

    void setShadowRadius(float f16);

    void setSupportDynamicSize(boolean z16);

    void setTop(float f16);

    void setTopLeftCornerRadius(float f16);

    void setTopPercent(float f16);

    void setTopRightCornerRadius(float f16);

    void setTranslateX(float f16);

    void setTranslateY(float f16);

    void setViewId(String str);

    void setVisible(Visible visible);

    void setWidth(float f16);

    void setWidthPercent(float f16);
}
