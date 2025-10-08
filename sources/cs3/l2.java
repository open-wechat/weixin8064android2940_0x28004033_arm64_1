package cs3;

import com.tencent.rtmp.TXLiveConstants;

/* loaded from: classes4.dex */
public final class l2 extends ot3.s {

    /* renamed from: e */
    public final /* synthetic */ di5.p f205797e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(di5.p pVar) {
        super(TXLiveConstants.PUSH_EVT_ROOM_IN_FAILED);
        this.f205797e = pVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0042  */
    @Override // ot3.s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(int r6, com.tencent.mm.modelbase.n1 r7) {
        /*
            r5 = this;
            java.lang.String r0 = "onResult"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ScanQRCode$request$1"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            java.lang.String r2 = ""
            di5.p r3 = r5.f205797e
            if (r6 != 0) goto L4b
            boolean r6 = r7 instanceof vx3.m
            if (r6 == 0) goto L4b
            r6 = 0
            com.tencent.mm.protobuf.f r7 = ot3.t.a(r7)     // Catch: java.lang.Throwable -> L1c
            boolean r4 = r7 instanceof wq4.oc3     // Catch: java.lang.Throwable -> L1c
            if (r4 == 0) goto L1c
            r6 = r7
        L1c:
            wq4.oc3 r6 = (wq4.oc3) r6
            if (r6 == 0) goto L42
            java.lang.String r7 = r6.f406444d
            r4 = 0
            if (r7 == 0) goto L2e
            int r7 = r7.length()
            if (r7 != 0) goto L2c
            goto L2e
        L2c:
            r7 = r4
            goto L2f
        L2e:
            r7 = 1
        L2f:
            if (r7 == 0) goto L32
            goto L42
        L32:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r4)
            java.lang.String r6 = r6.f406444d
            java.lang.String r2 = "url"
            kotlin.jvm.internal.o.f(r6, r2)
            r3.invoke(r7, r6)
            goto L53
        L42:
            r6 = -1
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r3.invoke(r6, r2)
            goto L53
        L4b:
            r6 = -2
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r3.invoke(r6, r2)
        L53:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: cs3.l2.b(int, com.tencent.mm.modelbase.n1):void");
    }
}
