package jm2;

/* loaded from: classes2.dex */
public final class m implements pj0.p {

    /* renamed from: a */
    public final /* synthetic */ o f281142a;

    /* renamed from: b */
    public final /* synthetic */ r f281143b;

    public m(o oVar, r rVar) {
        this.f281142a = oVar;
        this.f281143b = rVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x006a  */
    @Override // pj0.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(pj0.d r13, pj0.u r14) {
        /*
            r12 = this;
            jm2.q r13 = (jm2.q) r13
            java.lang.String r0 = "task"
            kotlin.jvm.internal.o.g(r13, r0)
            java.lang.String r0 = "status"
            kotlin.jvm.internal.o.g(r14, r0)
            jm2.o r0 = jm2.o.f281160e
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "task callback "
            r0.<init>(r1)
            r0.append(r14)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "Finder.FavActionMgr"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            pj0.u r0 = pj0.u.f327774f
            jm2.o r3 = r12.f281142a
            if (r14 != r0) goto La5
            r3.getClass()
            jm2.r r13 = r12.f281143b
            boolean r14 = r13 instanceof jm2.l
            java.util.concurrent.ConcurrentLinkedQueue r0 = r3.f281162b
            if (r14 == 0) goto L71
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>()
            java.util.Iterator r4 = r0.iterator()
        L3c:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L72
            java.lang.Object r5 = r4.next()
            r6 = r5
            jm2.r r6 = (jm2.r) r6
            boolean r7 = r6 instanceof jm2.l
            if (r7 == 0) goto L51
            r7 = r6
            jm2.l r7 = (jm2.l) r7
            goto L52
        L51:
            r7 = r2
        L52:
            if (r7 != 0) goto L55
            goto L6a
        L55:
            r8 = r6
            jm2.l r8 = (jm2.l) r8
            long r8 = r8.f281125e
            long r10 = r7.f281125e
            int r7 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r7 != 0) goto L6a
            long r7 = r13.f281177c
            long r9 = r6.f281177c
            int r6 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r6 <= 0) goto L6a
            r6 = 1
            goto L6b
        L6a:
            r6 = 0
        L6b:
            if (r6 == 0) goto L3c
            r14.add(r5)
            goto L3c
        L71:
            r14 = r2
        L72:
            if (r14 == 0) goto La1
            java.util.Iterator r14 = r14.iterator()
        L78:
            boolean r4 = r14.hasNext()
            if (r4 == 0) goto La1
            java.lang.Object r4 = r14.next()
            jm2.r r4 = (jm2.r) r4
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "drop action now action "
            r5.<init>(r6)
            r5.append(r13)
            r6 = 32
            r5.append(r6)
            r5.append(r4)
            java.lang.String r5 = r5.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r1, r5, r2)
            r0.remove(r4)
            goto L78
        La1:
            r3.e()
            goto Lbc
        La5:
            boolean r14 = r13.f281173g
            if (r14 == 0) goto Lb0
            java.util.concurrent.ConcurrentLinkedQueue r14 = r3.f281162b
            jm2.r r13 = r13.f281172f
            r14.add(r13)
        Lb0:
            java.lang.Runnable r13 = r3.f281164d
            com.tencent.mm.sdk.platformtools.x3.l(r13)
            java.lang.Runnable r13 = r3.f281164d
            long r0 = jm2.a.f281041a
            com.tencent.mm.sdk.platformtools.x3.i(r13, r0)
        Lbc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jm2.m.a(pj0.d, pj0.u):void");
    }
}
