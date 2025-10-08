package kj5;

/* loaded from: classes14.dex */
public final class d extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ e f290721d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar, nk5.o oVar) {
        super(1);
        this.f290721d = eVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[RETURN, SYNTHETIC] */
    @Override // di5.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke(java.lang.Object r13) {
        /*
            r12 = this;
            kj5.a r13 = (kj5.a) r13
            java.lang.String r0 = "it"
            kotlin.jvm.internal.o.g(r13, r0)
            kj5.e r0 = r12.f290721d
            r1 = r0
            kj5.c1 r1 = (kj5.c1) r1
            boolean r1 = r1.f290720e
            r2 = 0
            nk5.i r3 = r13.f290703a
            if (r1 == 0) goto L4c
            if (r3 == 0) goto L47
            boolean r1 = r3 instanceof kk5.o0
            if (r1 == 0) goto L1f
            boolean r1 = r3 instanceof kk5.y0
            r4 = 1
            if (r1 != r4) goto L47
            goto L48
        L1f:
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r0 = "ClassicTypeSystemContext couldn't handle: "
            r13.<init>(r0)
            r13.append(r3)
            java.lang.String r0 = ", "
            r13.append(r0)
            java.lang.Class r0 = r3.getClass()
            ki5.d r0 = kotlin.jvm.internal.i0.a(r0)
            r13.append(r0)
            java.lang.String r13 = r13.toString()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r13 = r13.toString()
            r0.<init>(r13)
            throw r0
        L47:
            r4 = 0
        L48:
            if (r4 == 0) goto L4c
            goto Lca
        L4c:
            if (r3 == 0) goto Lca
            lk5.w r1 = lk5.w.f298643a
            nk5.m r4 = r1.P(r3)
            if (r4 == 0) goto Lca
            java.util.List r4 = lk5.b.q(r1, r4)
            java.util.List r3 = lk5.b.n(r1, r3)
            java.util.Iterator r5 = r4.iterator()
            java.util.Iterator r6 = r3.iterator()
            java.util.ArrayList r7 = new java.util.ArrayList
            r8 = 10
            int r4 = ph5.d0.q(r4, r8)
            int r3 = ph5.d0.q(r3, r8)
            int r3 = java.lang.Math.min(r4, r3)
            r7.<init>(r3)
        L79:
            boolean r3 = r5.hasNext()
            if (r3 == 0) goto Lc9
            boolean r3 = r6.hasNext()
            if (r3 == 0) goto Lc9
            java.lang.Object r3 = r5.next()
            java.lang.Object r4 = r6.next()
            nk5.l r4 = (nk5.l) r4
            nk5.n r3 = (nk5.n) r3
            boolean r8 = lk5.b.Q(r1, r4)
            cj5.l0 r9 = r13.f290704b
            if (r8 == 0) goto L9f
            kj5.a r4 = new kj5.a
            r4.<init>(r2, r9, r3)
            goto Lc5
        L9f:
            nk5.i r4 = lk5.b.u(r1, r4)
            kj5.a r8 = new kj5.a
            r0.getClass()
            r10 = r0
            kj5.c1 r10 = (kj5.c1) r10
            fj5.l r10 = r10.f290718c
            fj5.d r10 = r10.f229900a
            cj5.e r10 = r10.f229882q
            java.lang.String r11 = "<this>"
            kotlin.jvm.internal.o.g(r4, r11)
            r11 = r4
            kk5.o0 r11 = (kk5.o0) r11
            ui5.k r11 = r11.getAnnotations()
            cj5.l0 r9 = r10.b(r9, r11)
            r8.<init>(r4, r9, r3)
            r4 = r8
        Lc5:
            r7.add(r4)
            goto L79
        Lc9:
            r2 = r7
        Lca:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: kj5.d.invoke(java.lang.Object):java.lang.Object");
    }
}
