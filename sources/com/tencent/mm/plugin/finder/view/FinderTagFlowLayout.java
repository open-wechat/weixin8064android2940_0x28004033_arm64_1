package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public class FinderTagFlowLayout extends ViewGroup {

    /* renamed from: d, reason: collision with root package name */
    public final List f123653d;

    /* renamed from: e, reason: collision with root package name */
    public final List f123654e;

    /* renamed from: f, reason: collision with root package name */
    public final List f123655f;

    /* renamed from: g, reason: collision with root package name */
    public int f123656g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f123657h;

    /* renamed from: i, reason: collision with root package name */
    public List f123658i;

    public FinderTagFlowLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f123653d = new ArrayList();
        this.f123654e = new ArrayList();
        this.f123655f = new ArrayList();
        this.f123657h = false;
        this.f123658i = new ArrayList();
        this.f123656g = -1;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        int i26;
        FinderTagFlowLayout finderTagFlowLayout = this;
        List list = finderTagFlowLayout.f123653d;
        ((ArrayList) list).clear();
        List list2 = finderTagFlowLayout.f123654e;
        ((ArrayList) list2).clear();
        List list3 = finderTagFlowLayout.f123655f;
        ((ArrayList) list3).clear();
        finderTagFlowLayout.f123658i.clear();
        int width = getWidth();
        int childCount = getChildCount();
        int i27 = 0;
        int iMax = 0;
        int i28 = 0;
        while (true) {
            i26 = 8;
            if (i27 >= childCount) {
                break;
            }
            View childAt = finderTagFlowLayout.getChildAt(i27);
            if (childAt.getVisibility() != 8) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                if (measuredWidth + i28 + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin > (width - getPaddingLeft()) - getPaddingRight()) {
                    ((ArrayList) list2).add(Integer.valueOf(iMax));
                    ((ArrayList) list).add(finderTagFlowLayout.f123658i);
                    ((ArrayList) list3).add(Integer.valueOf(i28));
                    iMax = marginLayoutParams.topMargin + measuredHeight + marginLayoutParams.bottomMargin;
                    finderTagFlowLayout.f123658i = new ArrayList();
                    i28 = 0;
                }
                i28 += measuredWidth + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
                iMax = Math.max(iMax, measuredHeight + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin);
                finderTagFlowLayout.f123658i.add(childAt);
            }
            i27++;
        }
        ((ArrayList) list2).add(Integer.valueOf(iMax));
        ((ArrayList) list3).add(Integer.valueOf(i28));
        ((ArrayList) list).add(finderTagFlowLayout.f123658i);
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int size = ((ArrayList) list).size();
        int i29 = 0;
        while (i29 < size) {
            finderTagFlowLayout.f123658i = (List) ((ArrayList) list).get(i29);
            int iIntValue = ((Integer) ((ArrayList) list2).get(i29)).intValue();
            int iIntValue2 = ((Integer) ((ArrayList) list3).get(i29)).intValue();
            int i36 = finderTagFlowLayout.f123656g;
            if (i36 == -1) {
                paddingLeft = getPaddingLeft();
            } else if (i36 == 0) {
                paddingLeft = ((width - iIntValue2) / 2) + getPaddingLeft();
            } else if (i36 == 1) {
                paddingLeft = (width - (iIntValue2 + getPaddingLeft())) - getPaddingRight();
                Collections.reverse(finderTagFlowLayout.f123658i);
            }
            int i37 = 0;
            while (i37 < finderTagFlowLayout.f123658i.size()) {
                View view = (View) finderTagFlowLayout.f123658i.get(i37);
                if (view.getVisibility() != i26) {
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                    int i38 = marginLayoutParams2.leftMargin + paddingLeft;
                    int i39 = marginLayoutParams2.topMargin;
                    int measuredHeight2 = paddingTop + i39;
                    if (finderTagFlowLayout.f123657h && i39 + view.getMeasuredHeight() < iIntValue) {
                        measuredHeight2 = (((iIntValue - marginLayoutParams2.topMargin) - view.getMeasuredHeight()) / 2) + paddingTop + marginLayoutParams2.topMargin;
                    }
                    int i46 = measuredHeight2;
                    view.layout(i38, i46, view.getMeasuredWidth() + i38, i46 + view.getMeasuredHeight());
                    paddingLeft += view.getMeasuredWidth() + marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin;
                }
                i37++;
                i26 = 8;
                finderTagFlowLayout = this;
            }
            paddingTop += iIntValue;
            i29++;
            i26 = 8;
            finderTagFlowLayout = this;
        }
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        int i18;
        int size = View.MeasureSpec.getSize(i16);
        int mode = View.MeasureSpec.getMode(i16);
        int size2 = View.MeasureSpec.getSize(i17);
        int mode2 = View.MeasureSpec.getMode(i17);
        int childCount = getChildCount();
        int i19 = 0;
        int iMax = 0;
        int i26 = 0;
        int i27 = 0;
        int i28 = 0;
        while (i19 < childCount) {
            View childAt = getChildAt(i19);
            if (childAt.getVisibility() == 8) {
                if (i19 == childCount - 1) {
                    iMax = Math.max(i26, iMax);
                    i28 += i27;
                }
                i18 = size2;
            } else {
                measureChild(childAt, i16, i17);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
                i18 = size2;
                int measuredWidth = childAt.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
                int measuredHeight = childAt.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                int i29 = i26 + measuredWidth;
                if (i29 > (size - getPaddingLeft()) - getPaddingRight()) {
                    iMax = Math.max(iMax, i26);
                    i28 += i27;
                } else {
                    measuredHeight = Math.max(i27, measuredHeight);
                    measuredWidth = i29;
                }
                if (i19 == childCount - 1) {
                    iMax = Math.max(measuredWidth, iMax);
                    i28 += measuredHeight;
                }
                i27 = measuredHeight;
                i26 = measuredWidth;
            }
            i19++;
            size2 = i18;
        }
        int i36 = size2;
        if (mode != 1073741824) {
            size = getPaddingRight() + iMax + getPaddingLeft();
        }
        setMeasuredDimension(size, mode2 == 1073741824 ? i36 : i28 + getPaddingTop() + getPaddingBottom());
    }

    public void setChildAlignCenterVertical(boolean z16) {
        this.f123657h = z16;
    }

    public void setGravity(int i16) {
        this.f123656g = i16;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ViewGroup.MarginLayoutParams(layoutParams);
    }

    public FinderTagFlowLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
