package di4;

/* loaded from: classes9.dex */
public final class q implements ci4.j {

    /* renamed from: a, reason: collision with root package name */
    public final ki4.q f211768a;

    /* renamed from: b, reason: collision with root package name */
    public final j f211769b;

    public q(ki4.q data, j delegate) {
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(delegate, "delegate");
        this.f211768a = data;
        this.f211769b = delegate;
        data.i(ki4.t.f290465d, 0, new p(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0012  */
    @Override // ci4.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int a() {
        /*
            r3 = this;
            ki4.q r0 = r3.f211768a
            boolean r1 = r0.f290458q
            r2 = 0
            if (r1 == 0) goto L12
            java.util.List r0 = r0.f290444c
            boolean r0 = r0.isEmpty()
            r1 = 1
            r0 = r0 ^ r1
            if (r0 == 0) goto L12
            goto L13
        L12:
            r1 = r2
        L13:
            if (r1 != 0) goto L16
            return r2
        L16:
            java.util.List r0 = r3.getItems()
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r0 = r0.size()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: di4.q.a():int");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    @Override // ci4.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.List getItems() {
        /*
            r5 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            ki4.q r1 = r5.f211768a
            boolean r2 = r1.f290458q
            if (r2 == 0) goto L16
            java.util.List r2 = r1.f290444c
            boolean r2 = r2.isEmpty()
            r3 = 1
            r2 = r2 ^ r3
            if (r2 == 0) goto L16
            goto L17
        L16:
            r3 = 0
        L17:
            if (r3 != 0) goto L1a
            return r0
        L1a:
            di4.z r2 = new di4.z
            di4.j r3 = r5.f211769b
            r2.<init>(r1, r3)
            r0.add(r2)
            java.util.List r1 = r1.f290444c
            r2 = 2
            java.util.List r1 = ph5.n0.L(r1, r2)
            java.util.Iterator r1 = r1.iterator()
        L2f:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L44
            java.lang.Object r2 = r1.next()
            java.util.List r2 = (java.util.List) r2
            di4.v r4 = new di4.v
            r4.<init>(r3, r2)
            r0.add(r4)
            goto L2f
        L44:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: di4.q.getItems():java.util.List");
    }
}
