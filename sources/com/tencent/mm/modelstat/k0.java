package com.tencent.mm.modelstat;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* loaded from: classes8.dex */
public class k0 extends BroadcastReceiver {
    public k0(f0 f0Var) {
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, final Intent intent) {
        ((rd5.t0) rd5.t0.f344539d).h(new Runnable() { // from class: com.tencent.mm.modelstat.k0$$a
            /* JADX WARN: Removed duplicated region for block: B:24:0x0064 A[Catch: all -> 0x0087, TRY_LEAVE, TryCatch #0 {all -> 0x0087, blocks: (B:3:0x0002, B:5:0x000f, B:10:0x001d, B:13:0x0028, B:16:0x0042, B:18:0x004a, B:19:0x0053, B:23:0x005e, B:24:0x0064), top: B:30:0x0002 }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void run() {
                /*
                    r6 = this;
                    java.lang.String r0 = "MicroMsg.NetTypeReporter"
                    rg0.m r1 = rg0.j1.b()     // Catch: java.lang.Throwable -> L87
                    boolean r1 = r1.m()     // Catch: java.lang.Throwable -> L87
                    r2 = 2
                    r3 = 1
                    r4 = 0
                    if (r1 == 0) goto L64
                    rg0.j1.b()     // Catch: java.lang.Throwable -> L87
                    boolean r1 = rg0.m.s()     // Catch: java.lang.Throwable -> L87
                    if (r1 == 0) goto L19
                    goto L64
                L19:
                    android.content.Intent r1 = r1
                    if (r1 == 0) goto L53
                    java.lang.String r5 = r1.getAction()     // Catch: java.lang.Throwable -> L87
                    boolean r5 = com.tencent.mm.sdk.platformtools.x8.K0(r5)     // Catch: java.lang.Throwable -> L87
                    if (r5 == 0) goto L28
                    goto L53
                L28:
                    java.lang.String r1 = r1.getAction()     // Catch: java.lang.Throwable -> L87
                    java.lang.String r5 = "onReceive action:%s foreground:%b"
                    java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L87
                    r2[r4] = r1     // Catch: java.lang.Throwable -> L87
                    boolean r4 = vs4.c.f385905a     // Catch: java.lang.Throwable -> L87
                    java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)     // Catch: java.lang.Throwable -> L87
                    r2[r3] = r4     // Catch: java.lang.Throwable -> L87
                    com.tencent.mm.sdk.platformtools.m2.j(r0, r5, r2)     // Catch: java.lang.Throwable -> L87
                    boolean r2 = vs4.c.f385905a     // Catch: java.lang.Throwable -> L87
                    if (r2 != 0) goto L42
                    goto L97
                L42:
                    java.lang.String r2 = "android.net.conn.CONNECTIVITY_CHANGE"
                    boolean r1 = r1.equals(r2)     // Catch: java.lang.Throwable -> L87
                    if (r1 == 0) goto L97
                    com.tencent.mm.autogen.events.MMConnectivityChangeEvent r1 = new com.tencent.mm.autogen.events.MMConnectivityChangeEvent     // Catch: java.lang.Throwable -> L87
                    r1.<init>()     // Catch: java.lang.Throwable -> L87
                    r1.e()     // Catch: java.lang.Throwable -> L87
                    goto L97
                L53:
                    java.lang.String r2 = "onReceive %s  "
                    java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L87
                    if (r1 != 0) goto L5c
                    java.lang.String r1 = "intent is null"
                    goto L5e
                L5c:
                    java.lang.String r1 = "action is null"
                L5e:
                    r3[r4] = r1     // Catch: java.lang.Throwable -> L87
                    com.tencent.mm.sdk.platformtools.m2.e(r0, r2, r3)     // Catch: java.lang.Throwable -> L87
                    goto L97
                L64:
                    java.lang.String r1 = "onReceive acc not ready .%b %b"
                    java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L87
                    rg0.m r5 = rg0.j1.b()     // Catch: java.lang.Throwable -> L87
                    boolean r5 = r5.m()     // Catch: java.lang.Throwable -> L87
                    java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)     // Catch: java.lang.Throwable -> L87
                    r2[r4] = r5     // Catch: java.lang.Throwable -> L87
                    rg0.j1.b()     // Catch: java.lang.Throwable -> L87
                    boolean r4 = rg0.m.s()     // Catch: java.lang.Throwable -> L87
                    java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)     // Catch: java.lang.Throwable -> L87
                    r2[r3] = r4     // Catch: java.lang.Throwable -> L87
                    com.tencent.mm.sdk.platformtools.m2.e(r0, r1, r2)     // Catch: java.lang.Throwable -> L87
                    goto L97
                L87:
                    r1 = move-exception
                    boolean r2 = com.tencent.mm.sdk.platformtools.x8.f182599a
                    java.lang.String r1 = com.tencent.mm.sdk.platformtools.c4.c(r1)
                    java.lang.Object[] r1 = new java.lang.Object[]{r1}
                    java.lang.String r2 = "onReceive : %s"
                    com.tencent.mm.sdk.platformtools.m2.e(r0, r2, r1)
                L97:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.modelstat.k0$$a.run():void");
            }
        }, "NetTypeReporter");
    }
}
