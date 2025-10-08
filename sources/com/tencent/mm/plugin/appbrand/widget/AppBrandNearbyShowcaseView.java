package com.tencent.mm.plugin.appbrand.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* loaded from: classes3.dex */
public final class AppBrandNearbyShowcaseView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public int f85719d;

    /* renamed from: e, reason: collision with root package name */
    public int f85720e;

    public AppBrandNearbyShowcaseView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f85719d = is4.a.b(getContext(), 25);
        this.f85720e = is4.a.b(getContext(), 19);
    }

    public final void a() {
        if (getChildCount() > 0) {
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = getChildAt(childCount);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                ViewGroup.LayoutParams layoutParams2 = childAt.getLayoutParams();
                int i16 = this.f85719d;
                layoutParams2.height = i16;
                layoutParams.width = i16;
                ((FrameLayout.LayoutParams) childAt.getLayoutParams()).gravity |= 5;
                ((FrameLayout.LayoutParams) childAt.getLayoutParams()).rightMargin = this.f85720e * childCount;
            }
            requestLayout();
            invalidate();
        }
    }

    public int getExpandDuration() {
        if (getChildCount() <= 1) {
            return 0;
        }
        return ((getChildCount() - 2) * 50) + 200;
    }

    public void setIconGap(int i16) {
        if (i16 < 0 || this.f85720e == i16) {
            return;
        }
        this.f85720e = i16;
        a();
    }

    public void setIconLayerCount(int i16) {
        if (i16 < 0 || i16 == getChildCount()) {
            return;
        }
        if (i16 > getChildCount()) {
            int childCount = i16 - getChildCount();
            for (int i17 = 0; i17 < childCount; i17++) {
                View imageView = new ImageView(getContext());
                int i18 = this.f85719d;
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i18, i18);
                layoutParams.gravity = 16;
                addViewInLayout(imageView, 0, layoutParams, true);
            }
        } else if (i16 < getChildCount()) {
            removeViewsInLayout(0, getChildCount() - i16);
        }
        a();
    }

    public void setIconSize(int i16) {
        if (i16 <= 0 || i16 == this.f85719d) {
            return;
        }
        this.f85719d = i16;
        a();
    }

    public AppBrandNearbyShowcaseView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f85719d = is4.a.b(getContext(), 25);
        this.f85720e = is4.a.b(getContext(), 19);
    }
}
