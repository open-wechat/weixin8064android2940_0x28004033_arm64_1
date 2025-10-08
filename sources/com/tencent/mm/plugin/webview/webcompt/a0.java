package com.tencent.mm.plugin.webview.webcompt;

import com.tencent.matrix.lifecycle.supervisor.AppUIForegroundOwner;
import com.tencent.mm.repairer.config.webview.RepairConfigWebComponentLeakFix;

/* loaded from: classes6.dex */
public final class a0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final a0 f177549d = new a0();

    @Override // java.lang.Runnable
    public final void run() {
        h0 h0Var = f1.f177608e;
        if (((Boolean) ((oh5.n) f1.f177613j).getValue()).booleanValue()) {
            if (qy1.d.g().c(new RepairConfigWebComponentLeakFix()) == 1) {
                AppUIForegroundOwner.INSTANCE.addLifecycleCallback(new v());
            } else {
                new y().alive();
            }
        }
    }
}
