package im2;

import java.io.ByteArrayOutputStream;

/* loaded from: classes9.dex */
public final class c implements dm.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f270945d;

    public c(d dVar) {
        this.f270945d = dVar;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0059  */
    @Override // dm.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int N5(java.lang.String r10, int r11, dm.f r12, dm.g r13, boolean r14) {
        /*
            r9 = this;
            im2.d r14 = r9.f270945d
            java.lang.String r0 = r14.f270950d
            r1 = 3
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r2 = 0
            r1[r2] = r10
            r3 = 1
            java.lang.Integer r4 = java.lang.Integer.valueOf(r11)
            r1[r3] = r4
            if (r13 == 0) goto L19
            java.lang.String r3 = r13.toString()
            if (r3 != 0) goto L1c
        L19:
            java.lang.String r3 = "null"
        L1c:
            r4 = 2
            r1[r4] = r3
            java.lang.String r3 = "on cdn callback mediaId = %s, startRet = %d, sceneResult %s"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r3, r1)
            r0 = 0
            if (r11 == 0) goto L47
            java.lang.String r12 = r14.f270950d
            java.lang.Integer r13 = java.lang.Integer.valueOf(r11)
            java.lang.Object[] r10 = new java.lang.Object[]{r13, r10}
            java.lang.String r13 = "start failed : %d, media id is :%s"
            com.tencent.mm.sdk.platformtools.m2.e(r12, r13, r10)
            r10 = -21005(0xffffffffffffadf3, float:NaN)
            if (r11 == r10) goto L46
            di5.q r10 = r14.f270949c
            java.lang.Boolean r11 = java.lang.Boolean.FALSE
            java.lang.String r12 = "startRet"
            r10.invoke(r11, r12, r0)
        L46:
            return r2
        L47:
            r3 = 0
            if (r12 == 0) goto L59
            long r5 = r12.field_toltalLength
            int r11 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r11 <= 0) goto L59
            long r11 = r12.field_finishedLength
            r1 = 100
            long r7 = (long) r1
            long r11 = r11 * r7
            long r11 = r11 / r5
            goto L5a
        L59:
            r11 = r3
        L5a:
            int r1 = (r11 > r3 ? 1 : (r11 == r3 ? 0 : -1))
            if (r1 >= 0) goto L60
            r11 = r3
            goto L67
        L60:
            r5 = 100
            int r1 = (r11 > r5 ? 1 : (r11 == r5 ? 0 : -1))
            if (r1 <= 0) goto L67
            r11 = r5
        L67:
            int r1 = (r11 > r3 ? 1 : (r11 == r3 ? 0 : -1))
            if (r1 == 0) goto L82
            long r3 = r14.f270951e
            long r3 = r11 - r3
            int r1 = r14.f270952f
            long r5 = (long) r1
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 < 0) goto L82
            r14.f270951e = r11
            di5.l r1 = r14.f270948b
            int r11 = (int) r11
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            r1.invoke(r11)
        L82:
            boolean r10 = com.tencent.mm.sdk.platformtools.x8.K0(r10)
            if (r10 != 0) goto Lb9
            if (r13 == 0) goto Lb9
            java.lang.String r10 = r14.f270950d
            int r11 = r13.field_retCode
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            java.lang.String r12 = r13.field_fileId
            java.lang.String r1 = r13.field_fileUrl
            java.lang.Object[] r11 = new java.lang.Object[]{r11, r12, r1}
            java.lang.String r12 = "retCode %d, fileId %s, url %s"
            com.tencent.mm.sdk.platformtools.m2.j(r10, r12, r11)
            int r10 = r13.field_retCode
            if (r10 == 0) goto Laf
            di5.q r10 = r14.f270949c
            java.lang.Boolean r11 = java.lang.Boolean.FALSE
            java.lang.String r12 = "uploadRet"
            r10.invoke(r11, r12, r0)
            return r2
        Laf:
            di5.q r10 = r14.f270949c
            java.lang.Boolean r11 = java.lang.Boolean.TRUE
            java.lang.String r12 = "success"
            r10.invoke(r11, r12, r13)
        Lb9:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: im2.c.N5(java.lang.String, int, dm.f, dm.g, boolean):int");
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return null;
    }
}
