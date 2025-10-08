package com.tencent.mm.console;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

@cv4.b
/* loaded from: classes11.dex */
public class f5 extends bv4.w {
    /* JADX WARN: Type inference failed for: r1v1, types: [com.tencent.mm.console.Shell$Receiver] */
    @Override // bv4.w
    public void onCreate(Context context) {
        if (com.tencent.mm.sdk.platformtools.a3.m() ? vs4.c.a() : true) {
            o0 o0Var = new o0();
            if (o0Var.f61750a == null) {
                o0Var.f61750a = new BroadcastReceiver() { // from class: com.tencent.mm.console.Shell$Receiver
                    @Override // android.content.BroadcastReceiver
                    public void onReceive(Context context2, Intent intent) {
                        String action = intent.getAction();
                        d5 d5Var = (d5) o0.f61748b.get(action);
                        if (d5Var == null) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Shell", "no action found for %s", action);
                        } else if (!com.tencent.mm.sdk.platformtools.a3.q() && !(d5Var instanceof e5)) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Shell", "action[%s] can only run in mm process", action);
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Shell", "shell action %s received on process: %s", action, v55.u0.a(context2));
                            d5Var.a(intent);
                        }
                    }
                };
                boolean zA = eo.h.a(33);
                IntentFilter intentFilter = o0.f61749c;
                if (zA) {
                    context.registerReceiver(o0Var.f61750a, intentFilter, vs4.c.a() ? null : "com.tencent.mm.permission.MOVE_XLOG", null);
                } else {
                    context.registerReceiver(o0Var.f61750a, intentFilter, vs4.c.a() ? null : "com.tencent.mm.permission.MOVE_XLOG", null, 2);
                }
            }
        }
    }
}
