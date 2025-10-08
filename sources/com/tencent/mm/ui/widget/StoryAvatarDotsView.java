package com.tencent.mm.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* loaded from: classes3.dex */
public final class StoryAvatarDotsView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public int f198027d;

    /* renamed from: e, reason: collision with root package name */
    public int f198028e;

    public StoryAvatarDotsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f198027d = is4.a.b(getContext(), 25);
        this.f198028e = is4.a.b(getContext(), 19);
    }

    public ImageView a(int i16) {
        return (ImageView) getChildAt((getChildCount() - 1) - i16);
    }

    public final void b() {
        if (getChildCount() > 0) {
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = getChildAt(childCount);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                ViewGroup.LayoutParams layoutParams2 = childAt.getLayoutParams();
                int i16 = this.f198027d;
                layoutParams2.height = i16;
                layoutParams.width = i16;
                ((FrameLayout.LayoutParams) childAt.getLayoutParams()).gravity |= 5;
                ((FrameLayout.LayoutParams) childAt.getLayoutParams()).rightMargin = this.f198028e * childCount;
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
        if (i16 < 0 || this.f198028e == i16) {
            return;
        }
        this.f198028e = i16;
        b();
    }

    public void setIconLayerCount(int i16) {
        if (i16 < 0 || i16 == getChildCount()) {
            return;
        }
        if (i16 > getChildCount()) {
            int childCount = i16 - getChildCount();
            for (int i17 = 0; i17 < childCount; i17++) {
                View imageView = new ImageView(getContext());
                int i18 = this.f198027d;
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i18, i18);
                layoutParams.gravity = 16;
                addViewInLayout(imageView, 0, layoutParams, true);
            }
        } else if (i16 < getChildCount()) {
            removeViewsInLayout(0, getChildCount() - i16);
        }
        b();
    }

    public void setIconSize(int i16) {
        if (i16 <= 0 || i16 == this.f198027d) {
            return;
        }
        this.f198027d = i16;
        b();
    }

    public StoryAvatarDotsView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f198027d = is4.a.b(getContext(), 25);
        this.f198028e = is4.a.b(getContext(), 19);
    }
}
