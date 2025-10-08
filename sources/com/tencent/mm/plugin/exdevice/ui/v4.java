package com.tencent.mm.plugin.exdevice.ui;

/* loaded from: classes7.dex */
public class v4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ExdeviceProfileUI f94160d;

    public v4(ExdeviceProfileUI exdeviceProfileUI) {
        this.f94160d = exdeviceProfileUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f94160d.f93771s.notifyDataSetChanged();
    }
}
