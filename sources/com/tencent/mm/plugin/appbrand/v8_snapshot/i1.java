package com.tencent.mm.plugin.appbrand.v8_snapshot;

import com.tencent.mm.app.z3;
import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes8.dex */
public final class i1 implements z3 {
    @Override // com.tencent.mm.app.z3
    public void a(Thread crashThread, String str, Throwable thr) {
        kotlin.jvm.internal.o.g(crashThread, "crashThread");
        kotlin.jvm.internal.o.g(thr, "thr");
    }

    @Override // com.tencent.mm.app.z3
    public void e(int i16, String str) {
        if (str != null) {
            j1 j1Var = j1.f85489a;
            if (wk5.n0.y(str, "com.eclipsesource.mmv8", false) || wk5.n0.y(str, "mmv8.so", false)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.V8CrashMonitor", "found v8 crash", null);
                com.tencent.mm.plugin.appbrand.app.k0 k0Var = com.tencent.mm.plugin.appbrand.app.k0.f70805a;
                r4 r4VarA = k0Var.a();
                if (r4VarA != null) {
                    r4VarA.C(j1.f85493e, false);
                }
                r4 r4VarA2 = k0Var.a();
                j1Var.b((r4VarA2 != null ? r4VarA2.getInt(j1.f85494f, 0) : 0) + 1);
            }
        }
    }
}
