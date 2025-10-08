package com.tencent.mm.plugin.appbrand.page.capsulebar;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import ma5.a;

/* loaded from: classes8.dex */
public final class AppBrandCapsuleBarPlaceHolderView extends View implements a {

    /* renamed from: d, reason: collision with root package name */
    public int f81428d;

    /* renamed from: e, reason: collision with root package name */
    public int f81429e;

    public AppBrandCapsuleBarPlaceHolderView(Context context) {
        super(context);
        this.f81428d = -1;
        this.f81429e = -1;
    }

    @Override // ma5.a
    public boolean h0(Canvas canvas) {
        return true;
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        if (getVisibility() == 0) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.max(this.f81428d, 0), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(this.f81429e, 0), 1073741824));
        } else {
            super.onMeasure(i16, i17);
        }
    }

    public void setFixedHeight(int i16) {
        int iMax = Math.max(i16, 0);
        if (iMax != this.f81429e) {
            this.f81429e = iMax;
            if (iMax != getMeasuredHeight()) {
                requestLayout();
            }
        }
    }

    public void setFixedWidth(int i16) {
        int iMax = Math.max(i16, 0);
        if (iMax != this.f81428d) {
            this.f81428d = iMax;
            if (iMax != getMeasuredWidth()) {
                requestLayout();
            }
        }
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        boolean z16 = getLayoutParams() == null;
        super.setLayoutParams(layoutParams);
        if (z16) {
            this.f81428d = Math.max(0, layoutParams.width);
            this.f81429e = Math.max(0, layoutParams.height);
        }
    }

    public AppBrandCapsuleBarPlaceHolderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f81428d = -1;
        this.f81429e = -1;
    }

    public AppBrandCapsuleBarPlaceHolderView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f81428d = -1;
        this.f81429e = -1;
    }

    public AppBrandCapsuleBarPlaceHolderView(Context context, AttributeSet attributeSet, int i16, int i17) {
        super(context, attributeSet, i16, i17);
        this.f81428d = -1;
        this.f81429e = -1;
    }
}
