package tk4;

/* loaded from: classes8.dex */
public class g implements kf.d {

    /* renamed from: a, reason: collision with root package name */
    public kf.c f365243a;

    /* JADX WARN: Removed duplicated region for block: B:9:0x0024 A[PHI: r2
  0x0024: PHI (r2v3 java.lang.String) = (r2v1 java.lang.String), (r2v1 java.lang.String), (r2v2 java.lang.String), (r2v2 java.lang.String) binds: [B:8:0x0022, B:11:0x0028, B:19:0x0042, B:16:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(int r5, int r6) {
        /*
            r4 = this;
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r6)
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r1}
            java.lang.String r1 = "MicroMsg.AppBrand.SameLayer.AppBrandVideoErrorHandler"
            java.lang.String r2 = "onVideoError(%d, %d)"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r0)
            kf.c r0 = r4.f365243a
            if (r0 == 0) goto L49
            r1 = -1024(0xfffffffffffffc00, float:NaN)
            if (r5 != r1) goto L1e
            java.lang.String r1 = "VIDEO_ERROR"
            goto L46
        L1e:
            r1 = -1010(0xfffffffffffffc0e, float:NaN)
            java.lang.String r2 = "MEDIA_ERR_SRC_NOT_SUPPORTED"
            if (r5 != r1) goto L26
        L24:
            r1 = r2
            goto L46
        L26:
            r1 = -1007(0xfffffffffffffc11, float:NaN)
            if (r5 != r1) goto L2b
            goto L24
        L2b:
            r1 = -1004(0xfffffffffffffc14, float:NaN)
            java.lang.String r2 = "MEDIA_ERR_NETWORK"
            java.lang.String r3 = "MEDIA_ERR_DECODE"
            if (r5 != r1) goto L3c
            android.content.Context r1 = com.tencent.mm.sdk.platformtools.a3.f181960a
            boolean r1 = com.tencent.mm.sdk.platformtools.w4.s(r1)
            if (r1 != 0) goto L45
            goto L24
        L3c:
            android.content.Context r1 = com.tencent.mm.sdk.platformtools.a3.f181960a
            boolean r1 = com.tencent.mm.sdk.platformtools.w4.s(r1)
            if (r1 != 0) goto L45
            goto L24
        L45:
            r1 = r3
        L46:
            r0.a(r1, r5, r6)
        L49:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tk4.g.a(int, int):void");
    }

    public void b(kf.c cVar) {
        this.f365243a = cVar;
    }
}
