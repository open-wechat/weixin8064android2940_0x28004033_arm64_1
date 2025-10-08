package com.tencent.mm.plugin.appbrand.widget.picker;

import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.NumberPicker;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.jsapi.picker.f;
import com.tencent.mm.ui.widget.picker.p0;
import is4.a;
import ke1.b0;
import ke1.v;

/* loaded from: classes14.dex */
public class AppBrandOptionsPicker extends NumberPicker implements f {

    /* renamed from: d, reason: collision with root package name */
    public String[] f86545d;

    /* renamed from: e, reason: collision with root package name */
    public int f86546e;

    /* renamed from: f, reason: collision with root package name */
    public int f86547f;

    /* renamed from: g, reason: collision with root package name */
    public int f86548g;

    public AppBrandOptionsPicker(Context context) throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        super(new ContextThemeWrapper(context, R.style.f50209te));
        p0.c(this, getResources().getDrawable(R.drawable.f37659e8));
        p0.d(this);
        p0.e(this);
        b0.a(this);
        this.f86546e = a.b(context, 100);
        this.f86548g = a.b(context, 20);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.picker.f
    public Object currentValue() {
        String[] strArr = this.f86545d;
        return (strArr == null || strArr.length <= 0) ? "" : strArr[getValue()];
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.picker.f
    public View getView() {
        return this;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.picker.f
    public void onAttach(v vVar) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        p0.a(this);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.picker.f
    public void onDetach(v vVar) {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.picker.f
    public void onHide(v vVar) {
    }

    @Override // android.widget.NumberPicker, android.widget.LinearLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        int i18;
        if (View.MeasureSpec.getMode(i16) == Integer.MIN_VALUE || View.MeasureSpec.getMode(i16) == 1073741824) {
            this.f86547f = View.MeasureSpec.getSize(i16);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(0, 0), i17);
        int measuredWidth = getMeasuredWidth();
        int i19 = this.f86546e;
        if (measuredWidth <= i19 && ((i18 = this.f86547f) <= 0 || i19 <= i18)) {
            setMeasuredDimension(i19, getMeasuredHeight());
            return;
        }
        int measuredWidth2 = getMeasuredWidth() + (this.f86548g * 2);
        int i26 = this.f86547f;
        if (i26 > 0 && i26 <= measuredWidth2) {
            measuredWidth2 = i26;
        }
        setMeasuredDimension(measuredWidth2, getMeasuredHeight());
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.picker.f
    public void onShow(v vVar) {
    }

    @Override // android.widget.NumberPicker
    @Deprecated
    public void setDisplayedValues(String[] strArr) {
        super.setDisplayedValues(strArr);
    }

    public final void setExtraPadding(int i16) {
        this.f86548g = Math.max(i16, 0);
    }

    public final void setMaxWidth(int i16) {
        this.f86547f = i16;
    }

    public final void setMinWidth(int i16) {
        this.f86546e = i16;
    }

    public void setOptionsArray(String[] strArr) {
        if (strArr == null) {
            return;
        }
        this.f86545d = strArr;
        setDisplayedValues(null);
        setMinValue(0);
        setMaxValue(Math.max(strArr.length - 1, 0));
        if (strArr.length <= 0) {
            strArr = null;
        }
        super.setDisplayedValues(strArr);
    }
}
