package w5;

/* loaded from: classes11.dex */
public class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final k f388992d;

    public j(k kVar) {
        this.f388992d = kVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x009e A[Catch: all -> 0x00b0, TryCatch #0 {, blocks: (B:4:0x0019, B:6:0x001e, B:8:0x0045, B:9:0x0049, B:10:0x0050, B:11:0x0051, B:12:0x005b, B:19:0x006c, B:21:0x0076, B:22:0x0078, B:29:0x0086, B:31:0x0095, B:39:0x00ab, B:35:0x009d, B:36:0x009e, B:38:0x00a8, B:43:0x00af, B:23:0x0079, B:27:0x0083, B:13:0x005c, B:17:0x0069), top: B:47:0x0019, inners: #1, #2 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            r9 = this;
            w5.k r0 = r9.f388992d
            r0.getClass()
            t5.a0 r1 = t5.a0.c()
            java.lang.String r2 = w5.k.f388993q
            java.lang.String r3 = "Checking if commands are complete."
            r4 = 0
            java.lang.Throwable[] r5 = new java.lang.Throwable[r4]
            r1.a(r2, r3, r5)
            r0.b()
            java.util.List r1 = r0.f389001n
            monitor-enter(r1)
            android.content.Intent r3 = r0.f389002o     // Catch: java.lang.Throwable -> Lb0
            r5 = 1
            if (r3 == 0) goto L51
            t5.a0 r3 = t5.a0.c()     // Catch: java.lang.Throwable -> Lb0
            java.lang.String r6 = "Removing command %s"
            java.lang.Object[] r7 = new java.lang.Object[r5]     // Catch: java.lang.Throwable -> Lb0
            android.content.Intent r8 = r0.f389002o     // Catch: java.lang.Throwable -> Lb0
            r7[r4] = r8     // Catch: java.lang.Throwable -> Lb0
            java.lang.String r6 = java.lang.String.format(r6, r7)     // Catch: java.lang.Throwable -> Lb0
            java.lang.Throwable[] r7 = new java.lang.Throwable[r4]     // Catch: java.lang.Throwable -> Lb0
            r3.a(r2, r6, r7)     // Catch: java.lang.Throwable -> Lb0
            java.util.List r3 = r0.f389001n     // Catch: java.lang.Throwable -> Lb0
            java.util.ArrayList r3 = (java.util.ArrayList) r3     // Catch: java.lang.Throwable -> Lb0
            java.lang.Object r3 = r3.remove(r4)     // Catch: java.lang.Throwable -> Lb0
            android.content.Intent r3 = (android.content.Intent) r3     // Catch: java.lang.Throwable -> Lb0
            android.content.Intent r6 = r0.f389002o     // Catch: java.lang.Throwable -> Lb0
            boolean r3 = r3.equals(r6)     // Catch: java.lang.Throwable -> Lb0
            if (r3 == 0) goto L49
            r3 = 0
            r0.f389002o = r3     // Catch: java.lang.Throwable -> Lb0
            goto L51
        L49:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> Lb0
            java.lang.String r2 = "Dequeue-d command is not the first."
            r0.<init>(r2)     // Catch: java.lang.Throwable -> Lb0
            throw r0     // Catch: java.lang.Throwable -> Lb0
        L51:
            f6.a r3 = r0.f388995e     // Catch: java.lang.Throwable -> Lb0
            f6.c r3 = (f6.c) r3     // Catch: java.lang.Throwable -> Lb0
            d6.l r3 = r3.f226058a     // Catch: java.lang.Throwable -> Lb0
            w5.b r6 = r0.f388999i     // Catch: java.lang.Throwable -> Lb0
            java.lang.Object r7 = r6.f388969f     // Catch: java.lang.Throwable -> Lb0
            monitor-enter(r7)     // Catch: java.lang.Throwable -> Lb0
            java.util.Map r6 = r6.f388968e     // Catch: java.lang.Throwable -> Lad
            java.util.HashMap r6 = (java.util.HashMap) r6     // Catch: java.lang.Throwable -> Lad
            boolean r6 = r6.isEmpty()     // Catch: java.lang.Throwable -> Lad
            if (r6 != 0) goto L68
            r6 = r5
            goto L69
        L68:
            r6 = r4
        L69:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> Lad
            if (r6 != 0) goto L9e
            java.util.List r6 = r0.f389001n     // Catch: java.lang.Throwable -> Lb0
            java.util.ArrayList r6 = (java.util.ArrayList) r6     // Catch: java.lang.Throwable -> Lb0
            boolean r6 = r6.isEmpty()     // Catch: java.lang.Throwable -> Lb0
            if (r6 == 0) goto L9e
            java.lang.Object r6 = r3.f208251f     // Catch: java.lang.Throwable -> Lb0
            monitor-enter(r6)     // Catch: java.lang.Throwable -> Lb0
            java.util.ArrayDeque r3 = r3.f208249d     // Catch: java.lang.Throwable -> L9b
            boolean r3 = r3.isEmpty()     // Catch: java.lang.Throwable -> L9b
            if (r3 != 0) goto L82
            goto L83
        L82:
            r5 = r4
        L83:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L9b
            if (r5 != 0) goto L9e
            t5.a0 r3 = t5.a0.c()     // Catch: java.lang.Throwable -> Lb0
            java.lang.String r5 = "No more commands & intents."
            java.lang.Throwable[] r4 = new java.lang.Throwable[r4]     // Catch: java.lang.Throwable -> Lb0
            r3.a(r2, r5, r4)     // Catch: java.lang.Throwable -> Lb0
            w5.i r0 = r0.f389003p     // Catch: java.lang.Throwable -> Lb0
            if (r0 == 0) goto Lab
            androidx.work.impl.background.systemalarm.SystemAlarmService r0 = (androidx.work.impl.background.systemalarm.SystemAlarmService) r0     // Catch: java.lang.Throwable -> Lb0
            r0.b()     // Catch: java.lang.Throwable -> Lb0
            goto Lab
        L9b:
            r0 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L9b
            throw r0     // Catch: java.lang.Throwable -> Lb0
        L9e:
            java.util.List r2 = r0.f389001n     // Catch: java.lang.Throwable -> Lb0
            java.util.ArrayList r2 = (java.util.ArrayList) r2     // Catch: java.lang.Throwable -> Lb0
            boolean r2 = r2.isEmpty()     // Catch: java.lang.Throwable -> Lb0
            if (r2 != 0) goto Lab
            r0.f()     // Catch: java.lang.Throwable -> Lb0
        Lab:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb0
            return
        Lad:
            r0 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> Lad
            throw r0     // Catch: java.lang.Throwable -> Lb0
        Lb0:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb0
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: w5.j.run():void");
    }
}
