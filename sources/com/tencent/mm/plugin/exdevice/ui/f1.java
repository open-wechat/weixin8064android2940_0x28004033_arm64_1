package com.tencent.mm.plugin.exdevice.ui;

/* loaded from: classes13.dex */
public class f1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g1 f93907d;

    public f1(g1 g1Var) {
        this.f93907d = g1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        ExdeviceConnectWifiUI exdeviceConnectWifiUI = this.f93907d.f93916d;
        if (exdeviceConnectWifiUI.D != s1.FINISH) {
            exdeviceConnectWifiUI.Q6(true);
        }
    }
}
