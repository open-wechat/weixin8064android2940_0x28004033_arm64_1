package com.tencent.mm.plugin.exdevice.ui;

/* loaded from: classes13.dex */
public class k1 implements com.tencent.mm.plugin.exdevice.model.b2 {

    /* renamed from: a */
    public final /* synthetic */ ExdeviceConnectWifiUI f93996a;

    public k1(ExdeviceConnectWifiUI exdeviceConnectWifiUI) {
        this.f93996a = exdeviceConnectWifiUI;
    }

    @Override // com.tencent.mm.plugin.exdevice.model.b2
    public void a(int i16, Object... objArr) {
        if (i16 != 0 || objArr == null || objArr.length < 2) {
            return;
        }
        Object obj = objArr[0];
        if ((obj instanceof Integer) && (objArr[1] instanceof Integer)) {
            int iIntValue = ((Integer) obj).intValue();
            int iIntValue2 = ((Integer) objArr[1]).intValue();
            ExdeviceConnectWifiUI exdeviceConnectWifiUI = this.f93996a;
            if (exdeviceConnectWifiUI.G.isHeld()) {
                exdeviceConnectWifiUI.G.release();
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceConnectWifiUI", "AirKiss jni callback (%d, %d)", Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
            if (iIntValue == 0 && iIntValue2 == 0) {
                com.tencent.mm.sdk.platformtools.x3.h(new h1(this));
            } else {
                exdeviceConnectWifiUI.runOnUiThread(new j1(this));
            }
        }
    }
}
