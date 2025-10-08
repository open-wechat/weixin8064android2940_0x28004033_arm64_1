package com.tencent.mm.console;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.v9;

/* loaded from: classes11.dex */
public class v3 implements e5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) {
        if (!vs4.c.a() && !v9.f182560b) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Shell", "Environment denied: not coolassist or monkey env", null);
            return;
        }
        ((com.tencent.mm.feature.performance.w1) ((c70.a3) bv4.n0.c(c70.a3.class))).fa(intent);
        ((com.tencent.mm.feature.performance.w1) ((c70.a3) bv4.n0.c(c70.a3.class))).getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MemoryLimitPublisher", "set mute", null);
        com.tencent.mm.plugin.performance.watchdogs.w.f144339b = true;
        com.tencent.mm.feature.performance.w1.f63807f = true;
        ((com.tencent.mm.feature.performance.w1) ((c70.a3) bv4.n0.c(c70.a3.class))).getClass();
        u15.o.f368986d.f368965a = true;
        u15.l.f368981h = true;
        u15.i.f368973d.f368965a = true;
        com.tencent.mm.feature.performance.w1.f63807f = true;
    }
}
