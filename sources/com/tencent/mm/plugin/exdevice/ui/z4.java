package com.tencent.mm.plugin.exdevice.ui;

import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class z4 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExdeviceProfileUI f94192d;

    public z4(ExdeviceProfileUI exdeviceProfileUI) {
        this.f94192d = exdeviceProfileUI;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        ExdeviceProfileUI exdeviceProfileUI = this.f94192d;
        if (exdeviceProfileUI.B) {
            g4Var.f(6, exdeviceProfileUI.getString(R.string.c4a));
        } else {
            g4Var.f(4, exdeviceProfileUI.getString(R.string.c4d));
        }
    }
}
