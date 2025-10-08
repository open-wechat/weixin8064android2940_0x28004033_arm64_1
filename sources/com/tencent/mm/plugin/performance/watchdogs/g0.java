package com.tencent.mm.plugin.performance.watchdogs;

import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes11.dex */
public class g0 implements Runnable {
    public g0(b0 b0Var) {
    }

    @Override // java.lang.Runnable
    public void run() {
        co.a.makeText(a3.f181960a, "trigger memory hook\n(toast for debug/coolassist)", 0).show();
    }
}
