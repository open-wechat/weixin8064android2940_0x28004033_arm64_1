package com.tencent.map.lib.models;

import android.graphics.Rect;

/* loaded from: classes11.dex */
public abstract class AccessibleTouchItem implements Comparable<AccessibleTouchItem> {
    public static final String MAP_DEFAULT_CONTENT_DESCRIPTION = "\u5730\u56fe";
    public static final int MIN_TOUCH_RADIUS = 20;
    public static final String MY_LOCATION_PREFIX = "\u6211\u7684\u4f4d\u7f6e";

    public abstract Rect getBounds();

    public abstract String getContentDescription();

    public abstract void onClick();

    @Override // java.lang.Comparable
    public int compareTo(AccessibleTouchItem accessibleTouchItem) {
        Rect bounds = getBounds();
        Rect bounds2 = accessibleTouchItem.getBounds();
        int i16 = bounds.top;
        int i17 = bounds2.top;
        return i16 != i17 ? i16 - i17 : bounds.left - bounds2.left;
    }
}
