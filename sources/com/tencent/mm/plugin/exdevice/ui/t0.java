package com.tencent.mm.plugin.exdevice.ui;

import wq4.tl3;
import wq4.uc4;
import wq4.ul3;

/* loaded from: classes10.dex */
public class t0 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f94119a = false;

    /* renamed from: b, reason: collision with root package name */
    public p0 f94120b = p0.CONNECT_PROTO_TYPE_WIFI;

    /* renamed from: c, reason: collision with root package name */
    public q0 f94121c;

    /* renamed from: d, reason: collision with root package name */
    public r0 f94122d;

    /* renamed from: e, reason: collision with root package name */
    public tl3 f94123e;

    /* renamed from: f, reason: collision with root package name */
    public ul3 f94124f;

    /* renamed from: g, reason: collision with root package name */
    public String f94125g;

    /* renamed from: h, reason: collision with root package name */
    public uc4 f94126h;

    /* renamed from: i, reason: collision with root package name */
    public String f94127i;

    public t0(ExdeviceBindDeviceUI exdeviceBindDeviceUI, d0 d0Var) {
    }

    public String a() {
        if (this.f94120b != p0.CONNECT_PROTO_TYPE_WIFI) {
            return this.f94121c.f94081b;
        }
        ul3 ul3Var = this.f94124f;
        if (ul3Var == null) {
            return null;
        }
        return ul3Var.f411717f;
    }

    public String b() {
        if (this.f94120b != p0.CONNECT_PROTO_TYPE_WIFI) {
            return this.f94121c.f94081b;
        }
        return this.f94122d.f94091a + this.f94122d.f94092b;
    }
}
