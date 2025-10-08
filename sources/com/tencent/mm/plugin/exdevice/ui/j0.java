package com.tencent.mm.plugin.exdevice.ui;

/* loaded from: classes10.dex */
public class j0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t0 f93978d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ExdeviceBindDeviceUI f93979e;

    public j0(ExdeviceBindDeviceUI exdeviceBindDeviceUI, t0 t0Var) {
        this.f93979e = exdeviceBindDeviceUI;
        this.f93978d = t0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f93979e.K6(this.f93978d);
    }
}
