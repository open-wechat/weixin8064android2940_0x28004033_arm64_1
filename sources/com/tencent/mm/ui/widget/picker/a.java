package com.tencent.mm.ui.widget.picker;

import android.widget.NumberPicker;

/* loaded from: classes14.dex */
public class a implements NumberPicker.OnValueChangeListener {

    /* renamed from: a */
    public final /* synthetic */ CustomDatePicker f198835a;

    public a(CustomDatePicker customDatePicker) {
        this.f198835a = customDatePicker;
    }

    @Override // android.widget.NumberPicker.OnValueChangeListener
    public void onValueChange(NumberPicker numberPicker, int i16, int i17) {
        int i18 = CustomDatePicker.f198775p;
        this.f198835a.b();
    }
}
