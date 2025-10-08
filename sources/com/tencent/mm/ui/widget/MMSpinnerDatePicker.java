package com.tencent.mm.ui.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.NumberPicker;
import com.eclipsesource.mmv8.Platform;
import com.tencent.mm.sdk.platformtools.m2;
import gl.d4;
import java.lang.reflect.Field;
import y45.s1;

/* loaded from: classes10.dex */
public class MMSpinnerDatePicker extends DatePicker implements DatePicker.OnDateChangedListener {

    /* renamed from: d, reason: collision with root package name */
    public NumberPicker f197945d;

    /* renamed from: e, reason: collision with root package name */
    public NumberPicker f197946e;

    /* renamed from: f, reason: collision with root package name */
    public NumberPicker f197947f;

    /* renamed from: g, reason: collision with root package name */
    public int f197948g;

    public MMSpinnerDatePicker(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f197948g = 0;
        a();
    }

    public final void a() {
        setCalendarViewShown(false);
        Resources system = Resources.getSystem();
        int identifier = system.getIdentifier("year", d4.COL_ID, Platform.ANDROID);
        int identifier2 = system.getIdentifier("month", d4.COL_ID, Platform.ANDROID);
        int identifier3 = system.getIdentifier("day", d4.COL_ID, Platform.ANDROID);
        this.f197945d = (NumberPicker) findViewById(identifier);
        this.f197946e = (NumberPicker) findViewById(identifier2);
        this.f197947f = (NumberPicker) findViewById(identifier3);
        View childAt = getChildAt(0);
        ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
        layoutParams.width = -1;
        childAt.setLayoutParams(layoutParams);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f197945d.getLayoutParams();
        layoutParams2.topMargin = 0;
        layoutParams2.bottomMargin = 0;
        layoutParams2.leftMargin = 0;
        layoutParams2.rightMargin = 0;
        layoutParams2.weight = 1.0f;
        this.f197945d.setLayoutParams(layoutParams2);
        this.f197946e.setLayoutParams(layoutParams2);
        this.f197947f.setLayoutParams(layoutParams2);
        setDescendantFocusability(393216);
        setPickerMode(2);
    }

    public final void b(NumberPicker numberPicker, int i16) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (numberPicker == null) {
            return;
        }
        EditText editText = (EditText) numberPicker.findViewById(Resources.getSystem().getIdentifier("numberpicker_input", d4.COL_ID, Platform.ANDROID));
        editText.setTextSize(0, getResources().getDimension(i16));
        int textSize = (int) editText.getTextSize();
        try {
            Field declaredField = NumberPicker.class.getDeclaredField("mTextSize");
            declaredField.setAccessible(true);
            declaredField.set(numberPicker, Integer.valueOf(textSize));
            Field declaredField2 = NumberPicker.class.getDeclaredField("mSelectorWheelPaint");
            declaredField2.setAccessible(true);
            Paint paint = (Paint) declaredField2.get(numberPicker);
            paint.setTextSize(textSize);
            declaredField2.set(numberPicker, paint);
        } catch (IllegalAccessException e16) {
            m2.n("MicroMsg.MMSpinnerDatePicker", e16, "", new Object[0]);
        } catch (NoSuchFieldException e17) {
            m2.n("MicroMsg.MMSpinnerDatePicker", e17, "", new Object[0]);
        }
    }

    public int getPickerMode() {
        return this.f197948g;
    }

    @Override // android.widget.DatePicker.OnDateChangedListener
    public void onDateChanged(DatePicker datePicker, int i16, int i17, int i18) {
    }

    public void setOnDateChangeListener(s1 s1Var) {
    }

    public void setPickerMode(int i16) {
        this.f197948g = i16;
        if (i16 == 0) {
            this.f197945d.setVisibility(0);
            this.f197946e.setVisibility(0);
            this.f197947f.setVisibility(0);
        } else if (i16 == 1) {
            this.f197945d.setVisibility(0);
            this.f197946e.setVisibility(0);
            this.f197947f.setVisibility(8);
        } else {
            this.f197945d.setVisibility(0);
            this.f197946e.setVisibility(8);
            this.f197947f.setVisibility(8);
        }
    }

    public void setTextSize(int i16) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        b(this.f197945d, i16);
        b(this.f197946e, i16);
        b(this.f197947f, i16);
    }

    public MMSpinnerDatePicker(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f197948g = 0;
        a();
    }
}
