package com.tencent.mm.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ScrollView;

/* loaded from: classes7.dex */
public class MaxHeightScrollView extends ScrollView {

    /* renamed from: d, reason: collision with root package name */
    public int f200028d;

    public MaxHeightScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        hashCode();
        a(context, attributeSet);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, hh0.a.f261592v, 0, 0);
        try {
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i16 = 0; i16 < indexCount; i16++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i16);
                if (index == 0) {
                    setMaxHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, -1));
                }
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public int getMaxHeight() {
        return this.f200028d;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        if (this.f200028d > 0) {
            int measuredHeight = getMeasuredHeight();
            int i18 = this.f200028d;
            if (measuredHeight > i18) {
                setMeasuredDimension(i16, View.MeasureSpec.makeMeasureSpec(i18, Integer.MIN_VALUE));
            }
        }
    }

    public void setMaxHeight(int i16) {
        this.f200028d = i16;
        requestLayout();
    }

    public MaxHeightScrollView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        hashCode();
        a(context, attributeSet);
    }
}
