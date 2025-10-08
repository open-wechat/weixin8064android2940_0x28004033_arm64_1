package com.tencent.kinda.framework.widget.base;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import com.tencent.kinda.framework.animate.KindaGlobalAnimator;
import com.tencent.kinda.framework.widget.tools.ColorUtil;
import com.tencent.kinda.gen.Align;
import com.tencent.kinda.gen.DynamicColor;
import com.tencent.kinda.gen.IUIPagePlatformDelegate;
import com.tencent.kinda.gen.KPoint;
import com.tencent.kinda.gen.KRect;
import com.tencent.kinda.gen.KView;
import com.tencent.kinda.gen.KViewOnClickCallback;
import com.tencent.kinda.gen.KViewOnLongClickCallback;
import com.tencent.kinda.gen.KViewOnTouchCallback;
import com.tencent.kinda.gen.PositionType;
import com.tencent.kinda.gen.StatesType;
import com.tencent.kinda.gen.TraitsType;
import com.tencent.kinda.gen.Visible;
import com.tencent.kinda.gen.VoidCallback;
import com.tencent.kinda.gen.VoidKRectCallback;
import java.util.Objects;

/* loaded from: classes15.dex */
public class KViewAnimatorProxy implements KView {
    private KView mKView;

    public KViewAnimatorProxy(KView kView) {
        this.mKView = kView;
    }

    @Override // com.tencent.kinda.gen.KView
    public void accessibilityClickFrom(KView kView) {
    }

    @Override // com.tencent.kinda.gen.KView
    public void accessibilityStatesType(StatesType statesType) {
    }

    @Override // com.tencent.kinda.gen.KView
    public void accessibilityTraitsType(TraitsType traitsType) {
    }

    @Override // com.tencent.kinda.gen.KView
    public void addBlurEffect(int i16) {
    }

    @Override // com.tencent.kinda.gen.KView
    public void autoHeight() {
    }

    @Override // com.tencent.kinda.gen.KView
    public void autoWidth() {
    }

    @Override // com.tencent.kinda.gen.KView
    public KPoint convertPointToScreen(KPoint kPoint) {
        return null;
    }

    @Override // com.tencent.kinda.gen.KView
    public KPoint convertPointToView(KPoint kPoint, KView kView) {
        return null;
    }

    @Override // com.tencent.kinda.gen.KView
    public void expandHitSize(float f16, float f17) {
    }

    @Override // com.tencent.kinda.gen.KView
    public float getAbsoluteOriginXInScreen() {
        return 0.0f;
    }

    @Override // com.tencent.kinda.gen.KView
    public float getAbsoluteOriginXInScreenDP() {
        return 0.0f;
    }

    @Override // com.tencent.kinda.gen.KView
    public float getAbsoluteOriginYInScreen() {
        return 0.0f;
    }

    @Override // com.tencent.kinda.gen.KView
    public float getAbsoluteOriginYInScreenDP() {
        return 0.0f;
    }

    @Override // com.tencent.kinda.gen.KView
    public String getAccessibilityString() {
        return null;
    }

    @Override // com.tencent.kinda.gen.KView
    public boolean getAccessible() {
        return false;
    }

    @Override // com.tencent.kinda.gen.KView
    public Align getAlignSelf() {
        return null;
    }

    @Override // com.tencent.kinda.gen.KView
    public float getAlpha() {
        return 0.0f;
    }

    @Override // com.tencent.kinda.gen.KView
    public float getAspectRatio() {
        return 0.0f;
    }

    @Override // com.tencent.kinda.gen.KView
    public DynamicColor getBackgroundColor() {
        return null;
    }

    @Override // com.tencent.kinda.gen.KView
    public DynamicColor getBorderColor() {
        return null;
    }

    @Override // com.tencent.kinda.gen.KView
    public DynamicColor getBorderPressedColor() {
        return null;
    }

    @Override // com.tencent.kinda.gen.KView
    public float getBorderWidth() {
        return 0.0f;
    }

