package com.tencent.mm.sdk.platformtools;

import android.net.wifi.WifiInfo;
import java.util.Objects;

/* loaded from: classes9.dex */
public final class t0 {

    /* renamed from: f, reason: collision with root package name */
    public static final n0 f182495f = new n0(null);

    /* renamed from: g, reason: collision with root package name */
    public static t0 f182496g;

    /* renamed from: a, reason: collision with root package name */
    public final WifiInfo f182497a;

    /* renamed from: b, reason: collision with root package name */
    public final r4 f182498b;

    /* renamed from: c, reason: collision with root package name */
    public final oh5.g f182499c;

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f182500d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f182501e;

    public t0(WifiInfo wifiInfo) {
        WifiInfo wifiInfo2;
        this.f182497a = wifiInfo;
        r4 r4VarH = r4.H("connectivity_compat");
        this.f182498b = r4VarH;
        oh5.h.a(new r0(this));
        this.f182499c = oh5.h.a(new o0(this));
        this.f182500d = oh5.h.a(new s0(this));
        oh5.h.a(new q0(this));
        this.f182501e = oh5.h.a(new p0(this));
        if (wifiInfo == null) {
            m2.j("MicroMsg.ConnectivityCompat", "wifiInfo is null", null);
            f182496g = null;
            r4VarH.A("connectivity_compat_key_wifi_ssid", "<unknown ssid>");
            return;
        }
        t0 t0Var = f182496g;
        if (t0Var != null) {
            boolean zEquals = Objects.equals((t0Var == null || (wifiInfo2 = t0Var.f182497a) == null) ? null : Integer.valueOf(wifiInfo2.getIpAddress()), wifiInfo != null ? Integer.valueOf(wifiInfo.getIpAddress()) : null);
            m2.j("MicroMsg.ConnectivityCompat", "wifiNotChange: " + zEquals, null);
            if (zEquals) {
                return;
            }
        }
        f182496g = null;
        r4VarH.A("connectivity_compat_key_wifi_ssid", "<unknown ssid>");
        m2.j("MicroMsg.ConnectivityCompat", "init wifiInfo", null);
    }
}
