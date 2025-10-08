package com.tencent.mm.ui.base;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.sdk.platformtools.m2;
import hh0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import je0.c;

/* loaded from: classes3.dex */
public class FlowLayout extends ViewGroup {

    /* renamed from: d */
    public int f185652d;

    /* renamed from: e */
    public int f185653e;

    /* renamed from: f */
    public final LinkedList f185654f;

    /* renamed from: g */
    public int f185655g;

    /* renamed from: h */
    public int f185656h;

    public FlowLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f185652d = 0;
        this.f185653e = 0;
        this.f185654f = new LinkedList();
        this.f185655g = 0;
        this.f185656h = 0;
        a(context, attributeSet);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f261578h);
        try {
            this.f185652d = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
            this.f185653e = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 0);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.LayoutParams;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.LayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.LayoutParams(getContext(), attributeSet);
    }

    public int getLineCount() {
        return this.f185654f.size();
    }

    public int getRealLineCount() {
        return this.f185655g;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        int childCount = getChildCount();
        int i26 = i18 - i16;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        this.f185655g = 1;
        int i27 = 0;
        for (int i28 = 0; i28 < childCount; i28++) {
            View childAt = getChildAt(i28);
            if (childAt.getVisibility() != 8) {
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int paddingRight = paddingLeft + measuredWidth + getPaddingRight();
                LinkedList linkedList = this.f185654f;
                if (paddingRight > i26) {
                    paddingLeft = getPaddingLeft();
                    paddingTop += ((Integer) linkedList.get(i27)).intValue() + this.f185653e;
                    i27++;
                    this.f185655g++;
                }
                int iIntValue = ((((Integer) linkedList.get(i27)).intValue() - measuredHeight) / 2) + paddingTop;
                childAt.layout(paddingLeft, iIntValue, paddingLeft + measuredWidth, measuredHeight + iIntValue);
                paddingLeft += measuredWidth + this.f185652d;
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        int i18;
        int paddingTop;
        int paddingBottom;
        int i19;
        View view;
        if (View.MeasureSpec.getMode(i16) == 0) {
            m2.e("MicroMsg.FlowLayout", " getMode(widthMeasureSpec) == MeasureSpec.UNSPECIFIED", null);
        }
        int size = (View.MeasureSpec.getSize(i16) - getPaddingLeft()) - getPaddingRight();
        int size2 = (View.MeasureSpec.getSize(i17) - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        LinkedList linkedList = this.f185654f;
        linkedList.clear();
        int i26 = Integer.MIN_VALUE;
        int i27 = 0;
        int iMakeMeasureSpec = View.MeasureSpec.getMode(i17) == Integer.MIN_VALUE ? View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE) : View.MeasureSpec.makeMeasureSpec(0, 0);
        int i28 = 1;
        int i29 = 0;
        int iMax = 0;
        int i36 = 0;
        int i37 = 0;
        while (i29 < childCount) {
            View childAt = getChildAt(i29);
            if (childAt.getVisibility() == 8) {
                i19 = size;
            } else {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, i26), iMakeMeasureSpec);
                int measuredWidth = childAt.getMeasuredWidth();
                if (i37 + measuredWidth > size) {
                    int i38 = this.f185656h;
                    if (i38 <= 0) {
                        i19 = size;
                        view = childAt;
                    } else if (i28 + 1 > i38) {
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = c.f279565a;
                        arrayList.add(8);
                        Collections.reverse(arrayList);
                        i19 = size;
                        ie0.a.d(childAt, arrayList.toArray(), "com/tencent/mm/ui/base/FlowLayout", "onMeasure", "(II)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        i27 = 0;
                        childAt.setVisibility(((Integer) arrayList.get(0)).intValue());
                        ie0.a.f(childAt, "com/tencent/mm/ui/base/FlowLayout", "onMeasure", "(II)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    } else {
                        i19 = size;
                        view = childAt;
                        i27 = 0;
                    }
                    i36 += this.f185653e + iMax;
                    linkedList.add(Integer.valueOf(iMax));
                    i28++;
                    iMax = i27;
                    i37 = iMax;
                } else {
                    i19 = size;
                    view = childAt;
                }
                iMax = Math.max(iMax, view.getMeasuredHeight());
                i37 += measuredWidth + this.f185652d;
            }
            i29++;
            size = i19;
            i26 = Integer.MIN_VALUE;
        }
        linkedList.add(Integer.valueOf(iMax));
        if (View.MeasureSpec.getMode(i17) != 0) {
            if (View.MeasureSpec.getMode(i17) == Integer.MIN_VALUE && (i18 = i36 + iMax) < size2) {
                paddingTop = i18 + getPaddingTop();
                paddingBottom = getPaddingBottom();
            }
            setMeasuredDimension(View.MeasureSpec.getSize(i16), size2);
        }
        paddingTop = i36 + iMax + getPaddingTop();
        paddingBottom = getPaddingBottom();
        size2 = paddingTop + paddingBottom;
        setMeasuredDimension(View.MeasureSpec.getSize(i16), size2);
    }

    public void setMaxLineLimit(int i16) {
        this.f185656h = i16;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ViewGroup.LayoutParams(layoutParams.width, layoutParams.height);
    }

    public FlowLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f185652d = 0;
        this.f185653e = 0;
        this.f185654f = new LinkedList();
        this.f185655g = 0;
        this.f185656h = 0;
        a(context, attributeSet);
    }
}
