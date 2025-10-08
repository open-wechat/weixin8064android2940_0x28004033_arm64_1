package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import g4.o1;
import g4.y;
import g4.y0;
import java.util.WeakHashMap;
import l9.a;

/* loaded from: classes12.dex */
public class FlowLayout extends ViewGroup {

    /* renamed from: d */
    public int f26142d;

    /* renamed from: e */
    public int f26143e;

    /* renamed from: f */
    public boolean f26144f;

    public FlowLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public int getItemSpacing() {
        return this.f26143e;
    }

    public int getLineSpacing() {
        return this.f26142d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        int iB;
        int iC;
        if (getChildCount() == 0) {
            return;
        }
        WeakHashMap weakHashMap = o1.f235921a;
        boolean z17 = y0.d(this) == 1;
        int paddingRight = z17 ? getPaddingRight() : getPaddingLeft();
        int paddingLeft = z17 ? getPaddingLeft() : getPaddingRight();
        int paddingTop = getPaddingTop();
        int i26 = (i18 - i16) - paddingLeft;
        int measuredWidth = paddingRight;
        int i27 = paddingTop;
        for (int i28 = 0; i28 < getChildCount(); i28++) {
            View childAt = getChildAt(i28);
            if (childAt.getVisibility() != 8) {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    iC = y.c(marginLayoutParams);
                    iB = y.b(marginLayoutParams);
                } else {
                    iB = 0;
                    iC = 0;
                }
                int measuredWidth2 = measuredWidth + iC + childAt.getMeasuredWidth();
                if (!this.f26144f && measuredWidth2 > i26) {
                    i27 = this.f26142d + paddingTop;
                    measuredWidth = paddingRight;
                }
                int i29 = measuredWidth + iC;
                int measuredWidth3 = childAt.getMeasuredWidth() + i29;
                int measuredHeight = childAt.getMeasuredHeight() + i27;
                if (z17) {
                    childAt.layout(i26 - measuredWidth3, i27, (i26 - measuredWidth) - iC, measuredHeight);
                } else {
                    childAt.layout(i29, i27, measuredWidth3, measuredHeight);
                }
                measuredWidth += iC + iB + childAt.getMeasuredWidth() + this.f26143e;
                paddingTop = measuredHeight;
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        int i18;
        int i19;
        int i26;
        int size = View.MeasureSpec.getSize(i16);
        int mode = View.MeasureSpec.getMode(i16);
        int size2 = View.MeasureSpec.getSize(i17);
        int mode2 = View.MeasureSpec.getMode(i17);
        int i27 = Integer.MIN_VALUE;
        int i28 = (mode == Integer.MIN_VALUE || mode == 1073741824) ? size : Integer.MAX_VALUE;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = i28 - getPaddingRight();
        int i29 = paddingTop;
        int i36 = 0;
        int i37 = 0;
        while (i36 < getChildCount()) {
            View childAt = getChildAt(i36);
            if (childAt.getVisibility() != 8) {
                measureChild(childAt, i16, i17);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    i26 = marginLayoutParams.leftMargin + 0;
                    i19 = marginLayoutParams.rightMargin + 0;
                } else {
                    i19 = 0;
                    i26 = 0;
                }
                if (paddingLeft + i26 + childAt.getMeasuredWidth() > paddingRight && !this.f26144f) {
                    paddingLeft = getPaddingLeft();
                    i29 = this.f26142d + paddingTop;
                }
                int measuredWidth = paddingLeft + i26 + childAt.getMeasuredWidth();
                paddingTop = childAt.getMeasuredHeight() + i29;
                if (measuredWidth > i37) {
                    i37 = measuredWidth;
                }
                paddingLeft += i26 + i19 + childAt.getMeasuredWidth() + this.f26143e;
            }
            i36++;
            i27 = Integer.MIN_VALUE;
        }
        int i38 = i27;
        if (mode != i38) {
            i18 = 1073741824;
            if (mode != 1073741824) {
                size = i37;
            }
        } else {
            i18 = 1073741824;
            size = Math.min(i37, size);
        }
        if (mode2 == i38) {
            size2 = Math.min(paddingTop, size2);
        } else if (mode2 != i18) {
            size2 = paddingTop;
        }
        setMeasuredDimension(size, size2);
    }

    public void setItemSpacing(int i16) {
        this.f26143e = i16;
    }

    public void setLineSpacing(int i16) {
        this.f26142d = i16;
    }

    public void setSingleLine(boolean z16) {
        this.f26144f = z16;
    }

    public FlowLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f26144f = false;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, a.f296762l, 0, 0);
        this.f26142d = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
        this.f26143e = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        typedArrayObtainStyledAttributes.recycle();
    }
}
