package kk5;

/* loaded from: classes14.dex */
public abstract class s1 {
    /* JADX WARN: Removed duplicated region for block: B:18:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final kk5.r1 a(kk5.r1 r7, ui5.k r8) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.o.g(r7, r0)
            java.lang.String r0 = "newAnnotations"
            kotlin.jvm.internal.o.g(r8, r0)
            ui5.k r0 = kk5.p.a(r7)
            if (r0 != r8) goto L11
            return r7
        L11:
            gi5.c r0 = kk5.p.f291196b
            ki5.v[] r1 = kk5.p.f291195a
            r2 = 0
            r1 = r1[r2]
            qk5.a0 r0 = (qk5.a0) r0
            java.lang.Object r0 = r0.a(r7, r1)
            kk5.o r0 = (kk5.o) r0
            r1 = 1
            if (r0 == 0) goto L65
            boolean r3 = r7.isEmpty()
            if (r3 == 0) goto L2a
            goto L59
        L2a:
            qk5.d r3 = r7.f337795d
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r3 = r3.iterator()
        L35:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto L4d
            java.lang.Object r5 = r3.next()
            r6 = r5
            kk5.o1 r6 = (kk5.o1) r6
            boolean r6 = kotlin.jvm.internal.o.b(r6, r0)
            r6 = r6 ^ r1
            if (r6 == 0) goto L35
            r4.add(r5)
            goto L35
        L4d:
            int r0 = r4.size()
            qk5.d r3 = r7.f337795d
            int r3 = r3.d()
            if (r0 != r3) goto L5b
        L59:
            r0 = r7
            goto L61
        L5b:
            kk5.q1 r0 = kk5.r1.f291205e
            kk5.r1 r0 = r0.b(r4)
        L61:
            if (r0 != 0) goto L64
            goto L65
        L64:
            r7 = r0
        L65:
            java.util.Iterator r0 = r8.iterator()
            boolean r0 = r0.hasNext()
            if (r0 != 0) goto L76
            boolean r0 = r8.isEmpty()
            if (r0 == 0) goto L76
            return r7
        L76:
            kk5.o r0 = new kk5.o
            r0.<init>(r8)
            java.lang.Class<kk5.o> r8 = kk5.o.class
            ki5.d r8 = kotlin.jvm.internal.i0.a(r8)
            kk5.q1 r3 = kk5.r1.f291205e
            r3.getClass()
            java.lang.String r4 = "kClass"
            kotlin.jvm.internal.o.g(r8, r4)
            java.lang.String r8 = r8.d()
            kotlin.jvm.internal.o.d(r8)
            int r8 = r3.a(r8)
            qk5.d r4 = r7.f337795d
            java.lang.Object r8 = r4.get(r8)
            if (r8 == 0) goto L9f
            r2 = r1
        L9f:
            if (r2 == 0) goto La2
            goto Lbe
        La2:
            boolean r8 = r7.isEmpty()
            if (r8 == 0) goto Lb2
            kk5.r1 r7 = new kk5.r1
            java.util.List r8 = ph5.b0.c(r0)
            r7.<init>(r8)
            goto Lbe
        Lb2:
            java.util.List r7 = ph5.n0.Q0(r7)
            java.util.List r7 = ph5.n0.s0(r7, r0)
            kk5.r1 r7 = r3.b(r7)
        Lbe:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kk5.s1.a(kk5.r1, ui5.k):kk5.r1");
    }

    public static final r1 b(ui5.k kVar) {
        kotlin.jvm.internal.o.g(kVar, "<this>");
        if (!kVar.isEmpty()) {
            return r1.f291205e.b(ph5.b0.c(new o(kVar)));
        }
        r1.f291205e.getClass();
        return r1.f291206f;
    }
}
