package com.tencent.mm.console;

import android.content.Intent;

/* loaded from: classes6.dex */
public class z0 implements e5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) {
        if (!intent.hasExtra("process_suffix")) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Shell", "[-] WCPRB: process suffix was missing.", null);
            return;
        }
        String stringExtra = intent.getStringExtra("process_suffix");
        if (stringExtra == null) {
            stringExtra = "";
        }
        if (v55.u0.b(com.tencent.mm.sdk.platformtools.a3.f181960a).equals(stringExtra)) {
            String stringExtra2 = intent.getStringExtra("op");
            if (stringExtra2 == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Shell", "[-] WCPRB: op is null or empty.", null);
            } else {
                if (!stringExtra2.equals("report")) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Shell", "[-] WCPRB: unknown op: %s", stringExtra2);
                    return;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Shell", "[+] WCPRB: execute op: %s", stringExtra2);
                yo3.l.INSTANCE.y6(540999682, 0);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Shell", "[+] WCPRB: execute op: %s done", stringExtra2);
            }
        }
    }
}
