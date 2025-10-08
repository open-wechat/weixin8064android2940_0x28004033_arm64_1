package com.tencent.mm.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;

/* loaded from: classes3.dex */
public class MMBoundedRelativeLayout extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name */
    public int f197908d;

    /* renamed from: e, reason: collision with root package name */
    public int f197909e;

    public MMBoundedRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f197908d = context.obtainStyledAttributes(attributeSet, hh0.a.f261573c).getDimensionPixelSize(1, 0);
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        int size = View.MeasureSpec.getSize(i16);
        int i18 = this.f197908d;
        if (i18 > 0 && i18 < size) {
            i16 = View.MeasureSpec.makeMeasureSpec(this.f197908d, View.MeasureSpec.getMode(i16));
        }
        int size2 = View.MeasureSpec.getSize(i17);
        int i19 = this.f197909e;
        if (i19 > 0 && i19 < size2) {
            i17 = View.MeasureSpec.makeMeasureSpec(this.f197909e, View.MeasureSpec.getMode(i17));
        }
        super.onMeasure(i16, i17);
    }

    public void setMaxHeight(int i16) {
        this.f197909e = i16;
        requestLayout();
    }

    public void setMaxWidth(int i16) {
        this.f197908d = i16;
        requestLayout();
    }

    public MMBoundedRelativeLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f197908d = context.obtainStyledAttributes(attributeSet, hh0.a.f261573c).getDimensionPixelSize(1, 0);
    }
}
