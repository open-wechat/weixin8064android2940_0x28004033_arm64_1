package cz;

/* loaded from: classes8.dex */
public final class c0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.protobuf.f f206915d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f0 f206916e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e f206917f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f206918g;

    public c0(com.tencent.mm.protobuf.f fVar, f0 f0Var, e eVar, int i16) {
        this.f206915d = fVar;
        this.f206916e = f0Var;
        this.f206917f = eVar;
        this.f206918g = i16;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0088  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            r12 = this;
            com.tencent.mm.protobuf.f r0 = r12.f206915d
            java.lang.String r1 = "null cannot be cast to non-null type com.tencent.wechat.aff.proto.EcsGetUserShopLabelResp"
            kotlin.jvm.internal.o.e(r0, r1)
            gf5.l5 r0 = (gf5.l5) r0
            java.util.LinkedList r1 = r0.f241861d
            int r7 = r1.size()
            boolean[] r1 = r0.f241865h
            r2 = 5
            boolean r1 = r1[r2]
            if (r1 == 0) goto L19
            gf5.f5 r1 = r0.f241864g
            goto L1e
        L19:
            gf5.f5 r1 = new gf5.f5
            r1.<init>()
        L1e:
            int r1 = r1.f239834d
            long r4 = (long) r1
            boolean r8 = r0.f241863f
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "EcsGetUserShopLabelResp nextKey: "
            r1.<init>(r2)
            boolean[] r2 = r0.f241865h
            r3 = 3
            boolean r2 = r2[r3]
            java.lang.String r6 = ""
            if (r2 == 0) goto L36
            java.lang.String r2 = r0.f241862e
            goto L37
        L36:
            r2 = r6
        L37:
            r1.append(r2)
            java.lang.String r2 = ", continueFlag: "
            r1.append(r2)
            r1.append(r8)
            java.lang.String r2 = ", timeInterval: "
            r1.append(r2)
            r1.append(r4)
            java.lang.String r2 = ", shopLabelInfos count: "
            r1.append(r2)
            r1.append(r7)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "EcsWeShopMgr"
            r9 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r2, r1, r9)
            cz.f0 r1 = r12.f206916e
            cz.e r10 = r12.f206917f
            r1.getClass()
            java.util.LinkedList r1 = r0.f241861d
            boolean[] r11 = r0.f241865h
            boolean r3 = r11[r3]
            if (r3 == 0) goto L6d
            java.lang.String r6 = r0.f241862e
        L6d:
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L88
            r0 = 1
            if (r6 == 0) goto L7f
            int r3 = r6.length()
            if (r3 != 0) goto L7d
            goto L7f
        L7d:
            r3 = 0
            goto L80
        L7f:
            r3 = r0
        L80:
            if (r3 == 0) goto L88
            java.lang.String r1 = "handleDBWithShopLabelResp, both shopLabelInfos and shopHistoryNextKey empty"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r1, r9)
            goto La2
        L88:
            cz.z r0 = new cz.z
            r0.<init>(r1, r6)
            boolean r0 = r10.b(r0)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "handleShopLabelResp success: "
            r1.<init>(r3)
            r1.append(r0)
            java.lang.String r1 = r1.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r2, r1, r9)
        La2:
            r6 = r0
            rd5.u0 r0 = rd5.t0.f344539d
            cz.b0 r1 = new cz.b0
            cz.f0 r3 = r12.f206916e
            int r9 = r12.f206918g
            r2 = r1
            r2.<init>(r3, r4, r6, r7, r8, r9)
            rd5.t0 r0 = (rd5.t0) r0
            r0.B(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: cz.c0.run():void");
    }
}
