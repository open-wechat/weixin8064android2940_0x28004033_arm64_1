package y62;

/* loaded from: classes3.dex */
public final class p7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f431463d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r7 f431464e;

    public p7(boolean z16, r7 r7Var) {
        this.f431463d = z16;
        this.f431464e = r7Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0066  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            r9 = this;
            y62.r7 r0 = r9.f431464e
            java.lang.String r1 = "[saveRecordCache] cache = "
            r2 = 0
            boolean r3 = r9.f431463d     // Catch: java.lang.Throwable -> L25
            r4 = 0
            if (r3 == 0) goto L28
            int r3 = nt0.kc.e()     // Catch: java.lang.Throwable -> L25
            com.tencent.mm.sdk.platformtools.r4 r5 = r0.O3()     // Catch: java.lang.Throwable -> L25
            java.lang.String r6 = r0.f431606r     // Catch: java.lang.Throwable -> L25
            int r5 = r5.getInt(r6, r4)     // Catch: java.lang.Throwable -> L25
            int r3 = r3 - r5
            int r5 = r0.f431607s     // Catch: java.lang.Throwable -> L25
            if (r3 >= r5) goto L28
            java.lang.String r1 = r0.f431601m     // Catch: java.lang.Throwable -> L25
            java.lang.String r3 = "[saveRecordCache] to frequently\uff0c return"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r3, r2)     // Catch: java.lang.Throwable -> L25
            return
        L25:
            r1 = move-exception
            goto Lbe
        L28:
            wq4.d14 r3 = r0.f431608t     // Catch: java.lang.Throwable -> L25
            r5 = 1
            if (r3 != 0) goto L6a
            com.tencent.mm.sdk.platformtools.r4 r3 = r0.O3()     // Catch: java.lang.Throwable -> L25
            java.lang.String r6 = "access$getMmkv(...)"
            kotlin.jvm.internal.o.f(r3, r6)     // Catch: java.lang.Throwable -> L25
            java.lang.String r6 = r0.f431605q     // Catch: java.lang.Throwable -> L25
            boolean r7 = r3.f(r6)     // Catch: java.lang.Throwable -> L25
            if (r7 == 0) goto L66
            byte[] r3 = r3.j(r6)     // Catch: java.lang.Throwable -> L25
            if (r3 == 0) goto L66
            int r6 = r3.length     // Catch: java.lang.Throwable -> L25
            if (r6 != 0) goto L49
            r6 = r5
            goto L4a
        L49:
            r6 = r4
        L4a:
            r6 = r6 ^ r5
            if (r6 == 0) goto L66
            java.lang.Class<wq4.d14> r6 = wq4.d14.class
            java.lang.Object r6 = r6.newInstance()     // Catch: java.lang.Throwable -> L25 java.lang.Exception -> L5c
            r7 = r6
            com.tencent.mm.protobuf.f r7 = (com.tencent.mm.protobuf.f) r7     // Catch: java.lang.Throwable -> L25 java.lang.Exception -> L5c
            r7.parseFrom(r3)     // Catch: java.lang.Throwable -> L25 java.lang.Exception -> L5c
            com.tencent.mm.protobuf.f r6 = (com.tencent.mm.protobuf.f) r6     // Catch: java.lang.Throwable -> L25 java.lang.Exception -> L5c
            goto L67
        L5c:
            r3 = move-exception
            java.lang.String r6 = "MultiProcessMMKV.decodeProtoBuffer"
            java.lang.String r7 = "decode ProtoBuffer"
            java.lang.Object[] r8 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> L25
            com.tencent.mm.sdk.platformtools.m2.n(r6, r3, r7, r8)     // Catch: java.lang.Throwable -> L25
        L66:
            r6 = r2
        L67:
            r3 = r6
            wq4.d14 r3 = (wq4.d14) r3     // Catch: java.lang.Throwable -> L25
        L6a:
            if (r3 == 0) goto Ld5
            java.util.LinkedList r6 = r3.getList(r4)     // Catch: java.lang.Throwable -> L25
            if (r6 == 0) goto L77
            y62.o7 r7 = y62.o7.f431397d     // Catch: java.lang.Throwable -> L25
            ah0.v.c0(r6, r7)     // Catch: java.lang.Throwable -> L25
        L77:
            java.lang.String r6 = r0.f431601m     // Catch: java.lang.Throwable -> L25
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L25
            r7.<init>(r1)     // Catch: java.lang.Throwable -> L25
            org.json.JSONObject r1 = ah0.b0.g(r3)     // Catch: java.lang.Throwable -> L25
            r7.append(r1)     // Catch: java.lang.Throwable -> L25
            java.lang.String r1 = r7.toString()     // Catch: java.lang.Throwable -> L25
            com.tencent.mm.sdk.platformtools.m2.j(r6, r1, r2)     // Catch: java.lang.Throwable -> L25
            java.util.LinkedList r1 = r3.getList(r4)     // Catch: java.lang.Throwable -> L25
            if (r1 == 0) goto L98
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L25
            if (r1 == 0) goto L99
        L98:
            r4 = r5
        L99:
            java.lang.String r1 = r0.f431605q
            if (r4 == 0) goto La5
            com.tencent.mm.sdk.platformtools.r4 r3 = r0.O3()     // Catch: java.lang.Throwable -> L25
            r3.R(r1)     // Catch: java.lang.Throwable -> L25
            goto Lb0
        La5:
            com.tencent.mm.sdk.platformtools.r4 r4 = r0.O3()     // Catch: java.lang.Throwable -> L25
            byte[] r3 = r3.toByteArray()     // Catch: java.lang.Throwable -> L25
            r4.D(r1, r3)     // Catch: java.lang.Throwable -> L25
        Lb0:
            com.tencent.mm.sdk.platformtools.r4 r1 = r0.O3()     // Catch: java.lang.Throwable -> L25
            java.lang.String r3 = r0.f431606r     // Catch: java.lang.Throwable -> L25
            int r4 = nt0.kc.e()     // Catch: java.lang.Throwable -> L25
            r1.putInt(r3, r4)     // Catch: java.lang.Throwable -> L25
            goto Ld5
        Lbe:
            java.lang.String r0 = r0.f431601m
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "[saveRecordCache] e:"
            r3.<init>(r4)
            java.lang.String r1 = r1.getMessage()
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r0, r1, r2)
        Ld5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.p7.run():void");
    }
}
