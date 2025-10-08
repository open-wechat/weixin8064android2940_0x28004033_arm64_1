package com.tencent.mm.plugin.exdevice.ui;

/* loaded from: classes13.dex */
public class g1 extends com.tencent.mm.network.r0 {

    /* renamed from: d */
    public final /* synthetic */ ExdeviceConnectWifiUI f93916d;

    public g1(ExdeviceConnectWifiUI exdeviceConnectWifiUI) {
        this.f93916d = exdeviceConnectWifiUI;
    }

    @Override // com.tencent.mm.network.s0
    public void onNetworkChange(int i16) {
        com.tencent.mm.sdk.platformtools.x3.h(new f1(this));
    }
}
