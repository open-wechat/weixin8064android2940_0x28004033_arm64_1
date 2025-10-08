package com.tencent.mm.console;

import android.content.Intent;
import android.os.Process;
import com.tencent.matrix.trace.tracer.SignalAnrTracer;
import com.tencent.mm.sdk.platformtools.v9;

/* loaded from: classes6.dex */
public class o2 implements d5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) {
        if (!vs4.c.a() && !v9.f182560b) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Shell", "Environment denied: not coolassist or monkey env", null);
            return;
        }
        ((com.tencent.mm.feature.performance.w1) ((c70.a3) bv4.n0.c(c70.a3.class))).getClass();
        int intExtra = intent.getIntExtra("pid", -1);
        if (intExtra == -1) {
            intExtra = Process.myPid();
        }
        if (intExtra == Process.myPid()) {
            SignalAnrTracer.j();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MatrixShellService", "Send signal 3 to self", null);
        } else {
            Process.sendSignal(intExtra, 3);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MatrixShellService", "Send signal 3 to pid(%s)", Integer.valueOf(intExtra));
        }
    }
}
