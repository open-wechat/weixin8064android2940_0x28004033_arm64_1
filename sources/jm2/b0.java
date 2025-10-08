package jm2;

/* loaded from: classes2.dex */
public final class b0 implements pj0.p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d0 f281068a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r f281069b;

    public b0(d0 d0Var, r rVar) {
        this.f281068a = d0Var;
        this.f281069b = rVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006c  */
    @Override // pj0.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(pj0.d r12, pj0.u r13) {
        /*
            r11 = this;
            jm2.f0 r12 = (jm2.f0) r12
            java.lang.String r0 = "task"
            kotlin.jvm.internal.o.g(r12, r0)
            java.lang.String r0 = "status"
            kotlin.jvm.internal.o.g(r13, r0)
            jm2.d0 r0 = jm2.d0.f281076e
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "task callback "
            r0.<init>(r1)
            r0.append(r13)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "Finder.FollowActionMgr"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            pj0.u r0 = pj0.u.f327774f
            jm2.d0 r3 = r11.f281068a
            if (r13 != r0) goto La7
            r3.getClass()
            jm2.r r12 = r11.f281069b
            boolean r13 = r12 instanceof jm2.a0
            java.util.concurrent.ConcurrentLinkedQueue r0 = r3.f281078b
            if (r13 == 0) goto L73
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            java.util.Iterator r4 = r0.iterator()
        L3c:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L74
            java.lang.Object r5 = r4.next()
            r6 = r5
            jm2.r r6 = (jm2.r) r6
            boolean r7 = r6 instanceof jm2.a0
            if (r7 == 0) goto L51
            r7 = r6
            jm2.a0 r7 = (jm2.a0) r7
            goto L52
        L51:
            r7 = r2
        L52:
            if (r7 != 0) goto L55
            goto L6c
        L55:
            r8 = r6
            jm2.a0 r8 = (jm2.a0) r8
            java.lang.String r8 = r8.f281042d
            java.lang.String r7 = r7.f281042d
            boolean r7 = kotlin.jvm.internal.o.b(r7, r8)
            if (r7 == 0) goto L6c
            long r7 = r12.f281177c
            long r9 = r6.f281177c
            int r6 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r6 <= 0) goto L6c
            r6 = 1
            goto L6d
        L6c:
            r6 = 0
        L6d:
            if (r6 == 0) goto L3c
            r13.add(r5)
            goto L3c
        L73:
            r13 = r2
        L74:
            if (r13 == 0) goto La3
            java.util.Iterator r13 = r13.iterator()
        L7a:
            boolean r4 = r13.hasNext()
            if (r4 == 0) goto La3
            java.lang.Object r4 = r13.next()
            jm2.r r4 = (jm2.r) r4
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "drop action now action "
            r5.<init>(r6)
            r5.append(r12)
            r6 = 32
            r5.append(r6)
            r5.append(r4)
            java.lang.String r5 = r5.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r1, r5, r2)
            r0.remove(r4)
            goto L7a
        La3:
            r3.f()
            goto Lbe
        La7:
            boolean r13 = r12.f281094g
            if (r13 == 0) goto Lb2
            java.util.concurrent.ConcurrentLinkedQueue r13 = r3.f281078b
            jm2.r r12 = r12.f281093f
            r13.add(r12)
        Lb2:
            java.lang.Runnable r12 = r3.f281080d
            com.tencent.mm.sdk.platformtools.x3.l(r12)
            java.lang.Runnable r12 = r3.f281080d
            long r0 = jm2.a.f281041a
            com.tencent.mm.sdk.platformtools.x3.i(r12, r0)
        Lbe:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jm2.b0.a(pj0.d, pj0.u):void");
    }
}
