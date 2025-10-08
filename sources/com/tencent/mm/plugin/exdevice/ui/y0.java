package com.tencent.mm.plugin.exdevice.ui;

import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;

/* loaded from: classes8.dex */
public class y0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ExdeviceConnectWifiUI f94180d;

    public y0(ExdeviceConnectWifiUI exdeviceConnectWifiUI) {
        this.f94180d = exdeviceConnectWifiUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        ExdeviceConnectWifiUI exdeviceConnectWifiUI = this.f94180d;
        String str = exdeviceConnectWifiUI.f93678o;
        String strO6 = exdeviceConnectWifiUI.O6();
        boolean z16 = x8.f182599a;
        if (strO6 == null) {
            strO6 = "";
        }
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceConnectWifiUI", "ssid is null or nil.", null);
            return;
        }
        if (x8.K0(exdeviceConnectWifiUI.f93679p.f349731e) || (str.equals(exdeviceConnectWifiUI.f93679p.f349731e) && !strO6.equals(exdeviceConnectWifiUI.f93679p.f349732f))) {
            rv1.a aVarN6 = exdeviceConnectWifiUI.N6(exdeviceConnectWifiUI.f93682s, str);
            if (aVarN6 == null) {
                aVarN6 = new rv1.a();
                aVarN6.f349731e = str;
                aVarN6.f349730d = exdeviceConnectWifiUI.f93682s;
                exdeviceConnectWifiUI.C.f349733d.add(aVarN6);
            }
            m90.h hVar = (m90.h) bv4.n0.c(m90.h.class);
            String strA = r1.a(exdeviceConnectWifiUI.f93682s, str);
            ((l90.e) hVar).getClass();
            aVarN6.f349732f = qi1.c.h(strO6, strA);
        } else if (!exdeviceConnectWifiUI.f93680q) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceConnectWifiUI", "password hasn't changed, so do not need to save.", null);
            return;
        }
        String str2 = rg0.j1.u().e() + "exdevice_wifi_infos";
        try {
            byte[] byteArray = exdeviceConnectWifiUI.C.toByteArray();
            com.tencent.mm.vfs.w6.T(str2, byteArray, 0, byteArray.length);
        } catch (IOException e16) {
            e16.getMessage();
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.exdevice.ExdeviceConnectWifiUI", e16, "", new Object[0]);
        }
    }
}
