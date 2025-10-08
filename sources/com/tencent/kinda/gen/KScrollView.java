package com.tencent.kinda.gen;

/* loaded from: classes10.dex */
public interface KScrollView extends KViewLayout {
    KPoint getContentOffset();

    boolean getScrollToDimissKeyboardEnabled();

    boolean getScrollWhenViewSizeEnough();

    boolean getShowScrollBar();

    void scrollTo(KView kView, float f16, float f17, boolean z16);

    void setContent(KView kView);

    void setContentInsect(float f16, float f17, float f18, float f19);

    void setContentOffset(KPoint kPoint);

    void setContentOffset(KPoint kPoint, boolean z16);

    void setOnScrollCallback(KScrollViewOnScrollCallback kScrollViewOnScrollCallback);

    void setScrollToDimissKeyboardEnabled(boolean z16);

    void setScrollWhenViewSizeEnough(boolean z16);

    void setShowScrollBar(boolean z16);
}