    @Override // com.tencent.kinda.gen.KView
    public float getBottom() {
        return 0.0f;
    }

    @Override // com.tencent.kinda.gen.KView
    public float getBottomLeftCornerRadius() {
        return 0.0f;
    }

    @Override // com.tencent.kinda.gen.KView
    public float getBottomPercent() {
        return 0.0f;
    }

    @Override // com.tencent.kinda.gen.KView
    public float getBottomRightCornerRadius() {
        return 0.0f;
    }

    @Override // com.tencent.kinda.gen.KView
    public boolean getClickable() {
        return false;
    }

    @Override // com.tencent.kinda.gen.KView
    public float getCornerRadius() {
        return 0.0f;
    }

    @Override // com.tencent.kinda.gen.KView
    public boolean getDisableHighlightDarkMode() {
        return false;
    }

    @Override // com.tencent.kinda.gen.KView
    public boolean getEnableHighLight() {
        return false;
    }

    @Override // com.tencent.kinda.gen.KView
    public float getFlexBasis() {
        return 0.0f;
    }

    @Override // com.tencent.kinda.gen.KView
    public float getFlexGrow() {
        return 0.0f;
    }

    @Override // com.tencent.kinda.gen.KView
    public float getFlexShrink() {
        return 0.0f;
    }

    @Override // com.tencent.kinda.gen.KView
    public float getFrameOriginX() {
        return 0.0f;
    }

    @Override // com.tencent.kinda.gen.KView
    public float getFrameOriginY() {
        return 0.0f;
    }

    @Override // com.tencent.kinda.gen.KView
    public float getHeight() {
        return 0.0f;
    }

    @Override // com.tencent.kinda.gen.KView
    public float getHeightPercent() {
        return 0.0f;
    }

    @Override // com.tencent.kinda.gen.KView
    public boolean getIsRefreshing() {
        return false;
    }

    @Override // com.tencent.kinda.gen.KView
    public float getLeft() {
        return 0.0f;
    }

    @Override // com.tencent.kinda.gen.KView
    public float getLeftPercent() {
        return 0.0f;
    }

    @Override // com.tencent.kinda.gen.KView
    public float getMarginBottom() {
        return this.mKView.getMarginBottom();
    }

    @Override // com.tencent.kinda.gen.KView
    public float getMarginBottomPercent() {
        return 0.0f;
    }

    @Override // com.tencent.kinda.gen.KView
    public float getMarginLeft() {
        return this.mKView.getMarginLeft();
    }

    @Override // com.tencent.kinda.gen.KView
    public float getMarginLeftPercent() {
        return 0.0f;
    }

    @Override // com.tencent.kinda.gen.KView
    public float getMarginRight() {
        return this.mKView.getMarginRight();
    }

    @Override // com.tencent.kinda.gen.KView
    public float getMarginRightPercent() {
        return 0.0f;
    }

    @Override // com.tencent.kinda.gen.KView
    public float getMarginTop() {
        return this.mKView.getMarginTop();
    }

    @Override // com.tencent.kinda.gen.KView
    public float getMarginTopPercent() {
        return 0.0f;
    }

    @Override // com.tencent.kinda.gen.KView
    public float getMaxHeight() {
        return 0.0f;
    }

    @Override // com.tencent.kinda.gen.KView
    public float getMaxWidth() {
        return 0.0f;
    }

    @Override // com.tencent.kinda.gen.KView
    public float getMinHeight() {
        return 0.0f;
    }

    @Override // com.tencent.kinda.gen.KView
    public float getMinWidth() {
        return 0.0f;
    }

    @Override // com.tencent.kinda.gen.KView
    public float getPaddingBottom() {
        return 0.0f;
    }

    @Override // com.tencent.kinda.gen.KView
    public float getPaddingBottomPercent() {
        return 0.0f;
    }

    @Override // com.tencent.kinda.gen.KView
    public float getPaddingLeft() {
        return 0.0f;
    }

    @Override // com.tencent.kinda.gen.KView
    public float getPaddingLeftPercent() {
        return 0.0f;
    }

