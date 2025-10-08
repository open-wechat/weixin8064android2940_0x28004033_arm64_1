package s62;

/* loaded from: classes.dex */
public final class k0 extends r62.s {

    /* renamed from: c, reason: collision with root package name */
    public final String f352209c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f352209c = "LiveHotCommentAnimationMsgInterceptor";
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0042  */
    @Override // r62.s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d(java.util.LinkedList r4) {
        /*
            r3 = this;
            java.lang.String r0 = "msgList"
            kotlin.jvm.internal.o.g(r4, r0)
            java.lang.Object r4 = ph5.n0.i0(r4)
            wq4.xa1 r4 = (wq4.xa1) r4
            r0 = 0
            if (r4 == 0) goto L42
            r1 = 4
            com.tencent.mm.protobuf.g r2 = r4.getByteString(r1)
            if (r2 == 0) goto L17
            r2 = 1
            goto L18
        L17:
            r2 = 0
        L18:
            if (r2 == 0) goto L1b
            goto L1c
        L1b:
            r4 = r0
        L1c:
            if (r4 == 0) goto L42
            wq4.ec1 r2 = new wq4.ec1
            r2.<init>()
            com.tencent.mm.protobuf.g r4 = r4.getByteString(r1)
            if (r4 == 0) goto L2e
            byte[] r4 = r4.g()
            goto L2f
        L2e:
            r4 = r0
        L2f:
            if (r4 != 0) goto L32
            goto L42
        L32:
            r2.parseFrom(r4)     // Catch: java.lang.Exception -> L36
            goto L43
        L36:
            r4 = move-exception
            java.lang.String r1 = ""
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            java.lang.String r2 = "safeParser"
            com.tencent.mm.sdk.platformtools.m2.m(r2, r1, r4)
        L42:
            r2 = r0
        L43:
            if (r2 == 0) goto L6f
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r1 = "receive hot comment animation msg:"
            r4.<init>(r1)
            org.json.JSONObject r1 = ah0.b0.g(r2)
            r4.append(r1)
            java.lang.String r4 = r4.toString()
            java.lang.String r1 = r3.f352209c
            com.tencent.mm.sdk.platformtools.m2.j(r1, r4, r0)
            qb2.nc r4 = qb2.nc.f334681a
            com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore r4 = qb2.nc.F
            if (r4 == 0) goto L6f
            java.lang.Class<y62.b8> r0 = y62.b8.class
            com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController r4 = r4.controller(r0)
            y62.b8 r4 = (y62.b8) r4
            if (r4 == 0) goto L6f
            r4.N3(r2)
        L6f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: s62.k0.d(java.util.LinkedList):void");
    }

    @Override // r62.s
    public int[] g() {
        return new int[]{20083};
    }
}
