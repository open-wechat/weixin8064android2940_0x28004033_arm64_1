package com.tencent.mm.console;

import android.content.Intent;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.v9;
import x52.nl;

/* loaded from: classes6.dex */
public class g4 implements d5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) {
        int i16;
        if (!vs4.c.a() && !v9.f182560b) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Shell", "Environment denied: not coolassist or monkey env", null);
            return;
        }
        String stringExtra = intent.getStringExtra("enable");
        if (TextUtils.isEmpty(stringExtra)) {
            ((r00.i) ((ac.e) bv4.n0.c(ac.e.class))).getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Shell", "FINDER_LIVE_NEW_ENTRANCE: enabled: %s", Integer.valueOf(((Number) nl.f420478j3.p()).intValue()));
            return;
        }
        try {
            i16 = Integer.parseInt(stringExtra);
        } catch (Throwable unused) {
            i16 = -1;
        }
        if (i16 != 0 && i16 != 1) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Shell", "FINDER_LIVE_NEW_ENTRANCE, bad args, use 0 for disable an 1 for enable.", null);
            return;
        }
        int i17 = i16 != 0 ? 0 : 1;
        ((r00.i) ((ac.e) bv4.n0.c(ac.e.class))).getClass();
        r32.a aVar = nl.f420478j3;
        aVar.k(i17);
        ((r00.i) ((ac.e) bv4.n0.c(ac.e.class))).getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Shell", "FINDER_LIVE_NEW_ENTRANCE: status updated, enabled: %s", Integer.valueOf(((Number) aVar.p()).intValue()));
    }
}
