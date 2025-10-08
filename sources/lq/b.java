package lq;

/* loaded from: classes9.dex */
public final class b extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final b f299199d = new b();

    public b() {
        super(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0076 A[Catch: Exception -> 0x00c0, TryCatch #0 {Exception -> 0x00c0, blocks: (B:11:0x003d, B:22:0x0066, B:24:0x006c, B:29:0x0076, B:30:0x007e, B:32:0x008b, B:34:0x0091, B:36:0x0097, B:38:0x009e, B:40:0x00a4, B:42:0x00ad, B:44:0x00b3, B:45:0x00b7, B:14:0x0050, B:17:0x005a), top: B:51:0x003d }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007e A[Catch: Exception -> 0x00c0, TryCatch #0 {Exception -> 0x00c0, blocks: (B:11:0x003d, B:22:0x0066, B:24:0x006c, B:29:0x0076, B:30:0x007e, B:32:0x008b, B:34:0x0091, B:36:0x0097, B:38:0x009e, B:40:0x00a4, B:42:0x00ad, B:44:0x00b3, B:45:0x00b7, B:14:0x0050, B:17:0x005a), top: B:51:0x003d }] */
    @Override // di5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke() {
        /*
            r19 = this;
            oh5.g r0 = lq.c.f299200a
            java.lang.String r0 = "dismiss_after_clicked"
            java.lang.String r1 = "max_show_count"
            java.lang.String r2 = "max_show_duration_ms"
            java.lang.String r3 = "show_interval_ms"
            java.lang.Class<iw1.e0> r4 = iw1.e0.class
            bv4.m r4 = bv4.n0.c(r4)
            iw1.e0 r4 = (iw1.e0) r4
            iw1.c0 r5 = iw1.c0.clicfg_custom_emoji_wetype_ad
            oy1.e r4 = (oy1.e) r4
            java.lang.String r6 = "{}"
            r7 = 1
            java.lang.String r4 = r4.Fa(r5, r6, r7)
            java.lang.String r5 = "getExpt(...)"
            kotlin.jvm.internal.o.f(r4, r5)
            int r5 = r4.length()
            r8 = 0
            if (r5 != 0) goto L2f
            r5 = r7
            goto L30
        L2f:
            r5 = r8
        L30:
            java.lang.String r9 = "MicroMsg.CustomEmojiWetypeHelper"
            r10 = 0
            if (r5 != 0) goto Ld7
            boolean r5 = kotlin.jvm.internal.o.b(r4, r6)
            if (r5 == 0) goto L3d
            goto Ld7
        L3d:
            lf0.g r5 = new lf0.g     // Catch: java.lang.Exception -> Lc0
            r5.<init>(r4)     // Catch: java.lang.Exception -> Lc0
            java.lang.String r4 = "text"
            lf0.g r4 = r5.a(r4)     // Catch: java.lang.Exception -> Lc0
            boolean r6 = com.tencent.mm.sdk.platformtools.k2.l()     // Catch: java.lang.Exception -> Lc0
            if (r6 == 0) goto L50
            goto L63
        L50:
            boolean r6 = com.tencent.mm.sdk.platformtools.k2.m()     // Catch: java.lang.Exception -> Lc0
            if (r6 == 0) goto L5a
            java.lang.String r6 = "traditional_chinese"
            goto L66
        L5a:
            boolean r6 = com.tencent.mm.sdk.platformtools.k2.j()     // Catch: java.lang.Exception -> Lc0
            if (r6 != 0) goto L63
            java.lang.String r6 = "english"
            goto L66
        L63:
            java.lang.String r6 = "simplified_chinese"
        L66:
            java.lang.String r12 = r4.getString(r6)     // Catch: java.lang.Exception -> Lc0
            if (r12 == 0) goto L74
            int r4 = r12.length()     // Catch: java.lang.Exception -> Lc0
            if (r4 != 0) goto L73
            goto L74
        L73:
            r7 = r8
        L74:
            if (r7 == 0) goto L7e
            java.lang.String r0 = "null or empty text"
            com.tencent.mm.sdk.platformtools.m2.j(r9, r0, r10)     // Catch: java.lang.Exception -> Lc0
            goto Le0
        L7e:
            lq.a r4 = new lq.a     // Catch: java.lang.Exception -> Lc0
            kotlin.jvm.internal.o.d(r12)     // Catch: java.lang.Exception -> Lc0
            boolean r6 = r5.has(r3)     // Catch: java.lang.Exception -> Lc0
            r13 = 0
            if (r6 == 0) goto L90
            long r6 = r5.getLong(r3)     // Catch: java.lang.Exception -> Lc0
            goto L91
        L90:
            r6 = r13
        L91:
            boolean r3 = r5.has(r2)     // Catch: java.lang.Exception -> Lc0
            if (r3 == 0) goto L9d
            long r2 = r5.getLong(r2)     // Catch: java.lang.Exception -> Lc0
            r15 = r2
            goto L9e
        L9d:
            r15 = r13
        L9e:
            boolean r2 = r5.has(r1)     // Catch: java.lang.Exception -> Lc0
            if (r2 == 0) goto Lab
            int r1 = r5.getInt(r1)     // Catch: java.lang.Exception -> Lc0
            r17 = r1
            goto Lad
        Lab:
            r17 = r8
        Lad:
            boolean r1 = r5.has(r0)     // Catch: java.lang.Exception -> Lc0
            if (r1 == 0) goto Lb7
            boolean r8 = r5.getBoolean(r0)     // Catch: java.lang.Exception -> Lc0
        Lb7:
            r18 = r8
            r11 = r4
            r13 = r6
            r11.<init>(r12, r13, r15, r17, r18)     // Catch: java.lang.Exception -> Lc0
            r10 = r4
            goto Le0
        Lc0:
            r0 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "getConfig, fail, reason:"
            r1.<init>(r2)
            java.lang.String r0 = r0.getMessage()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r9, r0, r10)
            goto Le0
        Ld7:
            java.lang.String r0 = "invalid json: "
            java.lang.String r0 = r0.concat(r4)
            com.tencent.mm.sdk.platformtools.m2.j(r9, r0, r10)
        Le0:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: lq.b.invoke():java.lang.Object");
    }
}
