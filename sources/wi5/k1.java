package wi5;

import java.util.Set;

/* loaded from: classes14.dex */
public class k1 extends dk5.t {

    /* renamed from: b, reason: collision with root package name */
    public final ti5.v0 f392372b;

    /* renamed from: c, reason: collision with root package name */
    public final sj5.c f392373c;

    public k1(ti5.v0 moduleDescriptor, sj5.c fqName) {
        kotlin.jvm.internal.o.g(moduleDescriptor, "moduleDescriptor");
        kotlin.jvm.internal.o.g(fqName, "fqName");
        this.f392372b = moduleDescriptor;
        this.f392373c = fqName;
    }

    @Override // dk5.t, dk5.s
    public Set c() {
        return ph5.r0.f327433d;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x007e  */
    @Override // dk5.t, dk5.w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.Collection f(dk5.i r8, di5.l r9) {
        /*
            r7 = this;
            java.lang.String r0 = "kindFilter"
            kotlin.jvm.internal.o.g(r8, r0)
            java.lang.String r0 = "nameFilter"
            kotlin.jvm.internal.o.g(r9, r0)
            int r0 = dk5.i.f212231h
            boolean r0 = r8.a(r0)
            ph5.p0 r1 = ph5.p0.f327427d
            if (r0 != 0) goto L15
            return r1
        L15:
            sj5.c r0 = r7.f392373c
            boolean r2 = r0.d()
            if (r2 == 0) goto L28
            dk5.e r2 = dk5.e.f212218a
            java.util.List r8 = r8.f212243a
            boolean r8 = r8.contains(r2)
            if (r8 == 0) goto L28
            return r1
        L28:
            ti5.v0 r8 = r7.f392372b
            java.util.Collection r1 = r8.m(r0, r9)
            java.util.ArrayList r2 = new java.util.ArrayList
            int r3 = r1.size()
            r2.<init>(r3)
            java.util.Iterator r1 = r1.iterator()
        L3b:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L83
            java.lang.Object r3 = r1.next()
            sj5.c r3 = (sj5.c) r3
            sj5.g r3 = r3.f()
            java.lang.String r4 = "shortName(...)"
            kotlin.jvm.internal.o.f(r3, r4)
            java.lang.Object r4 = r9.invoke(r3)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L3b
            boolean r4 = r3.f356878e
            if (r4 == 0) goto L61
            goto L7e
        L61:
            sj5.c r3 = r0.c(r3)
            ti5.k1 r3 = r8.T(r3)
            wi5.o0 r3 = (wi5.o0) r3
            jk5.x r4 = r3.f392393i
            ki5.v[] r5 = wi5.o0.f392389n
            r6 = 1
            r5 = r5[r6]
            java.lang.Object r4 = jk5.b0.a(r4, r3, r5)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L7f
        L7e:
            r3 = 0
        L7f:
            tk5.a.a(r2, r3)
            goto L3b
        L83:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: wi5.k1.f(dk5.i, di5.l):java.util.Collection");
    }

    public String toString() {
        return "subpackages of " + this.f392373c + " from " + this.f392372b;
    }
}
