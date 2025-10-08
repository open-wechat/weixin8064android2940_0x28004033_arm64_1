package cj2;

import to2.w1;

/* loaded from: classes2.dex */
public final class d1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f24058d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w1 f24059e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i1 f24060f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(kotlin.jvm.internal.h0 h0Var, w1 w1Var, i1 i1Var) {
        super(1);
        this.f24058d = h0Var;
        this.f24059e = w1Var;
        this.f24060f = i1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
    @Override // di5.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke(java.lang.Object r10) {
        /*
            r9 = this;
            com.tencent.mm.protocal.protobuf.FinderObject r10 = (com.tencent.mm.protocal.protobuf.FinderObject) r10
            kotlin.jvm.internal.h0 r0 = r9.f24058d
            java.lang.Object r1 = r0.f292782d
            g32.s2 r1 = (g32.s2) r1
            r2 = 1
            r3 = 12
            r4 = 0
            if (r1 == 0) goto L20
            g32.r2 r1 = r1.d()
            long r5 = r10.getId()
            long r7 = r1.getLong(r3)
            int r1 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r1 != 0) goto L20
            r1 = r2
            goto L21
        L20:
            r1 = r4
        L21:
            if (r1 != 0) goto L30
            to2.w1 r1 = r9.f24059e
            long r5 = r10.getId()
            boolean r1 = r1.B3(r5)
            if (r1 == 0) goto L30
            goto L31
        L30:
            r2 = r4
        L31:
            if (r2 == 0) goto L6e
            cj2.i1 r1 = r9.f24060f
            java.lang.String r1 = r1.f24096c
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "requestCache: remove read feed, id = "
            r4.<init>(r5)
            long r5 = r10.getId()
            java.lang.String r10 = ah0.v.t(r5)
            r4.append(r10)
            java.lang.String r10 = " tabTipsObjectId="
            r4.append(r10)
            java.lang.Object r10 = r0.f292782d
            g32.s2 r10 = (g32.s2) r10
            if (r10 == 0) goto L5d
            g32.r2 r10 = r10.d()
            long r5 = r10.getLong(r3)
            goto L5f
        L5d:
            r5 = 0
        L5f:
            java.lang.String r10 = ah0.v.t(r5)
            r4.append(r10)
            java.lang.String r10 = r4.toString()
            r0 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r10, r0)
        L6e:
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r2)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: cj2.d1.invoke(java.lang.Object):java.lang.Object");
    }
}
