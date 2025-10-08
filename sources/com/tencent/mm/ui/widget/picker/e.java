package com.tencent.mm.ui.widget.picker;

import android.widget.NumberPicker;

/* loaded from: classes14.dex */
public class e implements NumberPicker.OnValueChangeListener {

    /* renamed from: a */
    public final /* synthetic */ CustomTimePicker f198861a;

    public e(CustomTimePicker customTimePicker) {
        this.f198861a = customTimePicker;
    }

    @Override // android.widget.NumberPicker.OnValueChangeListener
    public void onValueChange(NumberPicker numberPicker, int i16, int i17) {
        NumberPicker numberPicker2;
        NumberPicker numberPicker3;
        CustomTimePicker customTimePicker = this.f198861a;
        int i18 = customTimePicker.f198809f;
        if (i18 >= 0 && i18 <= 23) {
            int i19 = customTimePicker.f198810g;
            if ((i19 >= 0 && i19 <= 59) && (numberPicker3 = customTimePicker.f198807d) != null && customTimePicker.f198808e != null) {
                if (numberPicker3.getValue() == i18) {
                    customTimePicker.f198808e.setMinValue(i19);
                } else {
                    customTimePicker.f198808e.setMinValue(0);
                }
            }
        }
        int i26 = customTimePicker.f198811h;
        if (!(i26 >= 0 && i26 <= 23) || (numberPicker2 = customTimePicker.f198807d) == null || customTimePicker.f198808e == null) {
            return;
        }
        if (numberPicker2.getValue() == i26) {
            customTimePicker.f198808e.setMaxValue(customTimePicker.f198812i);
        } else {
            customTimePicker.f198808e.setMaxValue(59);
        }
    }
}
