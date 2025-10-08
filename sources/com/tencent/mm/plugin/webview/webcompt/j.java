package com.tencent.mm.plugin.webview.webcompt;

import android.os.Message;
import android.os.PowerManager;
import com.tencent.matrix.lifecycle.supervisor.AppUIForegroundOwner;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes6.dex */
public final class j extends q3 {
    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        if (msg.what != 1) {
            h0 h0Var = f1.f177608e;
            m2.e("MicroMsg.WebComponent", "unknown message " + msg.what, null);
            return;
        }
        h0 h0Var2 = f1.f177608e;
        if (f1.f177614k) {
            m2.j("MicroMsg.WebComponent", "jsEngine already paused", null);
            return;
        }
        Object systemService = a3.f181960a.getSystemService("power");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        PowerManager powerManager = (PowerManager) systemService;
        if (powerManager.isInteractive()) {
            AppUIForegroundOwner appUIForegroundOwner = AppUIForegroundOwner.INSTANCE;
            if (appUIForegroundOwner.isForeground()) {
                m2.j("MicroMsg.WebComponent", "power interactive " + powerManager.isInteractive() + " isForeground " + appUIForegroundOwner.isForeground(), null);
                return;
            }
        }
        m2.j("MicroMsg.WebComponent", "jsEngine pause", null);
        f1.f177614k = true;
        h0.b(h0Var2).pause();
    }
}
