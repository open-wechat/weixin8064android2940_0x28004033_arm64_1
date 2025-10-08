package com.tencent.mm.console;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.v9;

/* loaded from: classes11.dex */
public class z2 implements d5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) {
        if (!vs4.c.a() && !v9.f182560b) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Shell", "Environment denied: not coolassist or monkey env", null);
            return;
        }
        com.tencent.mm.feature.performance.w1 w1Var = (com.tencent.mm.feature.performance.w1) ((c70.a3) bv4.n0.c(c70.a3.class));
        w1Var.getClass();
        int intExtra = intent.getIntExtra("seconds", 2);
        if (intExtra <= 0) {
            throw new IllegalStateException("seconds(sampling interval) should > 0");
        }
        synchronized (w1Var) {
            fl0.o4 o4Var = com.tencent.mm.feature.performance.w1.f63808g;
            if (o4Var != null) {
                o4Var.a();
            }
            fl0.o4 o4Var2 = new fl0.o4("Default", intExtra);
            com.tencent.mm.feature.performance.w1.f63808g = o4Var2;
            o4Var2.b();
        }
    }
}
