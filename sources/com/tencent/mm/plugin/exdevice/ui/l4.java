package com.tencent.mm.plugin.exdevice.ui;

/* loaded from: classes7.dex */
public class l4 implements lv1.b {

    /* renamed from: a */
    public final /* synthetic */ ExdeviceProfileUI f94010a;

    public l4(ExdeviceProfileUI exdeviceProfileUI) {
        this.f94010a = exdeviceProfileUI;
    }

    @Override // lv1.b
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (i16 == 0 && i17 == 0) {
            int i18 = ExdeviceProfileUI.N;
            ExdeviceProfileUI exdeviceProfileUI = this.f94010a;
            exdeviceProfileUI.getClass();
            exdeviceProfileUI.runOnUiThread(new v4(exdeviceProfileUI));
            exdeviceProfileUI.runOnUiThread(new k4(this));
        }
    }
}
