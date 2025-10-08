package com.tencent.matrix.lifecycle.supervisor;

/* loaded from: classes11.dex */
public final class m0 {
    public m0(kotlin.jvm.internal.i iVar) {
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x001f, code lost:
    
        if (r2 > 10) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0055 A[Catch: all -> 0x005d, TRY_LEAVE, TryCatch #0 {all -> 0x005d, blocks: (B:28:0x0008, B:30:0x000c, B:32:0x0017, B:34:0x0021, B:36:0x002e, B:37:0x0031, B:38:0x0034, B:40:0x003d, B:43:0x0043, B:44:0x0055), top: B:49:0x0008 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.matrix.lifecycle.supervisor.m0 a(android.content.Context r5) {
        /*
            r4 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.o.g(r5, r0)
            java.lang.String r0 = "Matrix.ProcessSupervisor.Service"
            r1 = 0
            com.tencent.matrix.lifecycle.supervisor.SupervisorService r2 = com.tencent.matrix.lifecycle.supervisor.SupervisorService.f34222p     // Catch: java.lang.Throwable -> L5d
            if (r2 == 0) goto L34
            java.lang.String r2 = "duplicated start"
            java.lang.Object[] r3 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L5d
            vi.j.b(r0, r2, r3)     // Catch: java.lang.Throwable -> L5d
            boolean r2 = com.tencent.matrix.lifecycle.supervisor.SupervisorService.f34219m     // Catch: java.lang.Throwable -> L5d
            if (r2 != 0) goto L21
            int r2 = com.tencent.matrix.lifecycle.supervisor.SupervisorService.f34221o     // Catch: java.lang.Throwable -> L5d
            int r3 = r2 + 1
            com.tencent.matrix.lifecycle.supervisor.SupervisorService.f34221o = r3     // Catch: java.lang.Throwable -> L5d
            r3 = 10
            if (r2 <= r3) goto L65
        L21:
            com.tencent.matrix.lifecycle.supervisor.SupervisorService.f34221o = r1     // Catch: java.lang.Throwable -> L5d
            java.lang.String r2 = "Self Disconnected, try to restart service"
            java.lang.Object[] r3 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L5d
            vi.j.b(r0, r2, r3)     // Catch: java.lang.Throwable -> L5d
            com.tencent.matrix.lifecycle.supervisor.SupervisorService r2 = com.tencent.matrix.lifecycle.supervisor.SupervisorService.f34222p     // Catch: java.lang.Throwable -> L5d
            if (r2 == 0) goto L31
            r2.stopSelf()     // Catch: java.lang.Throwable -> L5d
        L31:
            r2 = 0
            com.tencent.matrix.lifecycle.supervisor.SupervisorService.f34222p = r2     // Catch: java.lang.Throwable -> L5d
        L34:
            com.tencent.matrix.lifecycle.supervisor.d0 r2 = com.tencent.matrix.lifecycle.supervisor.d0.f34247k     // Catch: java.lang.Throwable -> L5d
            r2.getClass()     // Catch: java.lang.Throwable -> L5d
            com.tencent.matrix.lifecycle.supervisor.j0 r2 = com.tencent.matrix.lifecycle.supervisor.d0.f34240d     // Catch: java.lang.Throwable -> L5d
            if (r2 == 0) goto L55
            boolean r2 = r2.f34257a     // Catch: java.lang.Throwable -> L5d
            r3 = 1
            if (r3 == r2) goto L43
            goto L55
        L43:
            android.content.Intent r2 = new android.content.Intent     // Catch: java.lang.Throwable -> L5d
            java.lang.Class<com.tencent.matrix.lifecycle.supervisor.SupervisorService> r3 = com.tencent.matrix.lifecycle.supervisor.SupervisorService.class
            r2.<init>(r5, r3)     // Catch: java.lang.Throwable -> L5d
            r5.startService(r2)     // Catch: java.lang.Throwable -> L5d
            java.lang.String r5 = "start service"
            java.lang.Object[] r2 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L5d
            vi.j.c(r0, r5, r2)     // Catch: java.lang.Throwable -> L5d
            goto L65
        L55:
            java.lang.String r5 = "start: supervisor was disabled"
            java.lang.Object[] r2 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L5d
            vi.j.b(r0, r5, r2)     // Catch: java.lang.Throwable -> L5d
            goto L65
        L5d:
            r5 = move-exception
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.String r2 = ""
            vi.j.d(r0, r5, r2, r1)
        L65:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.matrix.lifecycle.supervisor.m0.a(android.content.Context):com.tencent.matrix.lifecycle.supervisor.m0");
    }
}
