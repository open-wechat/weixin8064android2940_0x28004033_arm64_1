package fd2;

/* loaded from: classes3.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final s f227902d = new s();

    public s() {
        super(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x0088  */
    @Override // di5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke() {
        /*
            r8 = this;
            com.tencent.mm.plugin.finder.live.view.k0 r0 = qb2.nc.f334687d
            r1 = 0
            if (r0 == 0) goto Lc6
            java.util.List r0 = r0.getPlugins()
            if (r0 == 0) goto Lc6
            java.lang.Class<com.tencent.mm.plugin.finder.live.plugin.fl0> r2 = com.tencent.mm.plugin.finder.live.plugin.fl0.class
            java.util.List r0 = ph5.j0.G(r0, r2)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r0 = r0.iterator()
        L1c:
            boolean r3 = r0.hasNext()
            r4 = 1
            if (r3 == 0) goto L35
            java.lang.Object r3 = r0.next()
            r5 = r3
            com.tencent.mm.plugin.finder.live.plugin.fl0 r5 = (com.tencent.mm.plugin.finder.live.plugin.fl0) r5
            boolean r5 = r5.o()
            r4 = r4 ^ r5
            if (r4 == 0) goto L1c
            r2.add(r3)
            goto L1c
        L35:
            java.lang.Class<aj0.a> r0 = aj0.a.class
            java.util.List r0 = ph5.j0.G(r2, r0)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r0 = r0.iterator()
        L46:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L8f
            java.lang.Object r3 = r0.next()
            r5 = r3
            aj0.a r5 = (aj0.a) r5
            boolean r6 = r5 instanceof com.tencent.mm.plugin.finder.live.plugin.h90
            if (r6 != 0) goto L88
            boolean r6 = r5 instanceof com.tencent.mm.plugin.finder.live.plugin.fy
            if (r6 != 0) goto L88
            boolean r6 = r5 instanceof com.tencent.mm.plugin.finder.live.plugin.oh0
            if (r6 != 0) goto L88
            boolean r6 = r5 instanceof com.tencent.mm.plugin.finder.live.plugin.n0
            if (r6 != 0) goto L88
            boolean r6 = r5 instanceof ka2.w
            if (r6 != 0) goto L88
            android.view.ViewGroup r6 = r5.f3734d
            int r6 = r6.getId()
            r7 = 2131306962(0x7f0929d2, float:1.8232138E38)
            if (r6 == r7) goto L88
            android.view.ViewGroup r5 = r5.f3734d
            int r6 = r5.getId()
            r7 = 2131306983(0x7f0929e7, float:1.823218E38)
            if (r6 == r7) goto L88
            int r5 = r5.getId()
            r6 = 2131306539(0x7f09282b, float:1.823128E38)
            if (r5 == r6) goto L88
            r5 = r4
            goto L89
        L88:
            r5 = 0
        L89:
            if (r5 == 0) goto L46
            r2.add(r3)
            goto L46
        L8f:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "otherViews="
            r0.<init>(r3)
            java.util.ArrayList r3 = new java.util.ArrayList
            r4 = 10
            int r4 = ph5.d0.q(r2, r4)
            r3.<init>(r4)
            java.util.Iterator r4 = r2.iterator()
        La5:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto Lb9
            java.lang.Object r5 = r4.next()
            aj0.a r5 = (aj0.a) r5
            java.lang.String r5 = r5.name()
            r3.add(r5)
            goto La5
        Lb9:
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            java.lang.String r3 = "LiveRestrictVideoTransition"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r1)
            r1 = r2
        Lc6:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: fd2.s.invoke():java.lang.Object");
    }
}
