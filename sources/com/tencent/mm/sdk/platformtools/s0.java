package com.tencent.mm.sdk.platformtools;

import android.net.wifi.WifiInfo;

/* loaded from: classes9.dex */
public final class s0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ t0 f182479d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(t0 t0Var) {
        super(0);
        this.f182479d = t0Var;
    }

    @Override // di5.a
    public Object invoke() {
        String ssid;
        t0 t0Var = this.f182479d;
        WifiInfo wifiInfo = t0Var.f182497a;
        r4 r4Var = t0Var.f182498b;
        if (wifiInfo == null) {
            ssid = null;
        } else if (r4Var.t("connectivity_compat_key_wifi_ssid", "<unknown ssid>").equals("<unknown ssid>")) {
            ssid = wifiInfo.getSSID();
        } else {
            m2.j("MicroMsg.ConnectivityCompat", "getSsid from cache", null);
            ssid = r4Var.t("connectivity_compat_key_wifi_ssid", "<unknown ssid>");
        }
        if (ssid == null) {
            ssid = "<unknown ssid>";
        }
        StringBuilder sb6 = new StringBuilder("getSsid ");
        sb6.append(ssid);
        sb6.append(' ');
        boolean z16 = x8.f182599a;
        sb6.append(new c4());
        m2.j("MicroMsg.ConnectivityCompat", sb6.toString(), null);
        if (!ssid.equals("<unknown ssid>")) {
            r4Var.A("connectivity_compat_key_wifi_ssid", ssid);
            t0.f182496g = t0Var;
        }
        return ssid;
    }
}
