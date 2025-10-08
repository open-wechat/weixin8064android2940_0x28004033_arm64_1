package com.tencent.mm.wallet_core;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import iw1.c0;
import iw1.d0;
import iw1.e0;
import v55.c1;
import v55.y;

/* loaded from: classes10.dex */
public class b {

    /* renamed from: a */
    public static b f200436a;

    public static b a() {
        if (f200436a == null) {
            f200436a = new b();
        }
        return f200436a;
    }

    public boolean b() {
        return d(d0.clicfg_open_kinda_bind_card, true);
    }

    public final boolean c(c0 c0Var, boolean z16) {
        ((kz.a) ((lz.h) n0.c(lz.h.class))).da("kinda");
        if ("open".equals(z.f182627l)) {
            return true;
        }
        if ("close".equals(z.f182627l)) {
            return false;
        }
        int i16 = c1.f378898a.i(y.RepairerConfig_Pay_KindaConfigEnable_Int, 0);
        if (i16 == 1) {
            return true;
        }
        if (i16 == 2) {
            return false;
        }
        boolean zNa = ((oy1.e) ((e0) n0.c(e0.class))).Na(c0Var, z16);
        m2.j("MicroMsg.TenPaySdkAbTest", "isKindaEnable svrConfig %s", Boolean.valueOf(zNa));
        return zNa;
    }

    public final boolean d(d0 d0Var, boolean z16) {
        ((kz.a) ((lz.h) n0.c(lz.h.class))).da("kinda");
        if ("open".equals(z.f182627l)) {
            return true;
        }
        if ("close".equals(z.f182627l)) {
            return false;
        }
        int i16 = c1.f378898a.i(y.RepairerConfig_Pay_KindaConfigEnable_Int, 0);
        if (i16 == 1) {
            return true;
        }
        if (i16 == 2) {
            return false;
        }
        boolean zNa = ((oy1.e) ((e0) n0.c(e0.class))).Na(d0Var, z16);
        m2.j("MicroMsg.TenPaySdkAbTest", "isKindaEnable svrConfig %s", Boolean.valueOf(zNa));
        return zNa;
    }

    public boolean e() {
        return d(d0.clicfg_pay_security_kinda_switch_android, false);
    }

    public boolean f() {
        boolean z16 = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_android_tenpay_offline_cert_rsa_2048, 0) == 1;
        m2.j("MicroMsg.TenPaySdkAbTest", "isOfflineOpen2048 %s", Boolean.valueOf(z16));
        return z16;
    }

    public boolean g() {
        m2.j("MicroMsg.TenPaySdkAbTest", "isPwdOpen2048 %s", Boolean.TRUE);
        return true;
    }
}
