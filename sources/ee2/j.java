package ee2;

/* loaded from: classes3.dex */
public final class j extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r2 f220636d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(r2 r2Var) {
        super(1);
        this.f220636d = r2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b0  */
    @Override // di5.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke(java.lang.Object r10) {
        /*
            r9 = this;
            com.tencent.mm.modelbase.f r10 = (com.tencent.mm.modelbase.f) r10
            java.lang.String r0 = "result"
            kotlin.jvm.internal.o.g(r10, r0)
            int r0 = r10.f66520a
            if (r0 != 0) goto Lf
            int r1 = r10.f66521b
            if (r1 == 0) goto L17
        Lf:
            int r1 = r10.f66521b
            boolean r0 = j42.o.b(r0, r1)
            if (r0 == 0) goto Lcf
        L17:
            com.tencent.mm.protobuf.f r10 = r10.f66523d
            wq4.wz0 r10 = (wq4.wz0) r10
            r0 = 2
            com.tencent.mm.protobuf.f r10 = r10.getCustom(r0)
            com.tencent.mm.protocal.protobuf.FinderObject r10 = (com.tencent.mm.protocal.protobuf.FinderObject) r10
            if (r10 == 0) goto Lcf
            ee2.r2 r1 = r9.f220636d
            java.lang.Class<zd2.v0> r2 = zd2.v0.class
            androidx.lifecycle.c1 r3 = r1.c(r2)
            zd2.v0 r3 = (zd2.v0) r3
            r3.Y5(r10)
            androidx.lifecycle.c1 r10 = r1.c(r2)
            zd2.v0 r10 = (zd2.v0) r10
            com.tencent.mm.protocal.protobuf.FinderObject r10 = r10.f444180m
            r3 = 0
            if (r10 == 0) goto L41
            wq4.jp1 r10 = r10.getLiveInfo()
            goto L42
        L41:
            r10 = r3
        L42:
            r4 = 0
            if (r10 == 0) goto L62
            androidx.lifecycle.c1 r10 = r1.c(r2)
            zd2.v0 r10 = (zd2.v0) r10
            com.tencent.mm.protocal.protobuf.FinderObject r10 = r10.f444180m
            if (r10 == 0) goto L54
            wq4.jp1 r10 = r10.getLiveInfo()
            goto L55
        L54:
            r10 = r3
        L55:
            kotlin.jvm.internal.o.d(r10)
            long r5 = r10.getLong(r4)
            r7 = 0
            int r10 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r10 != 0) goto L7a
        L62:
            androidx.lifecycle.c1 r10 = r1.c(r2)
            zd2.v0 r10 = (zd2.v0) r10
            com.tencent.mm.protocal.protobuf.FinderObject r10 = r10.f444180m
            if (r10 != 0) goto L6d
            goto L7a
        L6d:
            java.lang.Class<zd2.x0> r5 = zd2.x0.class
            androidx.lifecycle.c1 r5 = r1.c(r5)
            zd2.x0 r5 = (zd2.x0) r5
            wq4.jp1 r5 = r5.f444317q
            r10.setLiveInfo(r5)
        L7a:
            com.tencent.mm.plugin.finder.live.plugin.za0 r10 = r1.f220698k
            if (r10 == 0) goto L82
            r5 = 3
            com.tencent.mm.plugin.finder.live.plugin.za0.N1(r10, r3, r4, r5, r3)
        L82:
            androidx.lifecycle.c1 r10 = r1.c(r2)
            zd2.v0 r10 = (zd2.v0) r10
            com.tencent.mm.protocal.protobuf.FinderObject r10 = r10.f444180m
            r5 = 1
            if (r10 == 0) goto L9d
            wq4.jp1 r10 = r10.getLiveInfo()
            if (r10 == 0) goto L9d
            r6 = 17
            int r10 = r10.getInteger(r6)
            if (r10 != r5) goto L9d
            r10 = r5
            goto L9e
        L9d:
            r10 = r4
        L9e:
            if (r10 == 0) goto Lb0
            td2.b r10 = r1.f389178c
            if (r10 == 0) goto Lcf
            androidx.lifecycle.c1 r1 = r1.c(r2)
            zd2.v0 r1 = (zd2.v0) r1
            java.lang.String r1 = r1.f444185n
            com.tencent.mm.plugin.finder.live.view.k0.fillBlurBg$default(r10, r1, r4, r0, r3)
            goto Lcf
        Lb0:
            androidx.lifecycle.c1 r10 = r1.c(r2)
            zd2.v0 r10 = (zd2.v0) r10
            int r10 = r10.W1
            r0 = 524288(0x80000, float:7.34684E-40)
            boolean r10 = ah0.v.y(r10, r0)
            if (r10 == 0) goto Lcf
            td2.b r10 = r1.f389178c
            if (r10 == 0) goto Lcf
            androidx.lifecycle.c1 r0 = r1.c(r2)
            zd2.v0 r0 = (zd2.v0) r0
            java.lang.String r0 = r0.f444185n
            r10.fillBlurBg(r0, r5)
        Lcf:
            oh5.f0 r10 = oh5.f0.f319900a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: ee2.j.invoke(java.lang.Object):java.lang.Object");
    }
}
