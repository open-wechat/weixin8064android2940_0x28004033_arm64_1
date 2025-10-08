package com.tencent.mm.ui.widget.picker;

import com.tencent.mm.ui.kk;
import java.util.Date;

/* loaded from: classes14.dex */
public class b implements wy0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CustomDatePickerNew f198836a;

    public b(CustomDatePickerNew customDatePickerNew) {
        this.f198836a = customDatePickerNew;
    }

    @Override // wy0.e
    public void a(Date date) {
        kk.c("pvTime", "onTimeSelectChanged", new Object[0]);
        wy0.e eVar = this.f198836a.f198800w;
        if (eVar != null) {
            eVar.a(date);
        }
    }
}
