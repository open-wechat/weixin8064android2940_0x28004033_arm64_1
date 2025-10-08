package com.tencent.mm.ui.base;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import androidx.viewpager.widget.ViewPager;

/* loaded from: classes3.dex */
public class MMAutoHeightViewPager extends ViewPager {
    private static final String TAG = "MicoMsg.MMAutoHeightViewPager";

    public MMAutoHeightViewPager(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public void onMeasure(int i16, int i17) throws Resources.NotFoundException {
        int i18 = 0;
        for (int i19 = 0; i19 < getChildCount(); i19++) {
            View childAt = getChildAt(i19);
            childAt.measure(i16, View.MeasureSpec.makeMeasureSpec(0, 0));
            int measuredHeight = childAt.getMeasuredHeight();
            if (measuredHeight > i18) {
                i18 = measuredHeight;
            }
        }
        super.onMeasure(i16, View.MeasureSpec.makeMeasureSpec(i18, 1073741824));
    }

    public MMAutoHeightViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public MMAutoHeightViewPager(Context context) {
        super(context);
    }
}
