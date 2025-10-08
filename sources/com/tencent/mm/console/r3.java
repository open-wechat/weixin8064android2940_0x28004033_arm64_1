package com.tencent.mm.console;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.v9;
import nt0.id;
import nt0.jd;

/* loaded from: classes6.dex */
public class r3 implements d5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) {
        if (!vs4.c.a() && !v9.f182560b) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Shell", "Environment denied: not coolassist or monkey env", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Shell", "#BRANDS_CLEAR", null);
        com.tencent.mm.sdk.platformtools.r4 r4VarS = jd.s("xagreement_test_configs");
        if (r4VarS != null) {
            r4VarS.d();
        }
        id.f314271a = -1;
        jd.t(jd.c());
        id.a();
    }
}
