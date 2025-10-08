package am2;

/* loaded from: classes2.dex */
public final class l implements pj0.p {

    /* renamed from: a */
    public final /* synthetic */ n f4458a;

    /* renamed from: b */
    public final /* synthetic */ e f4459b;

    public l(n nVar, e eVar) {
        this.f4458a = nVar;
        this.f4459b = eVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x007a  */
    @Override // pj0.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(pj0.d r14, pj0.u r15) {
        /*
            r13 = this;
            am2.q r14 = (am2.q) r14
            java.lang.String r0 = "task"
            kotlin.jvm.internal.o.g(r14, r0)
            java.lang.String r0 = "status"
            kotlin.jvm.internal.o.g(r15, r0)
            am2.n r0 = am2.n.f4461f
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "task callback "
            r0.<init>(r1)
            r0.append(r15)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "MicroMsg.MusicUni.FinderLikeActionMgr"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            pj0.u r0 = pj0.u.f327774f
            am2.n r3 = r13.f4458a
            if (r15 != r0) goto Lb5
            r3.getClass()
            am2.e r14 = r13.f4459b
            boolean r15 = r14 instanceof am2.t
            java.util.concurrent.ConcurrentLinkedQueue r0 = r3.f4463b
            if (r15 == 0) goto L81
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>()
            java.util.Iterator r4 = r0.iterator()
        L3c:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L82
            java.lang.Object r5 = r4.next()
            r6 = r5
            am2.e r6 = (am2.e) r6
            boolean r7 = r6 instanceof am2.t
            if (r7 == 0) goto L51
            r7 = r6
            am2.t r7 = (am2.t) r7
            goto L52
        L51:
            r7 = r2
        L52:
            if (r7 != 0) goto L55
            goto L7a
        L55:
            r8 = r6
            am2.t r8 = (am2.t) r8
            long r9 = r8.f4477g
            long r11 = r7.f4477g
            int r9 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            if (r9 != 0) goto L7a
            fm2.c r7 = r7.f4474d
            long r9 = r7.y0()
            fm2.c r7 = r8.f4474d
            long r7 = r7.y0()
            int r7 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r7 != 0) goto L7a
            long r7 = r14.f4447b
            long r9 = r6.f4447b
            int r6 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r6 <= 0) goto L7a
            r6 = 1
            goto L7b
        L7a:
            r6 = 0
        L7b:
            if (r6 == 0) goto L3c
            r15.add(r5)
            goto L3c
        L81:
            r15 = r2
        L82:
            if (r15 == 0) goto Lb1
            java.util.Iterator r15 = r15.iterator()
        L88:
            boolean r4 = r15.hasNext()
            if (r4 == 0) goto Lb1
            java.lang.Object r4 = r15.next()
            am2.e r4 = (am2.e) r4
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "drop action now action "
            r5.<init>(r6)
            r5.append(r14)
            r6 = 32
            r5.append(r6)
            r5.append(r4)
            java.lang.String r5 = r5.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r1, r5, r2)
            r0.remove(r4)
            goto L88
        Lb1:
            r3.d()
            goto Lcc
        Lb5:
            boolean r15 = r14.f4469g
            if (r15 == 0) goto Lc0
            java.util.concurrent.ConcurrentLinkedQueue r15 = r3.f4463b
            am2.e r14 = r14.f4468f
            r15.add(r14)
        Lc0:
            java.lang.Runnable r14 = r3.f4466e
            com.tencent.mm.sdk.platformtools.x3.l(r14)
            java.lang.Runnable r14 = r3.f4466e
            long r0 = jm2.a.f281041a
            com.tencent.mm.sdk.platformtools.x3.i(r14, r0)
        Lcc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: am2.l.a(pj0.d, pj0.u):void");
    }
}
