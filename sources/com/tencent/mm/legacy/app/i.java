package com.tencent.mm.legacy.app;

import com.tencent.matrix.trace.tracer.SignalAnrTracer;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;

/* loaded from: classes10.dex */
public class i implements Runnable {
    public i(j jVar) {
    }

    @Override // java.lang.Runnable
    public void run() {
        if (j1.i().f345513a.f345603d) {
            return;
        }
        m2.e("MicroMsg.DefaultBootStep", "Kernel has not startup done!", null);
        try {
            SignalAnrTracer.j();
        } catch (Throwable th6) {
            m2.e("MicroMsg.DefaultBootStep", "printTrace error, message = %s", th6.getMessage());
        }
    }
}
