package s62;

/* loaded from: classes3.dex */
public final class s0 extends r62.s {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0077 A[Catch: Exception -> 0x00d0, TryCatch #0 {Exception -> 0x00d0, blocks: (B:19:0x004d, B:26:0x006b, B:28:0x0077, B:30:0x007d, B:32:0x0087, B:34:0x008d, B:36:0x0097, B:38:0x00a0, B:40:0x00ac, B:42:0x00b2, B:44:0x00bc, B:45:0x00c0, B:47:0x00c6, B:25:0x0063, B:22:0x005e), top: B:52:0x004d, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0087 A[Catch: Exception -> 0x00d0, TryCatch #0 {Exception -> 0x00d0, blocks: (B:19:0x004d, B:26:0x006b, B:28:0x0077, B:30:0x007d, B:32:0x0087, B:34:0x008d, B:36:0x0097, B:38:0x00a0, B:40:0x00ac, B:42:0x00b2, B:44:0x00bc, B:45:0x00c0, B:47:0x00c6, B:25:0x0063, B:22:0x005e), top: B:52:0x004d, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0097 A[Catch: Exception -> 0x00d0, TryCatch #0 {Exception -> 0x00d0, blocks: (B:19:0x004d, B:26:0x006b, B:28:0x0077, B:30:0x007d, B:32:0x0087, B:34:0x008d, B:36:0x0097, B:38:0x00a0, B:40:0x00ac, B:42:0x00b2, B:44:0x00bc, B:45:0x00c0, B:47:0x00c6, B:25:0x0063, B:22:0x005e), top: B:52:0x004d, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ac A[Catch: Exception -> 0x00d0, TryCatch #0 {Exception -> 0x00d0, blocks: (B:19:0x004d, B:26:0x006b, B:28:0x0077, B:30:0x007d, B:32:0x0087, B:34:0x008d, B:36:0x0097, B:38:0x00a0, B:40:0x00ac, B:42:0x00b2, B:44:0x00bc, B:45:0x00c0, B:47:0x00c6, B:25:0x0063, B:22:0x005e), top: B:52:0x004d, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00bc A[Catch: Exception -> 0x00d0, TryCatch #0 {Exception -> 0x00d0, blocks: (B:19:0x004d, B:26:0x006b, B:28:0x0077, B:30:0x007d, B:32:0x0087, B:34:0x008d, B:36:0x0097, B:38:0x00a0, B:40:0x00ac, B:42:0x00b2, B:44:0x00bc, B:45:0x00c0, B:47:0x00c6, B:25:0x0063, B:22:0x005e), top: B:52:0x004d, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00c6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x000f A[SYNTHETIC] */
    @Override // r62.s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d(java.util.LinkedList r11) {
        /*
            r10 = this;
            java.lang.Class<zd2.v0> r0 = zd2.v0.class
            tb2.e r1 = r10.f342852a
            java.lang.String r2 = "LiveMsgGameSysNotifyInterceptor"
            java.lang.String r3 = "msgList"
            kotlin.jvm.internal.o.g(r11, r3)
            java.util.Iterator r11 = r11.iterator()
        Lf:
            boolean r3 = r11.hasNext()
            if (r3 == 0) goto Ld8
            java.lang.Object r3 = r11.next()
            wq4.xa1 r3 = (wq4.xa1) r3
            wq4.jc1 r4 = new wq4.jc1
            r4.<init>()
            r5 = 4
            com.tencent.mm.protobuf.g r3 = r3.getByteString(r5)
            r5 = 0
            if (r3 == 0) goto L2d
            byte[] r3 = r3.g()
            goto L2e
        L2d:
            r3 = r5
        L2e:
            java.lang.String r6 = "safeParser"
            java.lang.String r7 = ""
            if (r3 != 0) goto L36
        L34:
            r4 = r5
            goto L43
        L36:
            r4.parseFrom(r3)     // Catch: java.lang.Exception -> L3a
            goto L43
        L3a:
            r3 = move-exception
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            com.tencent.mm.sdk.platformtools.m2.m(r6, r7, r3)
            goto L34
        L43:
            if (r4 == 0) goto Lf
            r3 = 0
            int r8 = r4.getInteger(r3)
            r9 = 1
            if (r8 == r9) goto Lf
            wq4.ua r8 = new wq4.ua     // Catch: java.lang.Exception -> Ld0
            r8.<init>()     // Catch: java.lang.Exception -> Ld0
            java.lang.String r4 = r4.getString(r9)     // Catch: java.lang.Exception -> Ld0
            byte[] r4 = android.util.Base64.decode(r4, r3)     // Catch: java.lang.Exception -> Ld0
            if (r4 != 0) goto L5e
        L5c:
            r8 = r5
            goto L6b
        L5e:
            r8.parseFrom(r4)     // Catch: java.lang.Exception -> L62
            goto L6b
        L62:
            r4 = move-exception
            java.lang.Object[] r4 = new java.lang.Object[]{r4}     // Catch: java.lang.Exception -> Ld0
            com.tencent.mm.sdk.platformtools.m2.m(r6, r7, r4)     // Catch: java.lang.Exception -> Ld0
            goto L5c
        L6b:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Ld0
            r4.<init>()     // Catch: java.lang.Exception -> Ld0
            java.lang.String r6 = "3dInfo, uid: "
            r4.append(r6)     // Catch: java.lang.Exception -> Ld0
            if (r8 == 0) goto L7c
            java.lang.String r6 = r8.getString(r3)     // Catch: java.lang.Exception -> Ld0
            goto L7d
        L7c:
            r6 = r5
        L7d:
            r4.append(r6)     // Catch: java.lang.Exception -> Ld0
            java.lang.String r6 = ", content: "
            r4.append(r6)     // Catch: java.lang.Exception -> Ld0
            if (r8 == 0) goto L8c
            java.lang.String r6 = r8.getString(r9)     // Catch: java.lang.Exception -> Ld0
            goto L8d
        L8c:
            r6 = r5
        L8d:
            r4.append(r6)     // Catch: java.lang.Exception -> Ld0
            java.lang.String r6 = ", jumpInfo: "
            r4.append(r6)     // Catch: java.lang.Exception -> Ld0
            if (r8 == 0) goto L9f
            r6 = 2
            com.tencent.mm.protobuf.f r6 = r8.getCustom(r6)     // Catch: java.lang.Exception -> Ld0
            com.tencent.mm.protocal.protobuf.FinderJumpInfo r6 = (com.tencent.mm.protocal.protobuf.FinderJumpInfo) r6     // Catch: java.lang.Exception -> Ld0
            goto La0
        L9f:
            r6 = r5
        La0:
            r4.append(r6)     // Catch: java.lang.Exception -> Ld0
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Exception -> Ld0
            com.tencent.mm.sdk.platformtools.m2.j(r2, r4, r5)     // Catch: java.lang.Exception -> Ld0
            if (r8 == 0) goto Lb1
            java.lang.String r4 = r8.getString(r3)     // Catch: java.lang.Exception -> Ld0
            goto Lb2
        Lb1:
            r4 = r5
        Lb2:
            androidx.lifecycle.c1 r6 = r1.a(r0)     // Catch: java.lang.Exception -> Ld0
            zd2.v0 r6 = (zd2.v0) r6     // Catch: java.lang.Exception -> Ld0
            wq4.ua r6 = r6.Q2     // Catch: java.lang.Exception -> Ld0
            if (r6 == 0) goto Lc0
            java.lang.String r5 = r6.getString(r3)     // Catch: java.lang.Exception -> Ld0
        Lc0:
            boolean r4 = kotlin.jvm.internal.o.b(r4, r5)     // Catch: java.lang.Exception -> Ld0
            if (r4 != 0) goto Lf
            androidx.lifecycle.c1 r4 = r1.a(r0)     // Catch: java.lang.Exception -> Ld0
            zd2.v0 r4 = (zd2.v0) r4     // Catch: java.lang.Exception -> Ld0
            r4.Q2 = r8     // Catch: java.lang.Exception -> Ld0
            goto Lf
        Ld0:
            r4 = move-exception
            java.lang.Object[] r3 = new java.lang.Object[r3]
            com.tencent.mm.sdk.platformtools.m2.n(r2, r4, r7, r3)
            goto Lf
        Ld8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: s62.s0.d(java.util.LinkedList):void");
    }

    @Override // r62.s
    public int[] g() {
        return new int[]{20052};
    }
}
