package gl0;

/* loaded from: classes11.dex */
public final class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f254088d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t0 f254089e;

    public d0(int i16, t0 t0Var) {
        this.f254088d = i16;
        this.f254089e = t0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0028  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            r10 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 30
            r2 = 0
            gl0.t0 r3 = r10.f254089e
            int r4 = r10.f254088d
            r5 = 1
            if (r0 < r1) goto L28
            gl0.h1 r0 = gl0.p1.f254161d
            gl0.p1 r0 = r0.a()
            java.lang.String r1 = com.tencent.mm.app.z.f51272c
            java.lang.String r6 = "getProcessName(...)"
            kotlin.jvm.internal.o.f(r1, r6)
            android.app.ApplicationExitInfo r0 = r0.b(r1, r4)
            if (r0 == 0) goto L28
            com.tencent.mm.matrix.battery.accumulate.acc.AccProcLifeStats r1 = r3.i()
            r1.collectExitInfo(r0)
            r0 = r2
            goto L29
        L28:
            r0 = r5
        L29:
            if (r0 == 0) goto L61
            com.tencent.mm.sdk.platformtools.r4 r0 = hl0.f0.a()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r6 = "battery-accproclife-lastpid-alivets-"
            r1.<init>(r6)
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            r6 = 0
            long r0 = r0.getLong(r1, r6)
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            long r8 = r0.longValue()
            int r1 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r1 <= 0) goto L50
            r2 = r5
        L50:
            if (r2 == 0) goto L53
            goto L54
        L53:
            r0 = 0
        L54:
            if (r0 == 0) goto L61
            long r0 = r0.longValue()
            com.tencent.mm.matrix.battery.accumulate.acc.AccProcLifeStats r2 = r3.i()
            r2.collectExitTime(r0)
        L61:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: gl0.d0.run():void");
    }
}