    @Override // com.tencent.kinda.gen.KView
    public float getPaddingRight() {
        return 0.0f;
    }

    @Override // com.tencent.kinda.gen.KView
    public float getPaddingRightPercent() {
        return 0.0f;
    }

    @Override // com.tencent.kinda.gen.KView
    public float getPaddingTop() {
        return 0.0f;
    }

    @Override // com.tencent.kinda.gen.KView
    public float getPaddingTopPercent() {
        return 0.0f;
    }

    @Override // com.tencent.kinda.gen.KView
    public PositionType getPositionType() {
        return null;
    }

    @Override // com.tencent.kinda.gen.KView
    public String getReportId() {
        return null;
    }

    @Override // com.tencent.kinda.gen.KView
    public float getRight() {
        return 0.0f;
    }

    @Override // com.tencent.kinda.gen.KView
    public float getRightPercent() {
        return 0.0f;
    }

    @Override // com.tencent.kinda.gen.KView
    public float getRotation() {
        return 0.0f;
    }

    @Override // com.tencent.kinda.gen.KView
    public float getScaleX() {
        return 0.0f;
    }

    @Override // com.tencent.kinda.gen.KView
    public float getScaleY() {
        return 0.0f;
    }

    @Override // com.tencent.kinda.gen.KView
    public boolean getSecure() {
        return false;
    }

    @Override // com.tencent.kinda.gen.KView
    public DynamicColor getShadowColor() {
        return null;
    }

    @Override // com.tencent.kinda.gen.KView
    public float getShadowOffset() {
        return 0.0f;
    }

    @Override // com.tencent.kinda.gen.KView
    public float getShadowRadius() {
        return 0.0f;
    }

    @Override // com.tencent.kinda.gen.KView
    public boolean getSupportDynamicSize() {
        return false;
    }

    @Override // com.tencent.kinda.gen.KView
    public float getTop() {
        return 0.0f;
    }

    @Override // com.tencent.kinda.gen.KView
    public float getTopLeftCornerRadius() {
        return 0.0f;
    }

    @Override // com.tencent.kinda.gen.KView
    public float getTopPercent() {
        return 0.0f;
    }

    @Override // com.tencent.kinda.gen.KView
    public float getTopRightCornerRadius() {
        return 0.0f;
    }

    @Override // com.tencent.kinda.gen.KView
    public float getTranslateX() {
        return 0.0f;
    }

    @Override // com.tencent.kinda.gen.KView
    public float getTranslateY() {
        return 0.0f;
    }

    @Override // com.tencent.kinda.gen.KView
    public String getViewId() {
        return null;
    }

    @Override // com.tencent.kinda.gen.KView
    public Visible getVisible() {
        return null;
    }

    @Override // com.tencent.kinda.gen.KView
    public float getWidth() {
        return 0.0f;
    }

    @Override // com.tencent.kinda.gen.KView
    public float getWidthPercent() {
        return 0.0f;
    }

    @Override // com.tencent.kinda.gen.KView
    public void initWithPlatformDelegate(IUIPagePlatformDelegate iUIPagePlatformDelegate) {
    }

    @Override // com.tencent.kinda.gen.KView
    public void removeBlurEffect() {
    }

    @Override // com.tencent.kinda.gen.KView
    public void requestFrameImpl(VoidKRectCallback voidKRectCallback) {
    }

    @Override // com.tencent.kinda.gen.KView
    public void requestLayout() {
    }

    @Override // com.tencent.kinda.gen.KView
    public void setAccessibilityString(String str) {
    }

    @Override // com.tencent.kinda.gen.KView
    public void setAccessible(boolean z16) {
    }

    @Override // com.tencent.kinda.gen.KView
    public void setAlignSelf(Align align) {
    }

    @Override // com.tencent.kinda.gen.KView
    public void setAlpha(float f16) {
        KView kView = this.mKView;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(kView, "alpha", kView.getAlpha(), f16);
        objectAnimatorOfFloat.setDuration(KindaGlobalAnimator.animateDuration());
        KindaGlobalAnimator.addAnimator(objectAnimatorOfFloat);
    }

