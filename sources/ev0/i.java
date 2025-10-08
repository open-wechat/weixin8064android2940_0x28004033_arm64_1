package ev0;

/* loaded from: classes11.dex */
public final class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f224106d;

    public i(t tVar) {
        this.f224106d = tVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            r11 = this;
            ev0.t r0 = r11.f224106d
            java.lang.Thread r1 = r0.f224139z
            long r2 = java.lang.System.currentTimeMillis()
            java.lang.Long r4 = r0.f224138y
            r5 = 5000(0x1388, double:2.4703E-320)
            java.lang.String r7 = "MicroMsg.NetSceneInit.dkInit"
            r8 = 0
            if (r1 == 0) goto L7a
            java.lang.Thread$State r1 = r1.getState()
            java.lang.Thread$State r9 = java.lang.Thread.State.BLOCKED
            if (r1 != r9) goto L77
            if (r4 == 0) goto L70
            long r9 = r4.longValue()
            long r9 = r2 - r9
            long r9 = java.lang.Math.abs(r9)
            int r1 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r1 < 0) goto L7c
            java.lang.String r1 = "block detected. do report. do dump"
            com.tencent.mm.sdk.platformtools.m2.e(r7, r1, r8)
            com.tencent.mm.autogen.mmdata.rpt.ErrorMsgInfoStruct r1 = new com.tencent.mm.autogen.mmdata.rpt.ErrorMsgInfoStruct
            r1.<init>()
            r9 = 2880(0xb40, double:1.423E-320)
            r1.f53339e = r9
            ev0.a0 r4 = r0.a()
            ev0.t r4 = r4.f224087a
            oh5.g r9 = r4.f224132s
            oh5.n r9 = (oh5.n) r9
            java.lang.Object r9 = r9.getValue()
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            boolean r4 = r4.b()
            if (r4 == 0) goto L53
            r9 = r9 | 2
        L53:
            oh5.g r4 = com.tencent.mm.modelbase.n2.f66616b
            oh5.n r4 = (oh5.n) r4
            java.lang.Object r4 = r4.getValue()
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L65
            r9 = r9 | 4
        L65:
            long r9 = (long) r9
            r1.f53343i = r9
            r1.k()
            com.tencent.matrix.trace.tracer.SignalAnrTracer.j()
            r1 = 0
            goto L7d
        L70:
            java.lang.Long r1 = java.lang.Long.valueOf(r2)
            r0.f224138y = r1
            goto L7c
        L77:
            r0.f224138y = r8
            goto L7c
        L7a:
            r0.f224138y = r8
        L7c:
            r1 = 1
        L7d:
            boolean r4 = com.tencent.mm.sdk.platformtools.m2.k()
            if (r4 == 0) goto La6
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r9 = "doBlockDetect firstBlockTime:"
            r4.<init>(r9)
            java.lang.Long r9 = r0.f224138y
            r4.append(r9)
            java.lang.String r9 = " needDetect:"
            r4.append(r9)
            r4.append(r1)
            java.lang.String r9 = " curTime:"
            r4.append(r9)
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r7, r2, r8)
        La6:
            if (r1 == 0) goto Lb6
            rd5.u0 r1 = rd5.t0.f344539d
            ev0.i r2 = new ev0.i
            r2.<init>(r0)
            rd5.t0 r1 = (rd5.t0) r1
            java.lang.String r0 = "initBlockDetector"
            r1.k(r2, r5, r0)
        Lb6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ev0.i.run():void");
    }
}
