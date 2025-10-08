package di4;

import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class k implements ci4.j {

    /* renamed from: a, reason: collision with root package name */
    public final fi4.e f211758a;

    /* renamed from: b, reason: collision with root package name */
    public final j f211759b;

    public k(fi4.e data, j delegate) {
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(delegate, "delegate");
        this.f211758a = data;
        this.f211759b = delegate;
    }

    @Override // ci4.j
    public int a() {
        ki4.h hVar = (ki4.h) this.f211758a;
        if (!(hVar.f290388e && ((((ArrayList) hVar.f290387d).isEmpty() ^ true) || hVar.f290391h))) {
            return 0;
        }
        if (hVar.f290391h) {
            return 2;
        }
        return (hVar.f290393j ? ((ArrayList) getItems()).size() : Math.min(((ArrayList) getItems()).size(), hVar.f290389f / 2)) + 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    @Override // ci4.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.List getItems() {
        /*
            r6 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            fi4.e r1 = r6.f211758a
            r2 = r1
            ki4.h r2 = (ki4.h) r2
            boolean r3 = r2.f290388e
            if (r3 == 0) goto L1f
            java.util.List r3 = r2.f290387d
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            boolean r3 = r3.isEmpty()
            r4 = 1
            r3 = r3 ^ r4
            if (r3 != 0) goto L20
            boolean r3 = r2.f290391h
            if (r3 == 0) goto L1f
            goto L20
        L1f:
            r4 = 0
        L20:
            di4.j r3 = r6.f211759b
            if (r4 == 0) goto L2c
            ei4.l r4 = new ei4.l
            r4.<init>(r3, r1)
            r0.add(r4)
        L2c:
            boolean r4 = r2.f290391h
            if (r4 == 0) goto L39
            ei4.b r1 = new ei4.b
            r1.<init>()
            r0.add(r1)
            return r0
        L39:
            java.util.List r2 = r2.f290387d
            r4 = 2
            java.util.List r2 = ph5.n0.L(r2, r4)
            java.util.Iterator r2 = r2.iterator()
        L44:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L59
            java.lang.Object r4 = r2.next()
            java.util.List r4 = (java.util.List) r4
            di4.o r5 = new di4.o
            r5.<init>(r1, r4, r3)
            r0.add(r5)
            goto L44
        L59:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: di4.k.getItems():java.util.List");
    }
}
