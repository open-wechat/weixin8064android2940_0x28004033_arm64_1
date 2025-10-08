package com.tencent.mm.console;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.v9;

/* loaded from: classes11.dex */
public class u2 implements d5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) {
        wg.u uVar;
        yg.e3 e3VarI;
        if (!vs4.c.a() && !v9.f182560b) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Shell", "Environment denied: not coolassist or monkey env", null);
            return;
        }
        ((com.tencent.mm.feature.performance.w1) ((c70.a3) bv4.n0.c(c70.a3.class))).getClass();
        nh.u0.f311338a = true;
        if (!pg.d.c() || (uVar = (wg.u) pg.d.d().a(wg.u.class)) == null || (e3VarI = uVar.f391888h.i(zg.c.class)) == null) {
            return;
        }
        ((zg.c) e3VarI).o();
    }
}
