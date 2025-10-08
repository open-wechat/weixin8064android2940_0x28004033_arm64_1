package ol;

import e65.u;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public class j {

    /* renamed from: g */
    public static final j f320412g = new j();

    /* renamed from: a */
    public final Queue f320413a = new ArrayDeque(64);

    /* renamed from: b */
    public boolean f320414b = false;

    /* renamed from: c */
    public volatile boolean f320415c = false;

    /* renamed from: d */
    public boolean f320416d = true;

    /* renamed from: e */
    public volatile e65.d f320417e = u.d();

    /* renamed from: f */
    public final AtomicBoolean f320418f = new AtomicBoolean(false);

    /* JADX WARN: Removed duplicated region for block: B:44:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void a(java.lang.Runnable r8) {
        /*
            r7 = this;
            monitor-enter(r7)
            f65.j r0 = f65.d.f226142a     // Catch: java.lang.Throwable -> L78
            f65.d r0 = f65.i.a()     // Catch: java.lang.Throwable -> L78
            boolean r1 = r0 instanceof f65.c     // Catch: java.lang.Throwable -> L78
            if (r1 != 0) goto L12
            java.lang.String r1 = r0.d()     // Catch: java.lang.Throwable -> L78
            f65.i.c(r1, r0)     // Catch: java.lang.Throwable -> L78
        L12:
            monitor-enter(r7)     // Catch: java.lang.Throwable -> L78
            boolean r1 = r7.f320414b     // Catch: java.lang.Throwable -> L75
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L1d
            boolean r1 = r7.f320416d     // Catch: java.lang.Throwable -> L75
            if (r1 == 0) goto L23
        L1d:
            boolean r1 = r7.f320415c     // Catch: java.lang.Throwable -> L75
            if (r1 == 0) goto L23
            r1 = r2
            goto L24
        L23:
            r1 = r3
        L24:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L78
            if (r1 != 0) goto L5c
            java.lang.String r1 = "MicroMsg.FirstScreenArrangement"
            java.lang.String r4 = "arrange first screen runnable: %s, %s, %s, %s"
            r5 = 4
            java.lang.Object[] r5 = new java.lang.Object[r5]     // Catch: java.lang.Throwable -> L78
            boolean r6 = r7.f320414b     // Catch: java.lang.Throwable -> L78
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)     // Catch: java.lang.Throwable -> L78
            r5[r3] = r6     // Catch: java.lang.Throwable -> L78
            boolean r3 = r7.f320416d     // Catch: java.lang.Throwable -> L78
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)     // Catch: java.lang.Throwable -> L78
            r5[r2] = r3     // Catch: java.lang.Throwable -> L78
            boolean r2 = r7.f320415c     // Catch: java.lang.Throwable -> L78
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)     // Catch: java.lang.Throwable -> L78
            r3 = 2
            r5[r3] = r2     // Catch: java.lang.Throwable -> L78
            java.util.Queue r2 = r7.f320413a     // Catch: java.lang.Throwable -> L78
            r3 = 3
            r5[r3] = r2     // Catch: java.lang.Throwable -> L78
            com.tencent.mm.sdk.platformtools.m2.j(r1, r4, r5)     // Catch: java.lang.Throwable -> L78
            java.util.Queue r1 = r7.f320413a     // Catch: java.lang.Throwable -> L78
            ol.b r2 = new ol.b     // Catch: java.lang.Throwable -> L78
            r2.<init>(r8, r0)     // Catch: java.lang.Throwable -> L78
            java.util.ArrayDeque r1 = (java.util.ArrayDeque) r1     // Catch: java.lang.Throwable -> L78
            r1.add(r2)     // Catch: java.lang.Throwable -> L78
            goto L73
        L5c:
            java.lang.String r1 = "MicroMsg.FirstScreenArrangement"
            java.lang.String r2 = "FirstScreenArrangement arrange runnable postToMainThread %s"
            java.lang.Object[] r3 = new java.lang.Object[]{r8}     // Catch: java.lang.Throwable -> L78
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r3)     // Catch: java.lang.Throwable -> L78
            e65.d r1 = r7.f320417e     // Catch: java.lang.Throwable -> L78
            ol.b r2 = new ol.b     // Catch: java.lang.Throwable -> L78
            r2.<init>(r8, r0)     // Catch: java.lang.Throwable -> L78
            e65.q r1 = (e65.q) r1     // Catch: java.lang.Throwable -> L78
            r1.u(r2)     // Catch: java.lang.Throwable -> L78
        L73:
            monitor-exit(r7)
            return
        L75:
            r8 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L78
            throw r8     // Catch: java.lang.Throwable -> L78
        L78:
            r8 = move-exception
            monitor-exit(r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: ol.j.a(java.lang.Runnable):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized void b() {
        /*
            r7 = this;
            monitor-enter(r7)
            monitor-enter(r7)     // Catch: java.lang.Throwable -> L55
            boolean r0 = r7.f320414b     // Catch: java.lang.Throwable -> L57
            r1 = 1
            r2 = 0
            if (r0 == 0) goto Lc
            boolean r0 = r7.f320416d     // Catch: java.lang.Throwable -> L57
            if (r0 == 0) goto L12
        Lc:
            boolean r0 = r7.f320415c     // Catch: java.lang.Throwable -> L57
            if (r0 == 0) goto L12
            r0 = r1
            goto L13
        L12:
            r0 = r2
        L13:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L55
            if (r0 != 0) goto L18
            monitor-exit(r7)
            return
        L18:
            f65.j r0 = f65.d.f226142a     // Catch: java.lang.Throwable -> L55
            f65.d r0 = f65.i.a()     // Catch: java.lang.Throwable -> L55
            boolean r3 = r0 instanceof f65.c     // Catch: java.lang.Throwable -> L55
            if (r3 != 0) goto L29
            java.lang.String r3 = r0.d()     // Catch: java.lang.Throwable -> L55
            f65.i.c(r3, r0)     // Catch: java.lang.Throwable -> L55
        L29:
            java.util.Queue r0 = r7.f320413a     // Catch: java.lang.Throwable -> L55
            java.util.ArrayDeque r0 = (java.util.ArrayDeque) r0     // Catch: java.lang.Throwable -> L55
            java.lang.Object r0 = r0.poll()     // Catch: java.lang.Throwable -> L55
            ol.b r0 = (ol.b) r0     // Catch: java.lang.Throwable -> L55
            if (r0 == 0) goto L53
            java.lang.String r3 = "MicroMsg.FirstScreenArrangement"
            java.lang.String r4 = "FirstScreenArrangement tryConsumingWaitingQueue runnable %s, %s"
            r5 = 2
            java.lang.Object[] r5 = new java.lang.Object[r5]     // Catch: java.lang.Throwable -> L55
            java.lang.Runnable r6 = r0.f320395a     // Catch: java.lang.Throwable -> L55
            r5[r2] = r6     // Catch: java.lang.Throwable -> L55
            f65.d r6 = r0.f320396b     // Catch: java.lang.Throwable -> L55
            java.lang.String r6 = r6.d()     // Catch: java.lang.Throwable -> L55
            r5[r1] = r6     // Catch: java.lang.Throwable -> L55
            com.tencent.mm.sdk.platformtools.m2.j(r3, r4, r5)     // Catch: java.lang.Throwable -> L55
            e65.d r3 = r7.f320417e     // Catch: java.lang.Throwable -> L55
            e65.q r3 = (e65.q) r3     // Catch: java.lang.Throwable -> L55
            r3.u(r0)     // Catch: java.lang.Throwable -> L55
            goto L29
        L53:
            monitor-exit(r7)
            return
        L55:
            r0 = move-exception
            goto L5a
        L57:
            r0 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L55
            throw r0     // Catch: java.lang.Throwable -> L55
        L5a:
            monitor-exit(r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ol.j.b():void");
    }
}
