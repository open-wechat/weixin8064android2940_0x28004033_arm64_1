package com.tencent.mm.plugin.appbrand.widget.picker;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.NumberPicker;
import android.widget.TimePicker;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.jsapi.picker.f;
import com.tencent.mm.ui.widget.picker.p0;
import java.util.Locale;
import ke1.b0;
import ke1.v;
import ke1.w;
import ke1.x;
import xn.b;

/* loaded from: classes14.dex */
public final class AppBrandTimePicker extends TimePicker implements f {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f86554m = 0;

    /* renamed from: d, reason: collision with root package name */
    public final NumberPicker f86555d;

    /* renamed from: e, reason: collision with root package name */
    public final NumberPicker f86556e;

    /* renamed from: f, reason: collision with root package name */
    public final int f86557f;

    /* renamed from: g, reason: collision with root package name */
    public final int f86558g;

    /* renamed from: h, reason: collision with root package name */
    public final int f86559h;

    /* renamed from: i, reason: collision with root package name */
    public final int f86560i;

    public AppBrandTimePicker(Context context) throws IllegalAccessException, NoSuchFieldException, Resources.NotFoundException, IllegalArgumentException {
        Object objA;
        super(new ContextThemeWrapper(context, R.style.f50209te));
        this.f86557f = -1;
        this.f86558g = -1;
        this.f86559h = -1;
        this.f86560i = -1;
        setIs24HourView(Boolean.TRUE);
        NumberPicker numberPicker = null;
        try {
            objA = new b(this, "mDelegate", null).a();
        } catch (Exception unused) {
        }
        NumberPicker numberPicker2 = objA != null ? (NumberPicker) new b(objA, "mHourSpinner", null).a() : null;
        this.f86555d = numberPicker2;
        try {
            Object objA2 = new b(this, "mDelegate", null).a();
            if (objA2 != null) {
                numberPicker = (NumberPicker) new b(objA2, "mMinuteSpinner", null).a();
            }
        } catch (Exception unused2) {
        }
        this.f86556e = numberPicker;
        p0.d(numberPicker2);
        p0.d(numberPicker);
        b0.a(numberPicker2);
        b0.a(numberPicker);
        Drawable drawable = getResources().getDrawable(R.drawable.f37659e8);
        p0.c(numberPicker2, drawable);
        p0.c(numberPicker, drawable);
        if (numberPicker2 != null) {
            numberPicker2.setOnValueChangedListener(new w(this));
        }
        if (numberPicker != null) {
            numberPicker.setOnValueChangedListener(new x(this));
        }
        p0.e(numberPicker2);
        p0.e(numberPicker);
    }

    public final void a() {
        int i16 = this.f86557f;
        boolean z16 = i16 >= 0 && i16 <= 23;
        NumberPicker numberPicker = this.f86555d;
        NumberPicker numberPicker2 = this.f86556e;
        if (z16) {
            int i17 = this.f86558g;
            if ((i17 >= 0 && i17 <= 59) && numberPicker != null && numberPicker2 != null) {
                if (numberPicker.getValue() == i16) {
                    numberPicker2.setMinValue(i17);
                } else {
                    numberPicker2.setMinValue(0);
                }
            }
        }
        int i18 = this.f86559h;
        if (!(i18 >= 0 && i18 <= 23) || numberPicker == null || numberPicker2 == null) {
            return;
        }
        if (numberPicker.getValue() == i18) {
            numberPicker2.setMaxValue(this.f86560i);
        } else {
            numberPicker2.setMaxValue(59);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.picker.f
    public Object currentValue() {
        return String.format(Locale.US, "%02d:%02d", getCurrentHour(), getCurrentMinute());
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
        p0.a(this.f86555d);
        p0.a(this.f86556e);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.picker.f
    public void onDetach(v vVar) {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.picker.f
    public void onHide(v vVar) {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.picker.f
    public void onShow(v vVar) {
    }

    @Override // android.widget.TimePicker
    public void setCurrentHour(Integer num) {
        super.setCurrentHour(Integer.valueOf(num == null ? 0 : num.intValue()));
        a();
    }

    @Override // android.widget.TimePicker
    public void setCurrentMinute(Integer num) {
        super.setCurrentMinute(Integer.valueOf(num == null ? 0 : num.intValue()));
        a();
    }
}
