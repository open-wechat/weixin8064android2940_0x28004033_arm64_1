package com.tencent.mm.plugin.exdevice.ui;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public class o4 implements com.tencent.mm.plugin.exdevice.model.e3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ExdeviceProfileUI f94061a;

    public o4(ExdeviceProfileUI exdeviceProfileUI) {
        this.f94061a = exdeviceProfileUI;
    }

    @Override // com.tencent.mm.plugin.exdevice.model.e3
    public void a(String str) {
        int i16 = ExdeviceProfileUI.N;
        ExdeviceProfileUI exdeviceProfileUI = this.f94061a;
        exdeviceProfileUI.getClass();
        ((ds2.b0) bv4.n0.c(ds2.b0.class)).getClass();
        ey4.a aVar = new ey4.a();
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        aVar.s(str);
        ((b45.d0) ((ds2.b0) bv4.n0.c(ds2.b0.class))).da(exdeviceProfileUI, aVar, ds2.r.a(1));
    }
}
