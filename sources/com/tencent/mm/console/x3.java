package com.tencent.mm.console;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.v9;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public class x3 implements d5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) {
        if (!vs4.c.a() && !v9.f182560b) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Shell", "Environment denied: not coolassist or monkey env", null);
            return;
        }
        ((com.tencent.mm.feature.performance.w1) ((c70.a3) bv4.n0.c(c70.a3.class))).getClass();
        List listC = com.tencent.mm.plugin.performance.watchdogs.a1.c();
        Iterator it = com.tencent.mm.plugin.performance.watchdogs.a1.a().iterator();
        int iA = 0;
        while (it.hasNext()) {
            iA += ((com.tencent.mm.plugin.performance.watchdogs.y0) it.next()).a();
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ThreadWatchDog", "threads:[%s:%s][%s]", Integer.valueOf(iA), Integer.valueOf(com.tencent.mm.plugin.performance.watchdogs.a1.b()), listC.toString());
    }
}
