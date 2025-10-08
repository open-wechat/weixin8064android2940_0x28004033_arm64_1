package com.tencent.mm.ui.widget.picker;

import java.util.Date;

/* loaded from: classes14.dex */
public class g implements wy0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CustomTimePickerNew f198863a;

    public g(CustomTimePickerNew customTimePickerNew) {
        this.f198863a = customTimePickerNew;
    }

    @Override // wy0.e
    public void a(Date date) {
        wy0.e eVar = this.f198863a.f198825r;
        if (eVar != null) {
            eVar.a(date);
        }
    }
}
