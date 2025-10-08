package com.tencent.mm.plugin.textstatus.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;

/* loaded from: classes3.dex */
public class MaxHeightLinearLayout extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public int f163519d;

    /* renamed from: e, reason: collision with root package name */
    public int f163520e;

    public MaxHeightLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f163520e = -1;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, q44.o.f333106b, 0, 0);
        try {
            int integer = typedArrayObtainStyledAttributes.getInteger(0, -1);
            this.f163519d = integer;
            if (integer != -1) {
                this.f163520e = is4.a.b(getContext(), this.f163519d);
            } else {
                this.f163520e = -1;
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, View.MeasureSpec.makeMeasureSpec(this.f163520e, Integer.MIN_VALUE));
    }

    public void setMaxHeightDp(int i16) {
        this.f163519d = i16;
        if (i16 != -1) {
            this.f163520e = is4.a.b(getContext(), this.f163519d);
        } else {
            this.f163520e = -1;
        }
        invalidate();
    }

    public void setMaxHeightPx(int i16) {
        this.f163520e = i16;
        invalidate();
    }

    public MaxHeightLinearLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f163520e = -1;
    }
}
