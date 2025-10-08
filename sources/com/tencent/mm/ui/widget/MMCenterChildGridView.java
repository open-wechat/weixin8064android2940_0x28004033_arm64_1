package com.tencent.mm.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.GridView;

/* loaded from: classes7.dex */
public class MMCenterChildGridView extends GridView {
    public MMCenterChildGridView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public void onMeasure(int i16, int i17) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(536870911, Integer.MIN_VALUE);
        int size = View.MeasureSpec.getSize(i16);
        super.onMeasure(i16, iMakeMeasureSpec);
        int iMin = Math.min(getNumColumns(), getAdapter().getCount());
        int columnWidth = (size - (iMin > 0 ? (((getColumnWidth() * iMin) + ((iMin - 1) * getHorizontalSpacing())) + getListPaddingLeft()) + getListPaddingRight() : 0)) / 2;
        setPadding(columnWidth, getPaddingTop(), columnWidth, getPaddingBottom());
        postInvalidate();
    }

    public MMCenterChildGridView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }
}
