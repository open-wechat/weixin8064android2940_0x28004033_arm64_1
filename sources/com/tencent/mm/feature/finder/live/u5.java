package com.tencent.mm.feature.finder.live;

/* loaded from: classes.dex */
public final class u5 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z5 f63074a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f63075b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ us4.n f63076c;

    public u5(z5 z5Var, long j16, us4.n nVar) {
        this.f63074a = z5Var;
        this.f63075b = j16;
        this.f63076c = nVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0059  */
    @Override // a65.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object call(java.lang.Object r9) {
        /*
            r8 = this;
            com.tencent.mm.modelbase.f r9 = (com.tencent.mm.modelbase.f) r9
            r0 = 1
            r1 = 0
            if (r9 == 0) goto Lc
            int r2 = r9.f66520a
            if (r2 != 0) goto Lc
            r2 = r0
            goto Ld
        Lc:
            r2 = r1
        Ld:
            long r3 = r8.f63075b
            java.lang.String r5 = "get carouselInfo for product "
            com.tencent.mm.feature.finder.live.z5 r6 = r8.f63074a
            r7 = 0
            if (r2 == 0) goto L66
            int r2 = r9.f66521b
            if (r2 != 0) goto L66
            wq4.zw1 r2 = new wq4.zw1
            r2.<init>()
            com.tencent.mm.protobuf.f r9 = r9.f66523d
            wq4.s52 r9 = (wq4.s52) r9
            com.tencent.mm.protobuf.g r9 = r9.getByteString(r0)
            if (r9 == 0) goto L2e
            byte[] r9 = r9.g()
            goto L2f
        L2e:
            r9 = r7
        L2f:
            if (r9 != 0) goto L32
            goto L42
        L32:
            r2.parseFrom(r9)     // Catch: java.lang.Exception -> L36
            goto L43
        L36:
            r9 = move-exception
            java.lang.Object[] r9 = new java.lang.Object[]{r9}
            java.lang.String r0 = "safeParser"
            java.lang.String r2 = ""
            com.tencent.mm.sdk.platformtools.m2.m(r0, r2, r9)
        L42:
            r2 = r7
        L43:
            java.lang.String r9 = r6.f63178d
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r5)
            r0.append(r3)
            java.lang.String r3 = ", items = "
            r0.append(r3)
            if (r2 == 0) goto L59
            java.util.LinkedList r1 = r2.getList(r1)
            goto L5a
        L59:
            r1 = r7
        L5a:
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r9, r0, r7)
            r7 = r2
            goto L8b
        L66:
            java.lang.String r0 = r6.f63178d
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r5)
            r1.append(r3)
            java.lang.String r2 = " failed, errtype = "
            r1.append(r2)
            int r2 = r9.f66520a
            r1.append(r2)
            java.lang.String r2 = ", errcode = "
            r1.append(r2)
            int r9 = r9.f66521b
            r1.append(r9)
            java.lang.String r9 = r1.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r0, r9, r7)
        L8b:
            us4.n r9 = r8.f63076c
            r9.a(r7)
            oh5.f0 r9 = oh5.f0.f319900a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.feature.finder.live.u5.call(java.lang.Object):java.lang.Object");
    }
}
