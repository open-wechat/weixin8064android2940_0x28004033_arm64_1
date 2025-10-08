package jf0;

import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import com.tencent.mars.comm.WakerLock;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes10.dex */
public abstract class h {

    /* renamed from: a */
    public static final SparseArray f279609a = new SparseArray();

    /* renamed from: b */
    public static final q3 f279610b = new q3(Looper.getMainLooper());

    /* renamed from: c */
    public static final byte[] f279611c = new byte[0];

    /* JADX WARN: Removed duplicated region for block: B:71:0x0085 A[Catch: all -> 0x00ad, TryCatch #6 {all -> 0x00ad, blocks: (B:69:0x006e, B:71:0x0085, B:73:0x009e, B:72:0x0091), top: B:98:0x006e }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0091 A[Catch: all -> 0x00ad, TryCatch #6 {all -> 0x00ad, blocks: (B:69:0x006e, B:71:0x0085, B:73:0x009e, B:72:0x0091), top: B:98:0x006e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a() {
        /*
            int r0 = jf0.g.f279603a
            if (r0 != 0) goto Lc4
            int r0 = android.os.Process.myPid()
            jf0.g.f279603a = r0
            jf0.e r0 = new jf0.e
            r0.<init>()
            jf0.g.f279608f = r0
            byte[] r0 = jf0.g.f279607e
            monitor-enter(r0)
            r1 = 0
            android.content.Context r2 = com.tencent.mm.sdk.platformtools.a3.f181960a     // Catch: java.lang.Throwable -> L54
            java.io.File r2 = r2.getCacheDir()     // Catch: java.lang.Throwable -> L54
            java.lang.String r3 = "wakelock/wakelock_stats.bin"
            java.io.File r4 = new java.io.File     // Catch: java.lang.Throwable -> L54
            r4.<init>(r2, r3)     // Catch: java.lang.Throwable -> L54
            com.tencent.mm.vfs.z7 r2 = new com.tencent.mm.vfs.z7     // Catch: java.lang.Throwable -> L54
            r6 = 0
            r7 = 0
            java.lang.String r8 = r4.getPath()     // Catch: java.lang.Throwable -> L54
            r9 = 0
            r10 = 0
            r5 = r2
            r5.<init>(r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L54
            java.io.ObjectInputStream r3 = new java.io.ObjectInputStream     // Catch: java.lang.Throwable -> L54
            com.tencent.mm.vfs.b3 r4 = com.tencent.mm.vfs.a3.f199467a     // Catch: java.lang.Throwable -> L54
            com.tencent.mm.vfs.z2 r4 = r4.o(r2, r1)     // Catch: java.lang.Throwable -> L54
            java.io.InputStream r2 = com.tencent.mm.vfs.w6.E(r2, r4)     // Catch: java.lang.Throwable -> L54
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L54
            long r4 = r3.readLong()     // Catch: java.lang.Throwable -> L55
            jf0.g.f279604b = r4     // Catch: java.lang.Throwable -> L55
            java.lang.Object r2 = r3.readObject()     // Catch: java.lang.Throwable -> L55
            java.util.HashMap r2 = (java.util.HashMap) r2     // Catch: java.lang.Throwable -> L55
            if (r2 == 0) goto L69
            java.util.HashMap r4 = jf0.g.f279606d     // Catch: java.lang.Throwable -> L55
            r4.putAll(r2)     // Catch: java.lang.Throwable -> L55
            goto L69
        L54:
            r3 = r1
        L55:
            java.lang.String r2 = "MicroMsg.WakeLockStatsManager"
            java.lang.String r4 = "failed to load stats from storage, use default value for last stats info."
            com.tencent.mm.sdk.platformtools.m2.e(r2, r4, r1)     // Catch: java.lang.Throwable -> Lba
            long r4 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> Lba
            jf0.g.f279604b = r4     // Catch: java.lang.Throwable -> Lba
            java.util.HashMap r2 = jf0.g.f279606d     // Catch: java.lang.Throwable -> Lba
            r2.clear()     // Catch: java.lang.Throwable -> Lba
            if (r3 == 0) goto L6c
        L69:
            r3.close()     // Catch: java.lang.Exception -> L6c java.lang.Throwable -> Lc1
        L6c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lc1
            r0 = 0
            android.content.IntentFilter r4 = new android.content.IntentFilter     // Catch: java.lang.Throwable -> Lad
            r4.<init>()     // Catch: java.lang.Throwable -> Lad
            java.lang.String r2 = "com.tencent.mm.ACTION.note_tracemsg_lock"
            r4.addAction(r2)     // Catch: java.lang.Throwable -> Lad
            java.lang.String r2 = "com.tencent.mm.ACTION.note_tracemsg_unlock"
            r4.addAction(r2)     // Catch: java.lang.Throwable -> Lad
            r2 = 33
            boolean r2 = eo.h.a(r2)     // Catch: java.lang.Throwable -> Lad
            if (r2 == 0) goto L91
            android.content.Context r2 = com.tencent.mm.sdk.platformtools.a3.f181960a     // Catch: java.lang.Throwable -> Lad
            android.content.BroadcastReceiver r3 = jf0.g.f279608f     // Catch: java.lang.Throwable -> Lad
            java.lang.String r5 = com.tencent.mm.sdk.platformtools.y9.a()     // Catch: java.lang.Throwable -> Lad
            r2.registerReceiver(r3, r4, r5, r1)     // Catch: java.lang.Throwable -> Lad
            goto L9e
        L91:
            android.content.Context r2 = com.tencent.mm.sdk.platformtools.a3.f181960a     // Catch: java.lang.Throwable -> Lad
            android.content.BroadcastReceiver r3 = jf0.g.f279608f     // Catch: java.lang.Throwable -> Lad
            java.lang.String r5 = com.tencent.mm.sdk.platformtools.y9.a()     // Catch: java.lang.Throwable -> Lad
            r6 = 0
            r7 = 2
            r2.registerReceiver(r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> Lad
        L9e:
            java.lang.String r1 = "MicroMsg.WakeLockStatsManager"
            java.lang.String r2 = "WakeLockStatsManager is attached to process [%s]"
            r3 = 1
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> Lad
            java.lang.String r4 = com.tencent.mm.app.z.f51272c     // Catch: java.lang.Throwable -> Lad
            r3[r0] = r4     // Catch: java.lang.Throwable -> Lad
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r3)     // Catch: java.lang.Throwable -> Lad
            goto Lc4
        Lad:
            r1 = move-exception
            java.lang.String r2 = "MicroMsg.WakeLockStatsManager"
            java.lang.String r3 = "[-] Fail to register reciever, statistics will be done in each process separately."
            java.lang.Object[] r4 = new java.lang.Object[r0]
            com.tencent.mm.sdk.platformtools.m2.n(r2, r1, r3, r4)
            jf0.g.f279603a = r0
            goto Lc4
        Lba:
            r1 = move-exception
            if (r3 == 0) goto Lc0
            r3.close()     // Catch: java.lang.Exception -> Lc0 java.lang.Throwable -> Lc1
        Lc0:
            throw r1     // Catch: java.lang.Throwable -> Lc1
        Lc1:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lc1
            throw r1
        Lc4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jf0.h.a():void");
    }

    public static void b(WakerLock wakerLock, String str) {
        synchronized (f279611c) {
            SparseArray sparseArray = f279609a;
            d dVar = (d) sparseArray.get(wakerLock.hashCode());
            if (dVar == null) {
                dVar = new d(wakerLock);
                sparseArray.put(wakerLock.hashCode(), dVar);
            }
            Map map = dVar.f279593c;
            if (!((HashMap) map).containsKey(str)) {
                ((HashMap) map).put(str, new c(str, SystemClock.elapsedRealtime()));
            }
            g.a(str, true);
            q3 q3Var = f279610b;
            if (!dVar.f279591a) {
                dVar.f279591a = true;
                q3Var.postDelayed(dVar.f279592b, 60000L);
            }
        }
    }
}
