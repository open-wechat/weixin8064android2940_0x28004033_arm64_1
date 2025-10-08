package com.tencent.mm.console;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.v9;

/* loaded from: classes6.dex */
public class v2 implements d5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) {
        if (!vs4.c.a() && !v9.f182560b) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Shell", "Environment denied: not coolassist or monkey env", null);
            return;
        }
        com.tencent.mm.feature.performance.w1 w1Var = (com.tencent.mm.feature.performance.w1) ((c70.a3) bv4.n0.c(c70.a3.class));
        w1Var.getClass();
        int intExtra = intent.getIntExtra("seconds", 1);
        if (intExtra > 0) {
            w1Var.sa(com.tencent.mm.sdk.platformtools.a3.f181960a, intExtra);
        }
    }
}
