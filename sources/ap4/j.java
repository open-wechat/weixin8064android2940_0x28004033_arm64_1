package ap4;

import wq4.gt4;

/* loaded from: classes7.dex */
public class j {

    /* renamed from: a */
    public int f8659a;

    /* renamed from: b */
    public int f8660b;

    /* renamed from: c */
    public String f8661c;

    /* renamed from: d */
    public gt4 f8662d = null;

    /* renamed from: e */
    public h f8663e = null;

    /* renamed from: f */
    public boolean f8664f = false;

    /* renamed from: g */
    public int f8665g = 3;

    /* renamed from: h */
    public mp4.c f8666h = null;

    /* renamed from: i */
    public m f8667i;

    /* JADX WARN: Removed duplicated region for block: B:82:0x0095 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a() {
        /*
            r15 = this;
            java.lang.String r0 = "close VFSFileInputStream fail"
            java.lang.String r1 = "MicroMsg.CgiSectionUploadTask"
            java.lang.String r2 = "parseGlobalConfig: "
            boolean r3 = r15.f8664f
            if (r3 == 0) goto Lb
            return
        Lb:
            r3 = 1
            r15.f8664f = r3
            r3 = 0
            r4 = 0
            com.tencent.mm.vfs.r6 r5 = new com.tencent.mm.vfs.r6     // Catch: java.lang.Throwable -> L6e java.lang.Exception -> L71
            ap4.h r6 = r15.f8663e     // Catch: java.lang.Throwable -> L6e java.lang.Exception -> L71
            java.lang.String r6 = r6.f8652a     // Catch: java.lang.Throwable -> L6e java.lang.Exception -> L71
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L6e java.lang.Exception -> L71
            com.tencent.mm.vfs.u6 r6 = new com.tencent.mm.vfs.u6     // Catch: java.lang.Throwable -> L6e java.lang.Exception -> L71
            r6.<init>(r5)     // Catch: java.lang.Throwable -> L6e java.lang.Exception -> L71
            ap4.h r5 = r15.f8663e     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            int r7 = r5.f8655d     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            byte[] r12 = new byte[r7]     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            int r5 = r5.f8654c     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            long r7 = (long) r5     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            r6.skip(r7)     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            ap4.h r5 = r15.f8663e     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            int r5 = r5.f8655d     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            int r5 = r6.read(r12, r3, r5)     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            r7 = -1
            if (r7 != r5) goto L46
            java.lang.String r5 = "has no more to read"
            com.tencent.mm.sdk.platformtools.m2.e(r1, r5, r4)     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            r6.close()     // Catch: java.io.IOException -> L3e
            goto L41
        L3e:
            com.tencent.mm.sdk.platformtools.m2.e(r1, r0, r4)
        L41:
            return
        L42:
            r2 = move-exception
            goto L93
        L44:
            r5 = move-exception
            goto L73
        L46:
            mp4.c r5 = new mp4.c     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            java.lang.String r9 = r15.f8661c     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            wq4.gt4 r10 = r15.f8662d     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            ap4.h r7 = r15.f8663e     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            int r11 = r7.f8653b     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            ap4.i r13 = new ap4.i     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            r13.<init>(r15, r15)     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            int r14 = r7.f8656e     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            r8 = r5
            r8.<init>(r9, r10, r11, r12, r13, r14)     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            r15.f8666h = r5     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            com.tencent.mm.modelbase.s1 r5 = rg0.j1.d()     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            mp4.c r7 = r15.f8666h     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            r5.g(r7)     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
        L66:
            r6.close()     // Catch: java.io.IOException -> L6a
            goto L92
        L6a:
            com.tencent.mm.sdk.platformtools.m2.e(r1, r0, r4)
            goto L92
        L6e:
            r2 = move-exception
            r6 = r4
            goto L93
        L71:
            r5 = move-exception
            r6 = r4
        L73:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L42
            r7.<init>(r2)     // Catch: java.lang.Throwable -> L42
            java.lang.String r2 = r5.getMessage()     // Catch: java.lang.Throwable -> L42
            r7.append(r2)     // Catch: java.lang.Throwable -> L42
            java.lang.String r2 = r7.toString()     // Catch: java.lang.Throwable -> L42
            com.tencent.mm.sdk.platformtools.m2.e(r1, r2, r4)     // Catch: java.lang.Throwable -> L42
            ap4.m r2 = r15.f8667i     // Catch: java.lang.Throwable -> L42
            ap4.a r2 = (ap4.a) r2     // Catch: java.lang.Throwable -> L42
            r5 = -9999(0xffffffffffffd8f1, float:NaN)
            r2.a(r15, r3, r5)     // Catch: java.lang.Throwable -> L42
            if (r6 == 0) goto L92
            goto L66
        L92:
            return
        L93:
            if (r6 == 0) goto L9c
            r6.close()     // Catch: java.io.IOException -> L99
            goto L9c
        L99:
            com.tencent.mm.sdk.platformtools.m2.e(r1, r0, r4)
        L9c:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ap4.j.a():void");
    }
}
