package xd;

/* loaded from: classes8.dex */
public final class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsruntime.t f422515d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.c0 f422516e;

    /* renamed from: f */
    public final /* synthetic */ g f422517f;

    public a(com.tencent.mm.plugin.appbrand.jsruntime.t tVar, com.tencent.mm.plugin.appbrand.jsapi.c0 c0Var, g gVar) {
        this.f422515d = tVar;
        this.f422516e = c0Var;
        this.f422517f = gVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0032  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            r18 = this;
            r0 = r18
            com.tencent.mm.plugin.appbrand.jsruntime.t r1 = r0.f422515d
            java.lang.Class<com.tencent.mm.plugin.appbrand.jsruntime.l0> r2 = com.tencent.mm.plugin.appbrand.jsruntime.l0.class
            com.tencent.mm.plugin.appbrand.jsruntime.u r1 = r1.r0(r2)
            java.lang.String r2 = "getAddon(...)"
            kotlin.jvm.internal.o.f(r1, r2)
            com.tencent.mm.plugin.appbrand.jsruntime.l0 r1 = (com.tencent.mm.plugin.appbrand.jsruntime.l0) r1
            com.tencent.mm.plugin.appbrand.jsapi.c0 r2 = r0.f422516e
            java.lang.Class<ia1.a> r3 = ia1.a.class
            com.tencent.mm.plugin.appbrand.jsapi.f0 r2 = r2.b(r3)
            ia1.a r2 = (ia1.a) r2
            boolean r3 = r2.H
            r4 = 0
            java.lang.String r5 = "selfSignedCertificates"
            r6 = 1
            if (r3 != 0) goto L32
            java.util.ArrayList r3 = r2.f268712y
            kotlin.jvm.internal.o.f(r3, r5)
            boolean r3 = r3.isEmpty()
            r3 = r3 ^ r6
            if (r3 == 0) goto L30
            goto L32
        L30:
            r9 = r4
            goto L33
        L32:
            r9 = r6
        L33:
            boolean r3 = r2.H
            if (r3 == 0) goto L4d
            yb.e r3 = yb.e.f433499a
            byte[][] r7 = org.chromium.net.X509Util.getUserAddedRoots()
            java.lang.String r8 = "getUserAddedRoots(...)"
            kotlin.jvm.internal.o.f(r7, r8)
            int r8 = r7.length
        L43:
            if (r4 >= r8) goto L4d
            r10 = r7[r4]
            r3.a(r10)
            int r4 = r4 + 1
            goto L43
        L4d:
            java.util.ArrayList r3 = r2.f268712y
            kotlin.jvm.internal.o.f(r3, r5)
            boolean r3 = r3.isEmpty()
            r3 = r3 ^ r6
            if (r3 == 0) goto L74
            java.util.ArrayList r3 = r2.f268712y
            java.util.Iterator r3 = r3.iterator()
        L5f:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L74
            java.lang.Object r4 = r3.next()
            byte[] r4 = (byte[]) r4
            yb.e r5 = yb.e.f433499a
            kotlin.jvm.internal.o.d(r4)
            r5.a(r4)
            goto L5f
        L74:
            xd.g r3 = r0.f422517f
            oh5.g r3 = r3.f422538a
            oh5.n r3 = (oh5.n) r3
            java.lang.Object r3 = r3.getValue()
            r7 = r3
            com.tencent.mm.weapp_core.WsBinding r7 = (com.tencent.mm.weapp_core.WsBinding) r7
            java.lang.String r8 = r2.B
            java.lang.String r3 = "userAgentString"
            kotlin.jvm.internal.o.f(r8, r3)
            long r10 = r1.B()
            boolean r3 = r2.f268695e
            r12 = r3 ^ 1
            java.lang.String r13 = r2.D
            java.lang.String r2 = "referer"
            kotlin.jvm.internal.o.f(r13, r2)
            long r14 = r1.Q()
            long r16 = r1.L()
            r7.create(r8, r9, r10, r12, r13, r14, r16)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: xd.a.run():void");
    }
}
