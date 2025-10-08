package com.tencent.mm.plugin.exdevice.ui;

/* loaded from: classes7.dex */
public class y3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ExdeviceProfileUI f94183d;

    public y3(ExdeviceProfileUI exdeviceProfileUI) {
        this.f94183d = exdeviceProfileUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        ExdeviceProfileUI exdeviceProfileUI = this.f94183d;
        ExdeviceProfileUI.L6(exdeviceProfileUI);
        exdeviceProfileUI.f93771s.notifyDataSetChanged();
    }
}
