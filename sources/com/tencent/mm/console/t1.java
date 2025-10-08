package com.tencent.mm.console;

import android.content.Intent;

/* loaded from: classes11.dex */
public class t1 implements e5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) {
        final com.tencent.mm.feature.performance.w1 w1Var = (com.tencent.mm.feature.performance.w1) ((c70.a3) bv4.n0.c(c70.a3.class));
        w1Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("DUMP_BITMAP", "DUMP_BITMAP", null);
        d70.g.b(new di5.p() { // from class: com.tencent.mm.feature.performance.w1$$f
            @Override // di5.p
            public final Object invoke(Object obj, Object obj2) {
                d70.a aVar = (d70.a) obj2;
                w1 w1Var2 = w1Var;
                w1Var2.getClass();
                long jA = aVar.a();
                w1Var2.f63809d += aVar.size();
                w1Var2.f63810e += jA;
                com.tencent.mm.sdk.platformtools.m2.j("DUMP_BITMAP", "count: %s, sum byte count: %s, %s\n trace: %s", Integer.valueOf(aVar.size()), Long.valueOf(jA), aVar, (String) obj);
                return null;
            }
        });
        com.tencent.mm.sdk.platformtools.m2.j("DUMP_BITMAP", "total bitmap count = %s, total bitmap byte count = %s", Integer.valueOf(w1Var.f63809d), Long.valueOf(w1Var.f63810e));
    }
}
