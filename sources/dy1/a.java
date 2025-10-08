package dy1;

import com.tencent.mm.sdk.platformtools.m2;
import gx1.c;
import wq4.rm3;

/* loaded from: classes14.dex */
public abstract class a {
    /* JADX WARN: Removed duplicated region for block: B:49:0x002b A[Catch: all -> 0x003a, TRY_LEAVE, TryCatch #2 {, blocks: (B:37:0x0003, B:39:0x000b, B:42:0x000f, B:43:0x0014, B:49:0x002b, B:50:0x0030, B:55:0x003d, B:46:0x0019), top: B:64:0x0003, inners: #0, #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static synchronized wq4.rm3 a() {
        /*
            java.lang.Class<dy1.a> r0 = dy1.a.class
            monitor-enter(r0)
            java.lang.String r1 = "mmkv_key_hell_PFLOW"
            byte[] r1 = gx1.c.a(r1)     // Catch: java.lang.Throwable -> L3a
            if (r1 == 0) goto L28
            int r2 = r1.length     // Catch: java.lang.Throwable -> L3a
            if (r2 > 0) goto Lf
            goto L28
        Lf:
            wq4.rm3 r2 = new wq4.rm3     // Catch: java.lang.Throwable -> L3a
            r2.<init>()     // Catch: java.lang.Throwable -> L3a
            r2.parseFrom(r1)     // Catch: java.lang.Exception -> L18 java.lang.Throwable -> L3a
            goto L29
        L18:
            r1 = move-exception
            java.lang.String r2 = r1.getMessage()     // Catch: java.lang.Throwable -> L3a
            java.lang.Object[] r2 = new java.lang.Object[]{r2}     // Catch: java.lang.Throwable -> L3a
            java.lang.String r3 = "HABBYGE-MALI.HellPageFlowDao"
            java.lang.String r4 = "HellPageFlowDao.read crash: %s"
            com.tencent.mm.sdk.platformtools.m2.n(r3, r1, r4, r2)     // Catch: java.lang.Throwable -> L3a
        L28:
            r2 = 0
        L29:
            if (r2 != 0) goto L4c
            wq4.rm3 r2 = new wq4.rm3     // Catch: java.lang.Throwable -> L3a
            r2.<init>()     // Catch: java.lang.Throwable -> L3a
            byte[] r1 = r2.toByteArray()     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3c
            java.lang.String r3 = "mmkv_key_hell_PFLOW"
            gx1.c.d(r3, r1)     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3c
            goto L4c
        L3a:
            r1 = move-exception
            goto L4e
        L3c:
            r1 = move-exception
            java.lang.String r3 = r1.getMessage()     // Catch: java.lang.Throwable -> L3a
            java.lang.Object[] r3 = new java.lang.Object[]{r3}     // Catch: java.lang.Throwable -> L3a
            java.lang.String r4 = "HABBYGE-MALI.HellPageFlowDao"
            java.lang.String r5 = "HellPageFlowDao.writeBack crash: %s"
            com.tencent.mm.sdk.platformtools.m2.n(r4, r1, r5, r3)     // Catch: java.lang.Throwable -> L3a
        L4c:
            monitor-exit(r0)
            return r2
        L4e:
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: dy1.a.a():wq4.rm3");
    }

    public static synchronized void b(rm3 rm3Var) {
        if (rm3Var == null) {
            return;
        }
        try {
            c.d("mmkv_key_hell_PFLOW", rm3Var.toByteArray());
        } catch (Exception e16) {
            m2.n("HABBYGE-MALI.HellPageFlowDao", e16, "HellPageFlowDao.writeBack crash: %s", e16.getMessage());
        }
    }
}
