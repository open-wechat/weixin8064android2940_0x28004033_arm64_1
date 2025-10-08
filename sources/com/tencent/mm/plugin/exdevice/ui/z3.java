package com.tencent.mm.plugin.exdevice.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class z3 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ ExdeviceProfileUI f94191d;

    public z3(ExdeviceProfileUI exdeviceProfileUI) {
        this.f94191d = exdeviceProfileUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        ExdeviceProfileUI exdeviceProfileUI = this.f94191d;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = exdeviceProfileUI.A;
        if (r3Var != null) {
            r3Var.dismiss();
            exdeviceProfileUI.A = null;
        }
        exdeviceProfileUI.finish();
    }
}
