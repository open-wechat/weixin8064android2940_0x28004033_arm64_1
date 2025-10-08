package com.tencent.mm.sdk.platformtools;

/* loaded from: classes9.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ t0 f182390d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(t0 t0Var) {
        super(0);
        this.f182390d = t0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x007e  */
    @Override // di5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke() {
        /*
            r12 = this;
            com.tencent.mm.sdk.platformtools.t0 r0 = r12.f182390d
            oh5.g r1 = r0.f182500d
            oh5.n r1 = (oh5.n) r1
            java.lang.Object r1 = r1.getValue()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r2 = "<unknown ssid>"
            boolean r1 = r1.equals(r2)
            java.lang.String r2 = "02:00:00:00:00:00"
            if (r1 == 0) goto L18
            goto Lcd
        L18:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "connectivity_compat_key_wifi_bssid"
            r1.<init>(r3)
            oh5.g r3 = r0.f182500d
            oh5.n r3 = (oh5.n) r3
            java.lang.Object r3 = r3.getValue()
            java.lang.String r3 = (java.lang.String) r3
            int r3 = r3.hashCode()
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            com.tencent.mm.sdk.platformtools.r4 r3 = r0.f182498b
            r4 = 0
            java.lang.String r5 = r3.t(r1, r4)
            r6 = 32
            java.lang.String r7 = "MicroMsg.ConnectivityCompat"
            if (r5 == 0) goto L7e
            com.tencent.mm.sdk.platformtools.l0 r8 = com.tencent.mm.sdk.platformtools.m0.f182325c
            com.tencent.mm.sdk.platformtools.m0 r5 = r8.a(r5)
            long r8 = r5.f182327b
            long r8 = com.tencent.mm.sdk.platformtools.x8.H1(r8)
            r10 = 86400(0x15180, double:4.26873E-319)
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            java.lang.String r5 = r5.f182326a
            if (r8 >= 0) goto L5e
            boolean r8 = r5.equals(r2)
            if (r8 != 0) goto L5e
            r8 = 1
            goto L5f
        L5e:
            r8 = 0
        L5f:
            if (r8 == 0) goto L7e
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "getBssid from cache:"
            r0.<init>(r1)
            r0.append(r5)
            r0.append(r6)
            com.tencent.mm.sdk.platformtools.c4 r1 = new com.tencent.mm.sdk.platformtools.c4
            r1.<init>()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r7, r0, r4)
            goto Lcc
        L7e:
            android.net.wifi.WifiInfo r5 = r0.f182497a
            if (r5 == 0) goto L87
            java.lang.String r5 = r5.getBSSID()
            goto L88
        L87:
            r5 = r4
        L88:
            if (r5 != 0) goto L8b
            r5 = r2
        L8b:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "getBssid:"
            r8.<init>(r9)
            r8.append(r5)
            r8.append(r6)
            boolean r6 = com.tencent.mm.sdk.platformtools.x8.f182599a
            com.tencent.mm.sdk.platformtools.c4 r6 = new com.tencent.mm.sdk.platformtools.c4
            r6.<init>()
            r8.append(r6)
            java.lang.String r6 = r8.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r7, r6, r4)
            boolean r2 = r5.equals(r2)
            if (r2 != 0) goto Lcc
            com.tencent.mm.sdk.platformtools.t0.f182496g = r0
            long r6 = com.tencent.mm.sdk.platformtools.x8.i1()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r5)
            r2 = 44
            r0.append(r2)
            r0.append(r6)
            java.lang.String r0 = r0.toString()
            r3.A(r1, r0)
        Lcc:
            r2 = r5
        Lcd:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.sdk.platformtools.o0.invoke():java.lang.Object");
    }
}
