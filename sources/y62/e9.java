package y62;

/* loaded from: classes3.dex */
public final class e9 extends qb2.y8 {

    /* renamed from: b */
    public final /* synthetic */ l9 f430520b;

    /* renamed from: c */
    public final /* synthetic */ String f430521c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e9(l9 l9Var, String str, Class cls) {
        super(cls);
        this.f430520b = l9Var;
        this.f430521c = str;
    }

    @Override // qb2.y8
    public void a(int i16, String errMsg) {
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        com.tencent.mm.sdk.platformtools.m2.j("LiveAnchorDataPanelController", "checkPollingBannerData: onPollingFail, source=" + this.f430521c + " ret=" + i16 + ", errMsg=" + errMsg, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0027  */
    @Override // qb2.y8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(com.tencent.mm.protobuf.f r10) {
        /*
            r9 = this;
            wq4.x32 r10 = (wq4.x32) r10
            java.lang.String r0 = "result"
            kotlin.jvm.internal.o.g(r10, r0)
            r0 = 0
            com.tencent.mm.protobuf.f r1 = r10.getCustom(r0)
            com.tencent.mm.protocal.protobuf.FinderJumpInfo r1 = (com.tencent.mm.protocal.protobuf.FinderJumpInfo) r1
            r2 = 0
            if (r1 == 0) goto L27
            int r3 = r1.getBusiness_type()
            r4 = 79
            if (r3 != r4) goto L1b
            r3 = 1
            goto L1c
        L1b:
            r3 = r0
        L1c:
            if (r3 == 0) goto L1f
            goto L20
        L1f:
            r1 = r2
        L20:
            if (r1 == 0) goto L27
            wq4.yw3 r1 = r1.getLite_app_info()
            goto L28
        L27:
            r1 = r2
        L28:
            y62.l9 r3 = r9.f430520b
            r3.f431173n = r1
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r4 = "checkPollingBannerData: onPollingSuccess, source="
            r1.<init>(r4)
            java.lang.String r4 = r9.f430521c
            r1.append(r4)
            java.lang.String r4 = ", liteAppInfo="
            r1.append(r4)
            wq4.yw3 r3 = r3.f431173n
            r1.append(r3)
            java.lang.String r3 = ", business_type="
            r1.append(r3)
            com.tencent.mm.protobuf.f r3 = r10.getCustom(r0)
            com.tencent.mm.protocal.protobuf.FinderJumpInfo r3 = (com.tencent.mm.protocal.protobuf.FinderJumpInfo) r3
            if (r3 == 0) goto L58
            int r3 = r3.getBusiness_type()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            goto L59
        L58:
            r3 = r2
        L59:
            r1.append(r3)
            java.lang.String r3 = ", jumpId="
            r1.append(r3)
            com.tencent.mm.protobuf.f r10 = r10.getCustom(r0)
            com.tencent.mm.protocal.protobuf.FinderJumpInfo r10 = (com.tencent.mm.protocal.protobuf.FinderJumpInfo) r10
            if (r10 == 0) goto L6e
            java.lang.String r10 = r10.getJump_id()
            goto L6f
        L6e:
            r10 = r2
        L6f:
            r1.append(r10)
            java.lang.String r10 = r1.toString()
            java.lang.String r0 = "LiveAnchorDataPanelController"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r10, r2)
            y62.l9 r3 = r9.f430520b
            r4 = 0
            r5 = 0
            y62.d9 r6 = new y62.d9
            r6.<init>(r3, r2)
            r7 = 3
            r8 = 0
            ld2.u.p(r3, r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.e9.b(com.tencent.mm.protobuf.f):void");
    }
}
