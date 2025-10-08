package jf0;

import android.content.BroadcastReceiver;
import android.content.Intent;
import android.os.Process;
import android.os.SystemClock;
import com.tencent.mm.app.z;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.y9;
import java.util.HashMap;

/* loaded from: classes10.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public static int f279603a;

    /* renamed from: b, reason: collision with root package name */
    public static long f279604b;

    /* renamed from: c, reason: collision with root package name */
    public static long f279605c;

    /* renamed from: d, reason: collision with root package name */
    public static final HashMap f279606d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public static final byte[] f279607e = new byte[0];

    /* renamed from: f, reason: collision with root package name */
    public static BroadcastReceiver f279608f = null;

    public static void a(String str, boolean z16) {
        int iMyPid = Process.myPid();
        String str2 = z.f51272c;
        if (iMyPid == f279603a) {
            if (z16) {
                b(str2, str, SystemClock.elapsedRealtime());
                return;
            } else {
                c(str2, str, SystemClock.elapsedRealtime());
                return;
            }
        }
        if (z16) {
            Intent intent = new Intent("com.tencent.mm.ACTION.note_tracemsg_lock");
            intent.putExtra("pid", iMyPid);
            intent.putExtra("processName", str2);
            intent.putExtra("traceMsg", str);
            intent.putExtra("tick", SystemClock.elapsedRealtime());
            intent.setPackage(a3.f181961b);
            a3.f181960a.sendBroadcast(intent, y9.a());
            return;
        }
        Intent intent2 = new Intent("com.tencent.mm.ACTION.note_tracemsg_unlock");
        intent2.putExtra("pid", iMyPid);
        intent2.putExtra("processName", str2);
        intent2.putExtra("traceMsg", str);
        intent2.putExtra("tick", SystemClock.elapsedRealtime());
        intent2.setPackage(a3.f181961b);
        a3.f181960a.sendBroadcast(intent2, y9.a());
    }

    public static void b(String str, String str2, long j16) {
        String str3 = str + "_" + str2;
        synchronized (f279607e) {
            HashMap map = f279606d;
            f fVar = (f) map.get(str3);
            if (fVar == null) {
                fVar = new f(null);
                fVar.f279594d = str;
                fVar.f279595e = str2;
                fVar.f279600m = 0L;
                fVar.f279598h = 0;
                fVar.f279599i = 0;
                map.put(str3, fVar);
            }
            if (fVar.f279602o.getAndIncrement() == 0) {
                fVar.f279601n = j16;
                fVar.f279596f = w4.l(a3.f181960a);
                fVar.f279597g = vs4.c.f385905a;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void c(java.lang.String r8, java.lang.String r9, long r10) {
        /*
            Method dump skipped, instructions count: 255
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jf0.g.c(java.lang.String, java.lang.String, long):void");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:53|9|(2:14|15)|16|17|18|(2:51|19)|55|20|36) */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ad A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void d() {
        /*
            java.lang.String r0 = "failed to call VFSFileOp.mkdirs("
            byte[] r1 = jf0.g.f279607e
            monitor-enter(r1)
            r2 = 0
            r3 = 0
            com.tencent.mm.vfs.r6 r4 = new com.tencent.mm.vfs.r6     // Catch: java.lang.Throwable -> L95 java.io.IOException -> L97
            android.content.Context r5 = com.tencent.mm.sdk.platformtools.a3.f181960a     // Catch: java.lang.Throwable -> L95 java.io.IOException -> L97
            java.io.File r5 = r5.getCacheDir()     // Catch: java.lang.Throwable -> L95 java.io.IOException -> L97
            java.lang.String r6 = "wakelock"
            r4.<init>(r5, r6)     // Catch: java.lang.Throwable -> L95 java.io.IOException -> L97
            java.lang.String r5 = r4.o()     // Catch: java.lang.Throwable -> L95 java.io.IOException -> L97
            boolean r5 = com.tencent.mm.vfs.w6.v(r5)     // Catch: java.lang.Throwable -> L95 java.io.IOException -> L97
            if (r5 == 0) goto L7a
            java.lang.String r0 = "wakelock_stats.bin"
            r5 = 1
            java.lang.String r0 = com.tencent.mm.vfs.e8.k(r0, r2, r5)     // Catch: java.lang.Throwable -> L78 java.io.IOException -> L97
            com.tencent.mm.vfs.z7 r4 = r4.f199852d     // Catch: java.lang.Throwable -> L78 java.io.IOException -> L97
            if (r0 == 0) goto L57
            boolean r5 = r0.isEmpty()     // Catch: java.lang.Throwable -> L78 java.io.IOException -> L97
            if (r5 == 0) goto L32
            goto L57
        L32:
            java.lang.String r5 = r4.f199965f     // Catch: java.lang.Throwable -> L78 java.io.IOException -> L97
            com.tencent.mm.vfs.z7 r12 = new com.tencent.mm.vfs.z7     // Catch: java.lang.Throwable -> L78 java.io.IOException -> L97
            java.lang.String r7 = r4.f199963d     // Catch: java.lang.Throwable -> L78 java.io.IOException -> L97
            java.lang.String r8 = r4.f199964e     // Catch: java.lang.Throwable -> L78 java.io.IOException -> L97
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L78 java.io.IOException -> L97
            r6.<init>()     // Catch: java.lang.Throwable -> L78 java.io.IOException -> L97
            r6.append(r5)     // Catch: java.lang.Throwable -> L78 java.io.IOException -> L97
            r5 = 47
            r6.append(r5)     // Catch: java.lang.Throwable -> L78 java.io.IOException -> L97
            r6.append(r0)     // Catch: java.lang.Throwable -> L78 java.io.IOException -> L97
            java.lang.String r9 = r6.toString()     // Catch: java.lang.Throwable -> L78 java.io.IOException -> L97
            java.lang.String r10 = r4.f199966g     // Catch: java.lang.Throwable -> L78 java.io.IOException -> L97
            java.lang.String r11 = r4.f199967h     // Catch: java.lang.Throwable -> L78 java.io.IOException -> L97
            r6 = r12
            r6.<init>(r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L78 java.io.IOException -> L97
            r4 = r12
        L57:
            java.io.ObjectOutputStream r0 = new java.io.ObjectOutputStream     // Catch: java.lang.Throwable -> L95 java.io.IOException -> L97
            com.tencent.mm.vfs.b3 r5 = com.tencent.mm.vfs.a3.f199467a     // Catch: java.lang.Throwable -> L78 java.io.IOException -> L97
            com.tencent.mm.vfs.z2 r5 = r5.o(r4, r3)     // Catch: java.lang.Throwable -> L78 java.io.IOException -> L97
            java.io.OutputStream r4 = com.tencent.mm.vfs.w6.J(r4, r5, r2)     // Catch: java.lang.Throwable -> L78 java.io.IOException -> L97
            r0.<init>(r4)     // Catch: java.lang.Throwable -> L95 java.io.IOException -> L97
            long r3 = jf0.g.f279604b     // Catch: java.io.IOException -> L74 java.lang.Throwable -> La9
            r0.writeLong(r3)     // Catch: java.io.IOException -> L74 java.lang.Throwable -> La9
            java.util.HashMap r3 = jf0.g.f279606d     // Catch: java.io.IOException -> L74 java.lang.Throwable -> La9
            r0.writeObject(r3)     // Catch: java.io.IOException -> L74 java.lang.Throwable -> La9
        L70:
            r0.close()     // Catch: java.lang.Exception -> La7 java.lang.Throwable -> Lb1
            goto La7
        L74:
            r3 = move-exception
            goto L9b
        L76:
            r2 = r0
            goto Lab
        L78:
            r0 = move-exception
            goto L76
        L7a:
            java.io.IOException r5 = new java.io.IOException     // Catch: java.lang.Throwable -> L95 java.io.IOException -> L97
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L95 java.io.IOException -> L97
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L95 java.io.IOException -> L97
            java.lang.String r0 = r4.o()     // Catch: java.lang.Throwable -> L95 java.io.IOException -> L97
            r6.append(r0)     // Catch: java.lang.Throwable -> L95 java.io.IOException -> L97
            java.lang.String r0 = ")"
            r6.append(r0)     // Catch: java.lang.Throwable -> L95 java.io.IOException -> L97
            java.lang.String r0 = r6.toString()     // Catch: java.lang.Throwable -> L95 java.io.IOException -> L97
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L95 java.io.IOException -> L97
            throw r5     // Catch: java.lang.Throwable -> L95 java.io.IOException -> L97
        L95:
            r2 = move-exception
            goto Lab
        L97:
            r0 = move-exception
            r13 = r3
            r3 = r0
            r0 = r13
        L9b:
            java.lang.String r4 = "MicroMsg.WakeLockStatsManager"
            java.lang.String r5 = "failed to save stats to storage."
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> La9
            com.tencent.mm.sdk.platformtools.m2.n(r4, r3, r5, r2)     // Catch: java.lang.Throwable -> La9
            if (r0 == 0) goto La7
            goto L70
        La7:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb1
            return
        La9:
            r2 = move-exception
            r3 = r0
        Lab:
            if (r3 == 0) goto Lb0
            r3.close()     // Catch: java.lang.Exception -> Lb0 java.lang.Throwable -> Lb1
        Lb0:
            throw r2     // Catch: java.lang.Throwable -> Lb1
        Lb1:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb1
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: jf0.g.d():void");
    }
}
