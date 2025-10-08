package y62;

import java.util.Set;

/* loaded from: classes3.dex */
public final class gp implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ er f430753d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Set f430754e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ qb2.h f430755f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.sdk.platformtools.r4 f430756g;

    public gp(er erVar, Set set, qb2.h hVar, com.tencent.mm.sdk.platformtools.r4 r4Var) {
        this.f430753d = erVar;
        this.f430754e = set;
        this.f430755f = hVar;
        this.f430756g = r4Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0030  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            r32 = this;
            r0 = r32
            y62.er r1 = r0.f430753d
            java.lang.Class<zd2.v0> r2 = zd2.v0.class
            androidx.lifecycle.c1 r3 = r1.business(r2)
            zd2.v0 r3 = (zd2.v0) r3
            com.tencent.mm.protocal.protobuf.FinderObject r3 = r3.f444180m
            com.tencent.mm.sdk.platformtools.r4 r4 = r0.f430756g
            qb2.h r5 = r0.f430755f
            java.util.Set r6 = r0.f430754e
            r7 = 0
            if (r3 == 0) goto L30
            androidx.lifecycle.c1 r3 = r1.business(r2)
            zd2.v0 r3 = (zd2.v0) r3
            com.tencent.mm.protocal.protobuf.FinderObject r3 = r3.f444180m
            if (r3 == 0) goto L2d
            long r8 = r3.getId()
            r10 = 0
            int r3 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r3 != 0) goto L2d
            r3 = 1
            goto L2e
        L2d:
            r3 = r7
        L2e:
            if (r3 == 0) goto Lc2
        L30:
            java.lang.Class<zd2.x0> r3 = zd2.x0.class
            androidx.lifecycle.c1 r8 = r1.business(r3)
            zd2.x0 r8 = (zd2.x0) r8
            java.lang.String r8 = r8.f444321u
            boolean r8 = com.tencent.mm.sdk.platformtools.x8.K0(r8)
            if (r8 != 0) goto Lc2
            wq4.al2 r2 = new wq4.al2
            r2.<init>()
            qb2.nc r8 = qb2.nc.f334681a
            xd2.n r8 = qb2.nc.D
            if (r8 == 0) goto L52
            xd2.q r8 = r8.f422707c
            if (r8 == 0) goto L52
            int r8 = r8.f422755k
            goto L53
        L52:
            r8 = r7
        L53:
            r9 = 7
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            r2.set(r9, r8)
            xd2.n r8 = qb2.nc.D
            if (r8 == 0) goto L65
            xd2.q r8 = r8.f422707c
            if (r8 == 0) goto L65
            int r7 = r8.f422755k
        L65:
            r8 = 5
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r2.set(r8, r7)
            android.view.ViewGroup r7 = r1.f430556J
            if (r7 == 0) goto Ld9
            android.content.Context r7 = r7.getContext()
            if (r7 == 0) goto Ld9
            java.lang.Class<dz0.pa> r8 = dz0.pa.class
            bv4.m r8 = bv4.n0.c(r8)
            java.lang.String r9 = "getService(...)"
            kotlin.jvm.internal.o.f(r8, r9)
            r9 = r8
            dz0.pa r9 = (dz0.pa) r9
            r10 = r7
            com.tencent.mm.ui.MMActivity r10 = (com.tencent.mm.ui.MMActivity) r10
            androidx.lifecycle.c1 r7 = r1.business(r3)
            zd2.x0 r7 = (zd2.x0) r7
            long r11 = r7.f444313m
            androidx.lifecycle.c1 r3 = r1.business(r3)
            zd2.x0 r3 = (zd2.x0) r3
            java.lang.String r13 = r3.f444321u
            r14 = 0
            r15 = 2
            java.lang.String r16 = ""
            r17 = 1
            r18 = 0
            r19 = 0
            r20 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r27 = 0
            r28 = 0
            y62.fp r3 = new y62.fp
            r29 = r3
            r3.<init>(r1, r6, r5, r4)
            r30 = 114560(0x1bf80, float:1.60533E-40)
            r31 = 0
            r26 = r2
            dz0.pa.o5(r9, r10, r11, r13, r14, r15, r16, r17, r18, r19, r20, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31)
            goto Ld9
        Lc2:
            androidx.lifecycle.c1 r2 = r1.business(r2)
            zd2.v0 r2 = (zd2.v0) r2
            com.tencent.mm.protocal.protobuf.FinderObject r2 = r2.f444180m
            if (r2 == 0) goto Ld9
            java.lang.String r3 = y62.er.V
            r3 = 0
            java.lang.String r7 = "Finder.LivePromoteBannerController"
            java.lang.String r8 = "showtips after delay"
            com.tencent.mm.sdk.platformtools.m2.j(r7, r8, r3)
            y62.er.U3(r1, r6, r5, r4, r2)
        Ld9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.gp.run():void");
    }
}
