package s62;

/* loaded from: classes3.dex */
public final class t0 extends r62.s {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0047 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0009 A[SYNTHETIC] */
    @Override // r62.s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d(java.util.LinkedList r7) {
        /*
            r6 = this;
            java.lang.String r0 = "msgList"
            kotlin.jvm.internal.o.g(r7, r0)
            java.util.Iterator r7 = r7.iterator()
        L9:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L96
            java.lang.Object r0 = r7.next()
            wq4.xa1 r0 = (wq4.xa1) r0
            r1 = 1
            int r2 = r0.getInteger(r1)
            r3 = 20068(0x4e64, float:2.8121E-41)
            if (r2 != r3) goto L9
            wq4.ie1 r2 = new wq4.ie1
            r2.<init>()
            r3 = 4
            com.tencent.mm.protobuf.g r0 = r0.getByteString(r3)
            r3 = 0
            if (r0 == 0) goto L30
            byte[] r0 = r0.g()
            goto L31
        L30:
            r0 = r3
        L31:
            if (r0 != 0) goto L34
            goto L44
        L34:
            r2.parseFrom(r0)     // Catch: java.lang.Exception -> L38
            goto L45
        L38:
            r0 = move-exception
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r2 = "safeParser"
            java.lang.String r4 = ""
            com.tencent.mm.sdk.platformtools.m2.m(r2, r4, r0)
        L44:
            r2 = r3
        L45:
            if (r2 == 0) goto L9
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r4 = "handleMultiStream object_id: "
            r0.<init>(r4)
            r4 = 0
            long r4 = r2.getLong(r4)
            r0.append(r4)
            java.lang.String r4 = " live_id: "
            r0.append(r4)
            long r4 = r2.getLong(r1)
            r0.append(r4)
            java.lang.String r1 = " deleteStreamId: "
            r0.append(r1)
            r1 = 2
            java.lang.String r1 = r2.getString(r1)
            r0.append(r1)
            java.lang.String r1 = " seq: "
            r0.append(r1)
            r1 = 3
            long r4 = r2.getLong(r1)
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "MicIntercomMsgInterceptor"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r3)
            java.lang.Class<zd2.x6> r0 = zd2.x6.class
            tb2.e r1 = r6.f342852a
            androidx.lifecycle.c1 r0 = r1.a(r0)
            zd2.x6 r0 = (zd2.x6) r0
            com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData r0 = r0.f444336m
            r0.postValue(r2)
            goto L9
        L96:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: s62.t0.d(java.util.LinkedList):void");
    }

    @Override // r62.s
    public int[] g() {
        return new int[]{20068};
    }
}
