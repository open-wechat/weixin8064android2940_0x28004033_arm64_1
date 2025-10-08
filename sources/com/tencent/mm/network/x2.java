package com.tencent.mm.network;

import android.os.RemoteCallbackList;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public final class x2 extends g0 {

    /* renamed from: e, reason: collision with root package name */
    public int f68040e = 4;

    /* renamed from: f, reason: collision with root package name */
    public int f68041f = 0;

    /* renamed from: g, reason: collision with root package name */
    public final RemoteCallbackList f68042g = new RemoteCallbackList();

    /* renamed from: h, reason: collision with root package name */
    public final e4 f68043h = new e4(new w2(this), false);

    @Override // com.tencent.mm.network.h0
    public boolean G4(s0 s0Var) {
        try {
            this.f68042g.register(s0Var);
            return true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetworkEvent", "addListener %s", e16);
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetworkEvent", "exception:%s", c4.c(e16));
            return true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(int r7) {
        /*
            r6 = this;
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r1 = "MicroMsg.NetworkEvent"
            java.lang.String r2 = "networkChange : %d"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r0)
            int r0 = r6.f68040e
            r1 = 4
            r2 = 0
            if (r7 != r0) goto L16
            goto L49
        L16:
            r3 = 3
            r4 = 2
            r5 = 1
            if (r3 != r7) goto L22
            if (r0 == r4) goto L1e
            goto L49
        L1e:
            r6.f68040e = r7
        L20:
            r2 = r5
            goto L49
        L22:
            if (r4 != r7) goto L33
            if (r0 == 0) goto L49
            if (r0 != r5) goto L29
            goto L49
        L29:
            int r0 = r6.f68041f
            int r0 = r0 + r5
            r6.f68041f = r0
            if (r0 < r5) goto L46
            r6.f68040e = r4
            goto L20
        L33:
            if (r1 != r7) goto L3a
            r6.f68041f = r2
            r6.f68040e = r1
            goto L20
        L3a:
            int r0 = android.os.Build.VERSION.SDK_INT
            r3 = 26
            if (r0 < r3) goto L46
            r0 = -1
            if (r7 != r0) goto L46
            r6.f68040e = r2
            goto L20
        L46:
            r6.f68040e = r7
            goto L20
        L49:
            if (r2 != 0) goto L4c
            return
        L4c:
            int r7 = r6.f68040e
            if (r7 == 0) goto L56
            if (r7 == r1) goto L56
            r0 = 6
            if (r7 == r0) goto L56
            return
        L56:
            com.tencent.mm.sdk.platformtools.e4 r7 = r6.f68043h
            r0 = 1000(0x3e8, double:4.94E-321)
            r7.c(r0, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.network.x2.c(int):void");
    }

    @Override // com.tencent.mm.network.h0
    public int sg() {
        int i16 = 0 > x8.H1(0L) ? 5 : this.f68040e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetworkEvent", "getNowStatus = %d", Integer.valueOf(i16));
        return i16;
    }
}
