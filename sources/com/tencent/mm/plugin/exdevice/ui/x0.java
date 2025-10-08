package com.tencent.mm.plugin.exdevice.ui;

/* loaded from: classes8.dex */
public class x0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ExdeviceConnectWifiUI f94172d;

    public x0(ExdeviceConnectWifiUI exdeviceConnectWifiUI) {
        this.f94172d = exdeviceConnectWifiUI;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        ExdeviceConnectWifiUI exdeviceConnectWifiUI = this.f94172d;
        try {
            byte[] bArrO = com.tencent.mm.vfs.w6.O(rg0.j1.u().e() + "exdevice_wifi_infos", 0, Integer.MAX_VALUE);
            if (bArrO != null) {
                exdeviceConnectWifiUI.C.parseFrom(bArrO);
                exdeviceConnectWifiUI.M6();
            }
        } catch (Exception e16) {
            e16.getMessage();
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.exdevice.ExdeviceConnectWifiUI", e16, "", new Object[0]);
        }
        com.tencent.mm.sdk.platformtools.x3.i(new w0(this), 500L);
    }
}
