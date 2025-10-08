package com.tencent.mm.plugin.wallet_index.ui;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes.dex */
public class p implements Runnable {
    public p(q qVar) {
    }

    @Override // java.lang.Runnable
    public void run() {
        String strM0 = x8.m0(a3.f181960a);
        m2.j("MicroMsg.WalletBrandUI", "current top activity: %s", strM0);
        if (strM0 == null || !strM0.equals("WebViewUI")) {
            return;
        }
        m2.s("MicroMsg.WalletBrandUI", "may be not close success", null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1589, 9);
    }
}
