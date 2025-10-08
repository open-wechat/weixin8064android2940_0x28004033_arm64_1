package com.tencent.mm.ui.widget.picker;

import com.tencent.mm.ui.kk;
import java.util.Calendar;
import java.util.Date;

/* loaded from: classes14.dex */
public class c implements wy0.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CustomDatePickerNew f198857a;

    public c(CustomDatePickerNew customDatePickerNew) {
        this.f198857a = customDatePickerNew;
    }

    @Override // wy0.f
    public void a(Date date) {
        int i16 = CustomDatePickerNew.f198783y;
        CustomDatePickerNew customDatePickerNew = this.f198857a;
        customDatePickerNew.getClass();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        customDatePickerNew.f198789i = calendar.get(1);
        customDatePickerNew.f198790m = calendar.get(2) + 1;
        customDatePickerNew.f198791n = calendar.get(5);
        kk.c("pvTime", "onTimeSelect", new Object[0]);
        wy0.f fVar = customDatePickerNew.f198801x;
        if (fVar != null) {
            fVar.a(date);
        }
    }
}
