package wk;

/* loaded from: classes9.dex */
public class w0 {

    /* renamed from: a */
    public static boolean f392699a;

    /* renamed from: b */
    public static boolean f392700b;

    static {
        a();
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a() {
        /*
            java.lang.Class<iw1.e0> r0 = iw1.e0.class
            bv4.m r0 = bv4.n0.c(r0)
            iw1.e0 r0 = (iw1.e0) r0
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L19
            iw1.d0 r3 = iw1.d0.clicfg_load_silkso_ignore_cpu
            oy1.e r0 = (oy1.e) r0
            int r0 = r0.sa(r3, r2)
            if (r0 != r2) goto L17
            goto L19
        L17:
            r0 = r1
            goto L1a
        L19:
            r0 = r2
        L1a:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r0)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.String r4 = "MicroMsg.SilkCodec"
            java.lang.String r5 = "load wechatvoicesilk, ignore cpu: %s"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r5, r3)
            int r3 = vn.r.a()
            java.lang.String r5 = android.os.Build.CPU_ABI
            java.lang.String r6 = android.os.Build.CPU_ABI2
            java.lang.Integer r7 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r7 = new java.lang.Object[]{r5, r6, r7}
            java.lang.String r8 = "abi: %s, abi2: %s, cpuFlag: %d"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r8, r7)
            java.lang.String r7 = "load library failed!"
            java.lang.Class<wk.i0> r8 = wk.i0.class
            java.lang.String r9 = "wechatvoicesilk"
            r10 = 0
            if (r0 == 0) goto L5c
            r8.getClassLoader()     // Catch: java.lang.UnsatisfiedLinkError -> L54
            eo.d0.n(r9)     // Catch: java.lang.UnsatisfiedLinkError -> L54
            wk.w0.f392699a = r2     // Catch: java.lang.UnsatisfiedLinkError -> L54
            wk.w0.f392700b = r2     // Catch: java.lang.UnsatisfiedLinkError -> L54
            goto Lb4
        L54:
            com.tencent.mm.sdk.platformtools.m2.e(r4, r7, r10)
            wk.w0.f392699a = r1
            wk.w0.f392700b = r1
            goto Lb4
        L5c:
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r5)
            java.lang.String r11 = "load library failed! silk don't support armv5!!!!"
            java.lang.String r12 = "voice SilkCodec"
            if (r0 != 0) goto L88
            java.lang.String r0 = "armeabi"
            boolean r5 = r5.contains(r0)
            if (r5 != 0) goto L88
            boolean r5 = com.tencent.mm.sdk.platformtools.x8.K0(r6)
            if (r5 != 0) goto L88
            boolean r0 = r6.contains(r0)
            if (r0 != 0) goto L88
            java.lang.String r0 = "don't contains armeabi"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r0, r10)
            com.tencent.mm.sdk.platformtools.m2.e(r12, r11, r10)
            wk.w0.f392699a = r1
            wk.w0.f392700b = r1
            goto Lb4
        L88:
            r0 = r3 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L97
            r8.getClassLoader()     // Catch: java.lang.UnsatisfiedLinkError -> Lad
            eo.d0.n(r9)     // Catch: java.lang.UnsatisfiedLinkError -> Lad
            wk.w0.f392699a = r2     // Catch: java.lang.UnsatisfiedLinkError -> Lad
            wk.w0.f392700b = r2     // Catch: java.lang.UnsatisfiedLinkError -> Lad
            goto Lb4
        L97:
            r0 = r3 & 512(0x200, float:7.17E-43)
            if (r0 == 0) goto La5
            java.lang.String r0 = "load library failed! silk don't support armv6!!!!"
            com.tencent.mm.sdk.platformtools.m2.e(r12, r0, r10)     // Catch: java.lang.UnsatisfiedLinkError -> Lad
            wk.w0.f392699a = r1     // Catch: java.lang.UnsatisfiedLinkError -> Lad
            wk.w0.f392700b = r1     // Catch: java.lang.UnsatisfiedLinkError -> Lad
            goto Lb4
        La5:
            com.tencent.mm.sdk.platformtools.m2.e(r12, r11, r10)     // Catch: java.lang.UnsatisfiedLinkError -> Lad
            wk.w0.f392699a = r1     // Catch: java.lang.UnsatisfiedLinkError -> Lad
            wk.w0.f392700b = r1     // Catch: java.lang.UnsatisfiedLinkError -> Lad
            goto Lb4
        Lad:
            com.tencent.mm.sdk.platformtools.m2.e(r4, r7, r10)
            wk.w0.f392699a = r1
            wk.w0.f392700b = r1
        Lb4:
            boolean r0 = wk.w0.f392699a
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            boolean r1 = wk.w0.f392700b
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r1}
            java.lang.String r1 = "finish load silk so, canUseSilkDecode: %b, canUseSilkEncode: %b"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: wk.w0.a():void");
    }
}
