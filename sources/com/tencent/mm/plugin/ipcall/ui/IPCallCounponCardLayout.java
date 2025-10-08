package com.tencent.mm.plugin.ipcall.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;

/* loaded from: classes7.dex */
public class IPCallCounponCardLayout extends RelativeLayout {
    public IPCallCounponCardLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        setMeasuredDimension(View.getDefaultSize(0, i16), View.getDefaultSize(0, i17));
        super.onMeasure(i16, View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() * 3) / 5, 1073741824));
    }

    public IPCallCounponCardLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
