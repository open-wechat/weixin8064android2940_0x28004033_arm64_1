package com.tencent.mm.app;

import java.util.concurrent.Callable;

/* loaded from: classes11.dex */
public final /* synthetic */ class q3$$b1 implements Callable {
    @Override // java.util.concurrent.Callable
    public final Object call() throws Throwable {
        c70.s3 s3VarH = com.tencent.mm.plugin.performance.watchdogs.b0.A.h(false, 5);
        StringBuilder sb6 = new StringBuilder();
        try {
            sb6.append("totalMem:");
            sb6.append(s3VarH.f19903x.totalMem / 1000);
            sb6.append(" ");
            sb6.append("VmSize:");
            sb6.append(s3VarH.f19884e);
            sb6.append(" ");
            sb6.append("javaMaxMem:");
            sb6.append(s3VarH.f19897r / 1000);
            sb6.append(" ");
            sb6.append("javaUsedMem:");
            sb6.append(s3VarH.f19895p / 1000);
            sb6.append(" ");
            sb6.append("javaFreeMem:");
            sb6.append((s3VarH.f19897r - s3VarH.f19895p) / 1000);
            return sb6.toString();
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MemoryInfo", "getAnrReportMemoryInfoString error : %s", th6.getMessage());
            return sb6.toString();
        }
    }
}
