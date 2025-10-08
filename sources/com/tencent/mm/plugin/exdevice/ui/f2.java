package com.tencent.mm.plugin.exdevice.ui;

import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class f2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExdeviceDeviceProfileUI f93908d;

    public f2(ExdeviceDeviceProfileUI exdeviceDeviceProfileUI) {
        this.f93908d = exdeviceDeviceProfileUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        co.a.makeText(this.f93908d.getContext(), R.string.c5i, 1).show();
    }
}
