package com.tencent.mm.plugin.ipcall.ui;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.mm.ui.base.CustomViewPager;

/* loaded from: classes3.dex */
public class IPCallShareViewPager extends CustomViewPager {
    public IPCallShareViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.tencent.mm.ui.mogic.WxViewPager, android.view.View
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
}