    @Override // com.tencent.kinda.gen.KView
    public void setAspectRatio(float f16) {
    }

    @Override // com.tencent.kinda.gen.KView
    public void setBackgroundColor(DynamicColor dynamicColor) {
        ValueAnimator valueAnimatorOfArgb = ValueAnimator.ofArgb((int) ColorUtil.getColorByMode(this.mKView.getBackgroundColor()), (int) ColorUtil.getColorByMode(dynamicColor));
        valueAnimatorOfArgb.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tencent.kinda.framework.widget.base.KViewAnimatorProxy.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                long jIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                KViewAnimatorProxy.this.mKView.setBackgroundColor(new DynamicColor(jIntValue, 0L));
                Objects.toString(KViewAnimatorProxy.this.mKView);
                Long.toHexString(ColorUtil.absColor(jIntValue));
            }
        });
        KindaGlobalAnimator.addAnimator(valueAnimatorOfArgb);
    }

    @Override // com.tencent.kinda.gen.KView
    public void setBorderColor(DynamicColor dynamicColor) {
    }

    @Override // com.tencent.kinda.gen.KView
    public void setBorderPressedColor(DynamicColor dynamicColor) {
    }

    @Override // com.tencent.kinda.gen.KView
    public void setBorderWidth(float f16) {
    }

    @Override // com.tencent.kinda.gen.KView
    public void setBottom(float f16) {
        KView kView = this.mKView;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(kView, "bottom", kView.getBottom(), f16);
        objectAnimatorOfFloat.setDuration(KindaGlobalAnimator.animateDuration());
        KindaGlobalAnimator.addAnimator(objectAnimatorOfFloat);
    }

    @Override // com.tencent.kinda.gen.KView
    public void setBottomLeftCornerRadius(float f16) {
    }

    @Override // com.tencent.kinda.gen.KView
    public void setBottomPercent(float f16) {
    }

    @Override // com.tencent.kinda.gen.KView
    public void setBottomRightCornerRadius(float f16) {
    }

    @Override // com.tencent.kinda.gen.KView
    public void setClickable(boolean z16) {
    }

    @Override // com.tencent.kinda.gen.KView
    public void setCornerRadius(float f16) {
    }

    @Override // com.tencent.kinda.gen.KView
    public void setDisableHighlightDarkMode(boolean z16) {
    }

    @Override // com.tencent.kinda.gen.KView
    public void setEnableHighLight(boolean z16) {
    }

    @Override // com.tencent.kinda.gen.KView
    public void setFlexBasis(float f16) {
    }

    @Override // com.tencent.kinda.gen.KView
    public void setFlexGrow(float f16) {
    }

    @Override // com.tencent.kinda.gen.KView
    public void setFlexShrink(float f16) {
    }

    @Override // com.tencent.kinda.gen.KView
    public void setFrameImpl(KRect kRect, VoidCallback voidCallback) {
    }

    @Override // com.tencent.kinda.gen.KView
    public void setHeight(float f16) {
        KView kView = this.mKView;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(kView, "height", kView.getHeight(), f16);
        objectAnimatorOfFloat.setDuration(KindaGlobalAnimator.animateDuration());
        KindaGlobalAnimator.addAnimator(objectAnimatorOfFloat);
    }

    @Override // com.tencent.kinda.gen.KView
    public void setHeightPercent(float f16) {
    }

    @Override // com.tencent.kinda.gen.KView
    public void setIsRefreshing(boolean z16) {
    }

    @Override // com.tencent.kinda.gen.KView
    public void setLeft(float f16) {
        KView kView = this.mKView;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(kView, "left", kView.getLeft(), f16);
        objectAnimatorOfFloat.setDuration(KindaGlobalAnimator.animateDuration());
        KindaGlobalAnimator.addAnimator(objectAnimatorOfFloat);
    }

    @Override // com.tencent.kinda.gen.KView
    public void setLeftPercent(float f16) {
    }

    @Override // com.tencent.kinda.gen.KView
    public void setMarginBottom(float f16) {
        KView kView = this.mKView;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(kView, "marginBottom", kView.getMarginBottom(), f16);
        objectAnimatorOfFloat.setDuration(KindaGlobalAnimator.animateDuration());
        KindaGlobalAnimator.addAnimator(objectAnimatorOfFloat);
    }

    @Override // com.tencent.kinda.gen.KView
    public void setMarginBottomPercent(float f16) {
    }

    @Override // com.tencent.kinda.gen.KView
    public void setMarginLeft(float f16) {
        KView kView = this.mKView;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(kView, "marginLeft", kView.getMarginLeft(), f16);
        objectAnimatorOfFloat.setDuration(KindaGlobalAnimator.animateDuration());
        KindaGlobalAnimator.addAnimator(objectAnimatorOfFloat);
    }

    @Override // com.tencent.kinda.gen.KView
    public void setMarginLeftPercent(float f16) {
    }

    @Override // com.tencent.kinda.gen.KView
    public void setMarginRight(float f16) {
        KView kView = this.mKView;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(kView, "marginRight", kView.getMarginRight(), f16);
        objectAnimatorOfFloat.setDuration(KindaGlobalAnimator.animateDuration());
        KindaGlobalAnimator.addAnimator(objectAnimatorOfFloat);
    }

    @Override // com.tencent.kinda.gen.KView
    public void setMarginRightPercent(float f16) {
    }

    @Override // com.tencent.kinda.gen.KView
    public void setMarginTop(float f16) {
        KView kView = this.mKView;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(kView, "marginTop", kView.getMarginTop(), f16);
        objectAnimatorOfFloat.setDuration(KindaGlobalAnimator.animateDuration());
        KindaGlobalAnimator.addAnimator(objectAnimatorOfFloat);
    }

    @Override // com.tencent.kinda.gen.KView
    public void setMarginTopPercent(float f16) {
    }

    @Override // com.tencent.kinda.gen.KView
    public void setMaxHeight(float f16) {
    }

    @Override // com.tencent.kinda.gen.KView
    public void setMaxWidth(float f16) {
    }

    @Override // com.tencent.kinda.gen.KView
    public void setMinHeight(float f16) {
    }

    @Override // com.tencent.kinda.gen.KView
    public void setMinWidth(float f16) {
    }

    @Override // com.tencent.kinda.gen.KView
    public void setOnClickCallback(KViewOnClickCallback kViewOnClickCallback) {
    }

    @Override // com.tencent.kinda.gen.KView
    public void setOnLongClickCallback(KViewOnLongClickCallback kViewOnLongClickCallback) {
    }

    @Override // com.tencent.kinda.gen.KView
    public void setOnTouchCallback(KViewOnTouchCallback kViewOnTouchCallback) {
    }

    @Override // com.tencent.kinda.gen.KView
    public void setPaddingBottom(float f16) {
    }

    @Override // com.tencent.kinda.gen.KView
    public void setPaddingBottomPercent(float f16) {
    }

    @Override // com.tencent.kinda.gen.KView
    public void setPaddingLeft(float f16) {
    }

    @Override // com.tencent.kinda.gen.KView
    public void setPaddingLeftPercent(float f16) {
    }

    @Override // com.tencent.kinda.gen.KView
    public void setPaddingRight(float f16) {
    }

    @Override // com.tencent.kinda.gen.KView
    public void setPaddingRightPercent(float f16) {
    }

    @Override // com.tencent.kinda.gen.KView
    public void setPaddingTop(float f16) {
    }

    @Override // com.tencent.kinda.gen.KView
    public void setPaddingTopPercent(float f16) {
    }

    @Override // com.tencent.kinda.gen.KView
    public void setPositionType(PositionType positionType) {
    }

    @Override // com.tencent.kinda.gen.KView
    public void setReportId(String str) {
    }

    @Override // com.tencent.kinda.gen.KView
    public void setRight(float f16) {
        KView kView = this.mKView;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(kView, "right", kView.getRight(), f16);
        objectAnimatorOfFloat.setDuration(KindaGlobalAnimator.animateDuration());
        KindaGlobalAnimator.addAnimator(objectAnimatorOfFloat);
    }

    @Override // com.tencent.kinda.gen.KView
    public void setRightPercent(float f16) {
    }

    @Override // com.tencent.kinda.gen.KView
    public void setRotation(float f16) {
        KView kView = this.mKView;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(kView, "rotation", kView.getRotation(), f16);
        objectAnimatorOfFloat.setDuration(KindaGlobalAnimator.animateDuration());
        KindaGlobalAnimator.addAnimator(objectAnimatorOfFloat);
    }

    @Override // com.tencent.kinda.gen.KView
    public void setScaleX(float f16) {
        KView kView = this.mKView;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(kView, "scaleX", kView.getScaleX(), f16);
        objectAnimatorOfFloat.setDuration(KindaGlobalAnimator.animateDuration());
        KindaGlobalAnimator.addAnimator(objectAnimatorOfFloat);
    }

    @Override // com.tencent.kinda.gen.KView
    public void setScaleY(float f16) {
        KView kView = this.mKView;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(kView, "scaleY", kView.getScaleY(), f16);
        objectAnimatorOfFloat.setDuration(KindaGlobalAnimator.animateDuration());
        KindaGlobalAnimator.addAnimator(objectAnimatorOfFloat);
    }

    @Override // com.tencent.kinda.gen.KView
    public void setSecure(boolean z16) {
    }

    @Override // com.tencent.kinda.gen.KView
    public void setShadowColor(DynamicColor dynamicColor) {
    }

    @Override // com.tencent.kinda.gen.KView
    public void setShadowOffset(float f16) {
    }

    @Override // com.tencent.kinda.gen.KView
    public void setShadowRadius(float f16) {
    }

    @Override // com.tencent.kinda.gen.KView
    public void setSupportDynamicSize(boolean z16) {
    }

    @Override // com.tencent.kinda.gen.KView
    public void setTop(float f16) {
        KView kView = this.mKView;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(kView, "top", kView.getTop(), f16);
        objectAnimatorOfFloat.setDuration(KindaGlobalAnimator.animateDuration());
        KindaGlobalAnimator.addAnimator(objectAnimatorOfFloat);
    }

    @Override // com.tencent.kinda.gen.KView
    public void setTopLeftCornerRadius(float f16) {
    }

    @Override // com.tencent.kinda.gen.KView
    public void setTopPercent(float f16) {
    }

    @Override // com.tencent.kinda.gen.KView
    public void setTopRightCornerRadius(float f16) {
    }

    @Override // com.tencent.kinda.gen.KView
    public void setTranslateX(float f16) {
        KView kView = this.mKView;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(kView, "translateX", kView.getTranslateX(), f16);
        objectAnimatorOfFloat.setDuration(KindaGlobalAnimator.animateDuration());
        KindaGlobalAnimator.addAnimator(objectAnimatorOfFloat);
    }

    @Override // com.tencent.kinda.gen.KView
    public void setTranslateY(float f16) {
        KView kView = this.mKView;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(kView, "translateY", kView.getTranslateY(), f16);
        objectAnimatorOfFloat.setDuration(KindaGlobalAnimator.animateDuration());
        KindaGlobalAnimator.addAnimator(objectAnimatorOfFloat);
    }

    @Override // com.tencent.kinda.gen.KView
    public void setViewId(String str) {
    }

    @Override // com.tencent.kinda.gen.KView
    public void setVisible(Visible visible) {
    }

    @Override // com.tencent.kinda.gen.KView
    public void setWidth(float f16) {
        KView kView = this.mKView;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(kView, "width", kView.getWidth(), f16);
        objectAnimatorOfFloat.setDuration(KindaGlobalAnimator.animateDuration());
        KindaGlobalAnimator.addAnimator(objectAnimatorOfFloat);
    }

    @Override // com.tencent.kinda.gen.KView
    public void setWidthPercent(float f16) {
    }
}
