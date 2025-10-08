package com.tencent.mm.plugin.qrcode.model;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.c0;
import iw1.e0;
import v55.m0;

/* loaded from: classes.dex */
public class k implements m0 {
    @Override // v55.m0
    public Object a() {
        boolean z16 = ((oy1.e) ((e0) n0.c(e0.class))).sa(c0.clicfg_android_scan_launch_wxa_with_delay_finish, 0) == 1;
        m2.j("MicroMsg.scanner.GetA8KeyRedirect", "scanLaunchWxaWithDelayFinish: " + z16, null);
        return Boolean.valueOf(z16);
    }
}
