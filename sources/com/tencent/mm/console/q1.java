package com.tencent.mm.console;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.v9;

/* loaded from: classes9.dex */
public class q1 implements e5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) {
        if (!vs4.c.a() && !v9.f182560b) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Shell", "not coolassist or monkey env, disable hprof dump cmd.", null);
            return;
        }
        ((com.tencent.mm.feature.performance.w1) ((c70.a3) bv4.n0.c(c70.a3.class))).getClass();
        long longExtra = intent.getLongExtra("memory", 419430400L);
        com.tencent.mm.plugin.performance.watchdogs.w wVar = com.tencent.mm.plugin.performance.watchdogs.w.f144338a;
        ((rd5.t0) rd5.t0.f344539d).g(new com.tencent.mm.plugin.performance.watchdogs.u(longExtra));
    }
}
