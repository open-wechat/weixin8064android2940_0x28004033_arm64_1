package com.tencent.mm.console;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.v9;

/* loaded from: classes11.dex */
public class n2 implements d5 {
    @Override // com.tencent.mm.console.d5
    public void a(final Intent intent) {
        if (!vs4.c.a() && !v9.f182560b) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Shell", "Environment denied: not coolassist or monkey env", null);
        } else {
            ((com.tencent.mm.feature.performance.w1) ((c70.a3) bv4.n0.c(c70.a3.class))).getClass();
            wg.a.b(com.tencent.matrix.batterycanary.monitor.feature.c.class, new dh.t0() { // from class: com.tencent.mm.feature.performance.w1$$g
                /* JADX WARN: Removed duplicated region for block: B:10:0x003f  */
                @Override // dh.t0
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final void accept(java.lang.Object r9) {
                    /*
                        r8 = this;
                        com.tencent.matrix.batterycanary.monitor.feature.c r9 = (com.tencent.matrix.batterycanary.monitor.feature.c) r9
                        android.content.Intent r0 = r1
                        java.lang.String r1 = "pid"
                        r2 = -1
                        int r1 = r0.getIntExtra(r1, r2)
                        if (r1 != r2) goto L11
                        int r1 = android.os.Process.myPid()
                    L11:
                        java.lang.String r3 = "tid"
                        int r2 = r0.getIntExtra(r3, r2)
                        java.lang.String r3 = "MicroMsg.MatrixShellService"
                        r4 = 0
                        if (r2 <= 0) goto L3f
                        java.lang.StringBuilder r5 = new java.lang.StringBuilder
                        java.lang.String r6 = "#MATRIX_BATTERY_DUMP_THREAD, pid = "
                        r5.<init>(r6)
                        r5.append(r1)
                        java.lang.String r6 = ", tid = "
                        r5.append(r6)
                        r5.append(r2)
                        java.lang.String r5 = r5.toString()
                        com.tencent.mm.sdk.platformtools.m2.j(r3, r5, r4)
                        dh.t1 r5 = dh.u1.e(r1, r2)
                        if (r5 == 0) goto L3f
                        java.lang.String r5 = r5.f211446a
                        goto L40
                    L3f:
                        r5 = r4
                    L40:
                        boolean r5 = android.text.TextUtils.isEmpty(r5)
                        r6 = 1
                        if (r5 == 0) goto L8e
                        java.lang.String r5 = "name"
                        java.lang.String r0 = r0.getStringExtra(r5)
                        boolean r5 = android.text.TextUtils.isEmpty(r0)
                        if (r5 != 0) goto L8e
                        java.lang.StringBuilder r5 = new java.lang.StringBuilder
                        java.lang.String r7 = "#MATRIX_BATTERY_DUMP_THREAD, name = "
                        r5.<init>(r7)
                        r5.append(r0)
                        java.lang.String r5 = r5.toString()
                        com.tencent.mm.sdk.platformtools.m2.j(r3, r5, r4)
                        com.tencent.matrix.batterycanary.monitor.feature.JiffiesMonitorFeature$JiffiesSnapshot r9 = r9.k(r6)
                        yg.y2 r9 = r9.f33975h
                        java.util.List r9 = r9.f436550a
                        java.util.Iterator r9 = r9.iterator()
                    L70:
                        boolean r3 = r9.hasNext()
                        if (r3 == 0) goto L8e
                        java.lang.Object r3 = r9.next()
                        com.tencent.matrix.batterycanary.monitor.feature.JiffiesMonitorFeature$JiffiesSnapshot$ThreadJiffiesEntry r3 = (com.tencent.matrix.batterycanary.monitor.feature.JiffiesMonitorFeature$JiffiesSnapshot.ThreadJiffiesEntry) r3
                        java.lang.String r4 = r3.f33979c
                        boolean r4 = r4.equalsIgnoreCase(r0)
                        if (r4 != 0) goto L8c
                        java.lang.String r4 = r3.f33979c
                        boolean r4 = r4.startsWith(r0)
                        if (r4 == 0) goto L70
                    L8c:
                        int r2 = r3.f33978b
                    L8e:
                        if (r2 >= 0) goto L9c
                        android.content.Context r9 = com.tencent.mm.sdk.platformtools.a3.f181960a
                        java.lang.String r0 = "Can NOT get thread tid, abort"
                        android.widget.Toast r9 = co.a.makeText(r9, r0, r6)
                        r9.show()
                        goto La7
                    L9c:
                        java.lang.Integer r9 = java.lang.Integer.valueOf(r2)
                        java.util.List r9 = java.util.Collections.singletonList(r9)
                        v15.b.a(r1, r9)
                    La7:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.feature.performance.w1$$g.accept(java.lang.Object):void");
                }
            });
        }
    }
}
