package com.tencent.mm.plugin.performance.jectl;

import com.tencent.mm.app.z3;
import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes6.dex */
public class c implements z3 {
    public c(JeVersion$JeService jeVersion$JeService) {
    }

    @Override // com.tencent.mm.app.z3
    public void a(Thread thread, String str, Throwable th6) {
        r4 r4Var = a.f144194a;
        r4Var.x("JV_KEY_CRASH_TIMES_INT", r4Var.n("JV_KEY_CRASH_TIMES_INT", 0) + 1);
    }

    @Override // com.tencent.mm.app.z3
    public void e(int i16, String str) {
        r4 r4Var = a.f144194a;
        r4Var.x("JV_KEY_CRASH_TIMES_INT", r4Var.n("JV_KEY_CRASH_TIMES_INT", 0) + 1);
    }
}
