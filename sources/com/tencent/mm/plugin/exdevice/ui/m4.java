package com.tencent.mm.plugin.exdevice.ui;

/* loaded from: classes7.dex */
public class m4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ExdeviceProfileUI f94023d;

    public m4(ExdeviceProfileUI exdeviceProfileUI) {
        this.f94023d = exdeviceProfileUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = ExdeviceProfileUI.N;
        ExdeviceProfileUI exdeviceProfileUI = this.f94023d;
        exdeviceProfileUI.O6();
        exdeviceProfileUI.f93771s.notifyDataSetChanged();
        exdeviceProfileUI.N6();
    }
}
