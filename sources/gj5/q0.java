package gj5;

import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* loaded from: classes14.dex */
public final class q0 extends n1 {

    /* renamed from: n */
    public final jj5.r f247669n;

    /* renamed from: o */
    public final i0 f247670o;

    /* renamed from: p */
    public final jk5.y f247671p;

    /* renamed from: q */
    public final jk5.w f247672q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(fj5.l c16, jj5.r jPackage, i0 ownerDescriptor) {
        super(c16);
        kotlin.jvm.internal.o.g(c16, "c");
        kotlin.jvm.internal.o.g(jPackage, "jPackage");
        kotlin.jvm.internal.o.g(ownerDescriptor, "ownerDescriptor");
        this.f247669n = jPackage;
        this.f247670o = ownerDescriptor;
        fj5.d dVar = c16.f229900a;
        this.f247671p = ((jk5.u) dVar.f229866a).e(new p0(c16, this));
        this.f247672q = ((jk5.u) dVar.f229866a).d(new o0(this, c16));
    }

    @Override // dk5.t, dk5.w
    public ti5.j a(sj5.g name, bj5.a location) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(location, "location");
        return v(name, null);
    }

    @Override // gj5.f1, dk5.t, dk5.s
    public Collection e(sj5.g name, bj5.a location) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(location, "location");
        return ph5.p0.f327427d;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0057  */
    @Override // gj5.f1, dk5.t, dk5.w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.Collection f(dk5.i r5, di5.l r6) {
        /*
            r4 = this;
            java.lang.String r0 = "kindFilter"
            kotlin.jvm.internal.o.g(r5, r0)
            java.lang.String r0 = "nameFilter"
            kotlin.jvm.internal.o.g(r6, r0)
            dk5.h r0 = dk5.i.f212226c
            int r0 = dk5.i.f212235l
            int r1 = dk5.i.f212228e
            r0 = r0 | r1
            boolean r5 = r5.a(r0)
            if (r5 != 0) goto L1a
            ph5.p0 r5 = ph5.p0.f327427d
            goto L5f
        L1a:
            jk5.x r5 = r4.f247607d
            jk5.o r5 = (jk5.o) r5
            java.lang.Object r5 = r5.invoke()
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r5 = r5.iterator()
        L2d:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L5e
            java.lang.Object r1 = r5.next()
            r2 = r1
            ti5.m r2 = (ti5.m) r2
            boolean r3 = r2 instanceof ti5.g
            if (r3 == 0) goto L57
            ti5.g r2 = (ti5.g) r2
            sj5.g r2 = r2.getName()
            java.lang.String r3 = "getName(...)"
            kotlin.jvm.internal.o.f(r2, r3)
            java.lang.Object r2 = r6.invoke(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L57
            r2 = 1
            goto L58
        L57:
            r2 = 0
        L58:
            if (r2 == 0) goto L2d
            r0.add(r1)
            goto L2d
        L5e:
            r5 = r0
        L5f:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: gj5.q0.f(dk5.i, di5.l):java.util.Collection");
    }

    @Override // gj5.f1
    public Set h(dk5.i kindFilter, di5.l lVar) {
        kotlin.jvm.internal.o.g(kindFilter, "kindFilter");
        dk5.h hVar = dk5.i.f212226c;
        if (!kindFilter.a(dk5.i.f212228e)) {
            return ph5.r0.f327433d;
        }
        Set set = (Set) ((jk5.m) this.f247671p).invoke();
        if (set != null) {
            HashSet hashSet = new HashSet();
            Iterator it = set.iterator();
            while (it.hasNext()) {
                hashSet.add(sj5.g.k((String) it.next()));
            }
            return hashSet;
        }
        if (lVar == null) {
            int i16 = tk5.l.f365336a;
        }
        ((zi5.h0) this.f247669n).getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ph5.o0 o0Var = ph5.o0.f327424d;
        while (o0Var.hasNext()) {
            jj5.g gVar = (jj5.g) o0Var.next();
            gVar.getClass();
            jj5.z[] zVarArr = jj5.z.f280431d;
            linkedHashSet.add(((zi5.x) gVar).f());
        }
        return linkedHashSet;
    }

    @Override // gj5.f1
    public Set i(dk5.i kindFilter, di5.l lVar) {
        kotlin.jvm.internal.o.g(kindFilter, "kindFilter");
        return ph5.r0.f327433d;
    }

    @Override // gj5.f1
    public d k() {
        return c.f247583a;
    }

    @Override // gj5.f1
    public void m(Collection result, sj5.g name) {
        kotlin.jvm.internal.o.g(result, "result");
        kotlin.jvm.internal.o.g(name, "name");
    }

    @Override // gj5.f1
    public Set o(dk5.i kindFilter, di5.l lVar) {
        kotlin.jvm.internal.o.g(kindFilter, "kindFilter");
        return ph5.r0.f327433d;
    }

    @Override // gj5.f1
    public ti5.m q() {
        return this.f247670o;
    }

    public final ti5.g v(sj5.g name, jj5.g gVar) {
        sj5.g gVar2 = sj5.i.f356881a;
        kotlin.jvm.internal.o.g(name, "name");
        String strH = name.h();
        kotlin.jvm.internal.o.f(strH, "asString(...)");
        if (!((strH.length() > 0) && !name.f356878e)) {
            return null;
        }
        Set set = (Set) ((jk5.m) this.f247671p).invoke();
        if (gVar != null || set == null || set.contains(name.h())) {
            return (ti5.g) ((jk5.q) this.f247672q).invoke(new j0(name, gVar));
        }
        return null;
    }
}
