package com.tencent.mm.plugin.exdevice.ui;

import com.tencent.mm.plugin.exdevice.jni.Java2CExDevice;

/* loaded from: classes13.dex */
public class v0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f94153d;

    /* renamed from: e */
    public final /* synthetic */ String f94154e;

    /* renamed from: f */
    public final /* synthetic */ ExdeviceConnectWifiUI f94155f;

    public v0(ExdeviceConnectWifiUI exdeviceConnectWifiUI, String str, String str2) {
        this.f94155f = exdeviceConnectWifiUI;
        this.f94153d = str;
        this.f94154e = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        ExdeviceConnectWifiUI exdeviceConnectWifiUI = this.f94155f;
        exdeviceConnectWifiUI.G.acquire();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceConnectWifiUI", "Start AirKiss result (%d). input ssid = %s", Integer.valueOf(Java2CExDevice.startAirKissWithInterV2(this.f94153d, this.f94154e, exdeviceConnectWifiUI.f93683t, 60000L, exdeviceConnectWifiUI.f93684u, exdeviceConnectWifiUI.f93685v)), this.f94154e);
    }
}
