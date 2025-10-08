package qb2;

/* loaded from: classes.dex */
public final class w1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.f f335047d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ rb2.r0 f335048e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e4 f335049f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(com.tencent.mm.modelbase.f fVar, rb2.r0 r0Var, e4 e4Var) {
        super(0);
        this.f335047d = fVar;
        this.f335048e = r0Var;
        this.f335049f = e4Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0074  */
    @Override // di5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke() {
        /*
            r13 = this;
            rb2.r0 r0 = r13.f335048e
            com.tencent.mm.modelbase.f r1 = r13.f335047d
            if (r1 == 0) goto L74
            com.tencent.mm.protobuf.f r2 = r1.f66523d
            wq4.mm1 r2 = (wq4.mm1) r2
            if (r2 == 0) goto L74
            qb2.e4 r3 = r13.f335049f
            tb2.e r4 = r3.f334291b
            java.lang.Class<zd2.x0> r5 = zd2.x0.class
            androidx.lifecycle.c1 r4 = r4.a(r5)
            zd2.x0 r4 = (zd2.x0) r4
            wq4.jp1 r4 = r4.f444317q
            r6 = 5
            r7 = 1
            r8 = 0
            if (r4 == 0) goto L2d
            long r9 = r2.getLong(r6)
            long r11 = r4.getLong(r8)
            int r4 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r4 != 0) goto L2d
            r4 = r7
            goto L2e
        L2d:
            r4 = r8
        L2e:
            r4 = r4 ^ r7
            if (r4 != r7) goto L74
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r4 = "getLotteryRecord invalid resp,liveId:"
            r1.<init>(r4)
            long r6 = r2.getLong(r6)
            java.lang.Long r4 = java.lang.Long.valueOf(r6)
            r1.append(r4)
            java.lang.String r4 = ",current liveId:"
            r1.append(r4)
            androidx.lifecycle.c1 r4 = r3.l(r5)
            zd2.x0 r4 = (zd2.x0) r4
            wq4.jp1 r4 = r4.f444317q
            r5 = 0
            if (r4 == 0) goto L5c
            long r6 = r4.getLong(r8)
            java.lang.Long r4 = java.lang.Long.valueOf(r6)
            goto L5d
        L5c:
            r4 = r5
        L5d:
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            java.lang.String r3 = r3.f334293d
            com.tencent.mm.sdk.platformtools.m2.j(r3, r1, r5)
            if (r0 == 0) goto L88
            java.lang.String r1 = "invalid liveId"
            r3 = 3
            r4 = 10123(0x278b, float:1.4185E-41)
            r0.a(r3, r4, r1, r2)
            goto L88
        L74:
            if (r0 == 0) goto L88
            int r2 = r1.f66520a
            int r3 = r1.f66521b
            java.lang.String r4 = r1.f66522c
            com.tencent.mm.protobuf.f r1 = r1.f66523d
            java.lang.String r5 = "resp"
            kotlin.jvm.internal.o.f(r1, r5)
            wq4.mm1 r1 = (wq4.mm1) r1
            r0.a(r2, r3, r4, r1)
        L88:
            oh5.f0 r0 = oh5.f0.f319900a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: qb2.w1.invoke():java.lang.Object");
    }
}
