package com.tencent.mm.ui.widget.picker;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.NumberPicker;
import com.tencent.mm.R;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* loaded from: classes14.dex */
public class CustomDatePicker extends YADatePicker {

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f198775p = 0;

    /* renamed from: f, reason: collision with root package name */
    public NumberPicker f198776f;

    /* renamed from: g, reason: collision with root package name */
    public NumberPicker f198777g;

    /* renamed from: h, reason: collision with root package name */
    public NumberPicker f198778h;

    /* renamed from: i, reason: collision with root package name */
    public Date f198779i;

    /* renamed from: m, reason: collision with root package name */
    public Date f198780m;

    /* renamed from: n, reason: collision with root package name */
    public Calendar f198781n;

    /* renamed from: o, reason: collision with root package name */
    public String[] f198782o;

    public CustomDatePicker(Context context, AttributeSet attributeSet) throws IllegalAccessException, NoSuchFieldException, Resources.NotFoundException, IllegalArgumentException {
        super(context, attributeSet);
        a();
    }

    public final void a() throws IllegalAccessException, NoSuchFieldException, Resources.NotFoundException, IllegalArgumentException {
        this.f198782o = new String[12];
        int i16 = 0;
        while (true) {
            String[] strArr = this.f198782o;
            if (i16 >= strArr.length) {
                break;
            }
            StringBuilder sb6 = new StringBuilder("");
            int i17 = i16 + 1;
            sb6.append(i17);
            strArr[i16] = sb6.toString();
            i16 = i17;
        }
        this.f198781n = Calendar.getInstance(Locale.US);
        setCalendarViewShown(false);
        setSpinnersShown(true);
        this.f198776f = ((w0) getUIDelegate()).f198936f;
        this.f198777g = ((w0) getUIDelegate()).f198935e;
        this.f198778h = ((w0) getUIDelegate()).f198934d;
        Drawable drawable = getResources().getDrawable(R.drawable.auc);
        p0.c(this.f198776f, drawable);
        p0.c(this.f198777g, drawable);
        p0.c(this.f198778h, drawable);
        p0.d(this.f198776f);
        p0.d(this.f198777g);
        p0.d(this.f198778h);
        p0.f(this.f198776f, getResources().getColor(R.color.a0c));
        p0.f(this.f198777g, getResources().getColor(R.color.a0c));
        p0.f(this.f198778h, getResources().getColor(R.color.a0c));
        a aVar = new a(this);
        NumberPicker numberPicker = this.f198776f;
        if (numberPicker != null) {
            numberPicker.setOnValueChangedListener(aVar);
            this.f198776f.setMinValue(1900);
        }
        NumberPicker numberPicker2 = this.f198777g;
        if (numberPicker2 != null) {
            numberPicker2.setOnValueChangedListener(aVar);
        }
        NumberPicker numberPicker3 = this.f198778h;
        if (numberPicker3 != null) {
            numberPicker3.setOnValueChangedListener(aVar);
        }
        b();
        p0.e(this.f198776f);
        p0.e(this.f198777g);
        p0.e(this.f198778h);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b() {
        /*
            r5 = this;
            android.widget.NumberPicker r0 = r5.f198776f
            if (r0 == 0) goto Lde
            android.widget.NumberPicker r0 = r5.f198777g
            if (r0 == 0) goto Lde
            android.widget.NumberPicker r1 = r5.f198778h
            if (r1 != 0) goto Le
            goto Lde
        Le:
            r1 = 0
            r0.setDisplayedValues(r1)
            android.widget.NumberPicker r0 = r5.f198776f
            int r0 = r0.getValue()
            android.widget.NumberPicker r1 = r5.f198776f
            int r1 = r1.getMaxValue()
            r2 = 0
            r3 = 1
            if (r0 != r1) goto L4c
            java.util.Date r0 = r5.f198780m
            if (r0 == 0) goto L4c
            android.widget.NumberPicker r1 = r5.f198777g
            int r0 = r0.getMonth()
            r1.setMaxValue(r0)
            android.widget.NumberPicker r0 = r5.f198777g
            int r0 = r0.getValue()
            android.widget.NumberPicker r1 = r5.f198777g
            int r1 = r1.getMaxValue()
            if (r0 != r1) goto L53
            java.util.Date r0 = r5.f198780m
            if (r0 == 0) goto L53
            android.widget.NumberPicker r1 = r5.f198778h
            int r0 = r0.getDate()
            r1.setMaxValue(r0)
            r0 = r3
            goto L54
        L4c:
            android.widget.NumberPicker r0 = r5.f198777g
            r1 = 11
            r0.setMaxValue(r1)
        L53:
            r0 = r2
        L54:
            if (r0 != 0) goto L73
            android.widget.NumberPicker r0 = r5.f198776f
            int r0 = r0.getValue()
            android.widget.NumberPicker r1 = r5.f198777g
            int r1 = r1.getValue()
            java.util.Calendar r4 = r5.f198781n
            r4.set(r0, r1, r3)
            java.util.Calendar r0 = r5.f198781n
            r1 = 5
            int r0 = r0.getActualMaximum(r1)
            android.widget.NumberPicker r1 = r5.f198778h
            r1.setMaxValue(r0)
        L73:
            android.widget.NumberPicker r0 = r5.f198776f
            int r0 = r0.getValue()
            android.widget.NumberPicker r1 = r5.f198776f
            int r1 = r1.getMinValue()
            if (r0 != r1) goto Lab
            java.util.Date r0 = r5.f198779i
            if (r0 == 0) goto Lab
            android.widget.NumberPicker r1 = r5.f198777g
            int r0 = r0.getMonth()
            r1.setMinValue(r0)
            android.widget.NumberPicker r0 = r5.f198777g
            int r0 = r0.getValue()
            android.widget.NumberPicker r1 = r5.f198777g
            int r1 = r1.getMinValue()
            if (r0 != r1) goto Lb0
            java.util.Date r0 = r5.f198779i
            if (r0 == 0) goto Lb0
            android.widget.NumberPicker r1 = r5.f198778h
            int r0 = r0.getDate()
            r1.setMinValue(r0)
            r2 = r3
            goto Lb0
        Lab:
            android.widget.NumberPicker r0 = r5.f198777g
            r0.setMinValue(r2)
        Lb0:
            if (r2 != 0) goto Lb7
            android.widget.NumberPicker r0 = r5.f198778h
            r0.setMinValue(r3)
        Lb7:
            android.widget.NumberPicker r0 = r5.f198777g
            java.lang.String[] r1 = r5.f198782o
            int r2 = r0.getMinValue()
            android.widget.NumberPicker r4 = r5.f198777g
            int r4 = r4.getMaxValue()
            int r4 = r4 + r3
            java.lang.Object[] r1 = java.util.Arrays.copyOfRange(r1, r2, r4)
            java.lang.String[] r1 = (java.lang.String[]) r1
            r0.setDisplayedValues(r1)
            android.widget.NumberPicker r0 = r5.f198776f
            r0.setWrapSelectorWheel(r3)
            android.widget.NumberPicker r0 = r5.f198777g
            r0.setWrapSelectorWheel(r3)
            android.widget.NumberPicker r0 = r5.f198778h
            r0.setWrapSelectorWheel(r3)
        Lde:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.widget.picker.CustomDatePicker.b():void");
    }

    @Override // com.tencent.mm.ui.widget.picker.YADatePicker
    public int getDayOfMonth() {
        NumberPicker numberPicker = this.f198778h;
        return numberPicker != null ? numberPicker.getValue() : super.getDayOfMonth();
    }

    @Override // com.tencent.mm.ui.widget.picker.YADatePicker
    public int getMonth() {
        NumberPicker numberPicker = this.f198777g;
        return Math.max(Math.min((numberPicker != null ? numberPicker.getValue() : super.getMonth()) + 1, 12), 0);
    }

    @Override // com.tencent.mm.ui.widget.picker.YADatePicker
    public int getYear() {
        NumberPicker numberPicker = this.f198776f;
        return numberPicker != null ? numberPicker.getValue() : super.getYear();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        p0.a(this.f198776f);
        p0.a(this.f198777g);
        p0.a(this.f198778h);
    }

    @Override // com.tencent.mm.ui.widget.picker.YADatePicker
    public void setMaxDate(long j16) {
        super.setMaxDate(j16);
        Date date = new Date(j16);
        this.f198780m = date;
        NumberPicker numberPicker = this.f198776f;
        if (numberPicker != null) {
            numberPicker.setMaxValue(date.getYear() + 1900);
        }
        b();
    }

    @Override // com.tencent.mm.ui.widget.picker.YADatePicker
    public void setMinDate(long j16) {
        super.setMinDate(j16);
        Date date = new Date(j16);
        this.f198779i = date;
        NumberPicker numberPicker = this.f198776f;
        if (numberPicker != null) {
            numberPicker.setMinValue(date.getYear() + 1900);
        }
    }

    public CustomDatePicker(Context context, AttributeSet attributeSet, int i16) throws IllegalAccessException, NoSuchFieldException, Resources.NotFoundException, IllegalArgumentException {
        super(context, attributeSet, i16);
        a();
    }
}
