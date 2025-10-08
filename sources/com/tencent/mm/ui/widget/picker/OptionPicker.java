package com.tencent.mm.ui.widget.picker;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.NumberPicker;
import com.tencent.mm.R;
import com.tencent.mm.ui.lk;

/* loaded from: classes14.dex */
public class OptionPicker extends NumberPicker {

    /* renamed from: d, reason: collision with root package name */
    public int f198826d;

    /* renamed from: e, reason: collision with root package name */
    public int f198827e;

    /* renamed from: f, reason: collision with root package name */
    public int f198828f;

    /* renamed from: g, reason: collision with root package name */
    public final Context f198829g;

    public OptionPicker(Context context, AttributeSet attributeSet) throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        super(context, attributeSet);
        this.f198829g = context;
        a();
    }

    public final void a() throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        Context context = this.f198829g;
        this.f198826d = lk.a(context, 120);
        this.f198828f = lk.a(context, 20);
        p0.c(this, getResources().getDrawable(R.drawable.auc));
        setDescendantFocusability(393216);
        p0.f(this, context.getResources().getColor(R.color.a0c));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.widget.NumberPicker, android.widget.LinearLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        int i18;
        if (View.MeasureSpec.getMode(i16) == Integer.MIN_VALUE || View.MeasureSpec.getMode(i16) == 1073741824) {
            this.f198827e = View.MeasureSpec.getSize(i16);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(0, 0), i17);
        int measuredWidth = getMeasuredWidth();
        int i19 = this.f198826d;
        if (measuredWidth <= i19 && ((i18 = this.f198827e) <= 0 || i19 <= i18)) {
            setMeasuredDimension(i19, getMeasuredHeight());
            return;
        }
        int measuredWidth2 = getMeasuredWidth() + (this.f198828f * 2);
        int i26 = this.f198827e;
        if (i26 > 0 && i26 <= measuredWidth2) {
            measuredWidth2 = i26;
        }
        setMeasuredDimension(measuredWidth2, getMeasuredHeight());
    }

    @Override // android.widget.NumberPicker
    @Deprecated
    public void setDisplayedValues(String[] strArr) {
        super.setDisplayedValues(strArr);
    }

    public final void setExtraPadding(int i16) {
        this.f198828f = Math.max(i16, 0);
    }

    public final void setMaxWidth(int i16) {
        this.f198827e = i16;
    }

    public final void setMinWidth(int i16) {
        this.f198826d = i16;
    }

    public void setOptionsArray(String[] strArr) {
        if (strArr == null) {
            return;
        }
        setDisplayedValues(null);
        setMinValue(0);
        setMaxValue(Math.max(strArr.length - 1, 0));
        setWrapSelectorWheel(false);
        if (strArr.length <= 0) {
            strArr = null;
        }
        super.setDisplayedValues(strArr);
    }

    public OptionPicker(Context context, AttributeSet attributeSet, int i16) throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        super(context, attributeSet, i16);
        this.f198829g = context;
        a();
    }
}
