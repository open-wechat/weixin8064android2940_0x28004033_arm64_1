package com.tencent.mm.console;

import android.content.Intent;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.v9;

/* loaded from: classes6.dex */
public class l4 implements d5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) {
        int i16;
        if (!vs4.c.a() && !v9.f182560b) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Shell", "Environment denied: not coolassist or monkey env", null);
            return;
        }
        String stringExtra = intent.getStringExtra("enable");
        if (TextUtils.isEmpty(stringExtra)) {
            ((r00.k) ((bc.o) bv4.n0.c(bc.o.class))).getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Shell", "FINDER_SUPPORT_FIND_PAGE_LIVE: enabled: %s", Integer.valueOf(((Number) n32.b.f308596a.p()).intValue()));
            return;
        }
        try {
            i16 = Integer.parseInt(stringExtra);
        } catch (Throwable unused) {
            i16 = -1;
        }
        if (i16 != 0 && i16 != 1) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Shell", "FINDER_SUPPORT_FIND_PAGE_LIVE, bad args, use 0 for disable an 1 for enable.", null);
            return;
        }
        ((r00.k) ((bc.o) bv4.n0.c(bc.o.class))).getClass();
        o32.g gVar = n32.b.f308596a;
        gVar.k(i16);
        ((r00.k) ((bc.o) bv4.n0.c(bc.o.class))).getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Shell", "FINDER_SUPPORT_FIND_PAGE_LIVE: status updated, enabled: %s", Integer.valueOf(((Number) gVar.p()).intValue()));
    }
}
