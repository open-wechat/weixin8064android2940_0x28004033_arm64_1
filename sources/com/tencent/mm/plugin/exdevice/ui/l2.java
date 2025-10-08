package com.tencent.mm.plugin.exdevice.ui;

import android.content.DialogInterface;
import com.tencent.mm.autogen.events.ExDeviceBindHardDeviceEvent;

/* loaded from: classes7.dex */
public class l2 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.n1 f94007d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ExdeviceDeviceProfileUI f94008e;

    public l2(ExdeviceDeviceProfileUI exdeviceDeviceProfileUI, com.tencent.mm.modelbase.n1 n1Var) {
        this.f94008e = exdeviceDeviceProfileUI;
        this.f94007d = n1Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.n().f345592b.s(536, this.f94008e);
        ExDeviceBindHardDeviceEvent exDeviceBindHardDeviceEvent = new ExDeviceBindHardDeviceEvent();
        dl.a5 a5Var = exDeviceBindHardDeviceEvent.f51460g;
        a5Var.f212280c = 2;
        a5Var.f212281d = this.f94007d;
        exDeviceBindHardDeviceEvent.e();
    }
}
