package com.tencent.mm.plugin.normsg;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public class g extends BroadcastReceiver {
    public g(u uVar) {
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        try {
            if (intent == null) {
                m2.j("MicroMsg.NormsgSourceImpl", "[+] Explained by src, g1.", null);
                return;
            }
            if ("android.intent.action.PACKAGE_REMOVED".equals(intent.getAction()) && intent.getBooleanExtra("android.intent.extra.REPLACING", false)) {
                m2.j("MicroMsg.NormsgSourceImpl", "[+] Explained by src, g2.", null);
            } else {
                if (!"android.intent.action.PACKAGE_ADDED".equals(intent.getAction()) || intent.getBooleanExtra("android.intent.extra.REPLACING", false)) {
                    return;
                }
                yo3.l.INSTANCE.Xa(intent);
            }
        } catch (Throwable unused) {
            m2.s("MicroMsg.NormsgSourceImpl", "[+] Explained by src, g3.", null);
        }
    }
}
