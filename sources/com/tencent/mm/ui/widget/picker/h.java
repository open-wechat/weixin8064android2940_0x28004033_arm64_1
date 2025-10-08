package com.tencent.mm.ui.widget.picker;

import java.util.Calendar;
import java.util.Date;

/* loaded from: classes14.dex */
public class h implements wy0.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CustomTimePickerNew f198873a;

    public h(CustomTimePickerNew customTimePickerNew) {
        this.f198873a = customTimePickerNew;
    }

    @Override // wy0.f
    public void a(Date date) {
        int i16 = CustomTimePickerNew.f198813s;
        CustomTimePickerNew customTimePickerNew = this.f198873a;
        customTimePickerNew.getClass();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        customTimePickerNew.f198823p = calendar.get(11);
        customTimePickerNew.f198824q = calendar.get(12);
    }
}
