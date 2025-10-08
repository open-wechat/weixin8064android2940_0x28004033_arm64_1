package ui5;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import ph5.k0;
import ph5.n0;
import ph5.z;
import vk5.d0;

/* loaded from: classes14.dex */
public final class r implements k {

    /* renamed from: d, reason: collision with root package name */
    public final List f373312d;

    public r(List delegates) {
        kotlin.jvm.internal.o.g(delegates, "delegates");
        this.f373312d = delegates;
    }

    @Override // ui5.k
    public boolean A(sj5.c fqName) {
        kotlin.jvm.internal.o.g(fqName, "fqName");
        Iterator it = ((k0) n0.H(this.f373312d)).iterator();
        while (it.hasNext()) {
            if (((k) it.next()).A(fqName)) {
                return true;
            }
        }
        return false;
    }

    @Override // ui5.k
    public c a(sj5.c fqName) {
        kotlin.jvm.internal.o.g(fqName, "fqName");
        return (c) d0.k(d0.o(n0.H(this.f373312d), new p(fqName)));
    }

    @Override // ui5.k
    public boolean isEmpty() {
        List list = this.f373312d;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!((k) it.next()).isEmpty()) {
                return false;
            }
        }
        return true;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new vk5.h((vk5.i) d0.l(n0.H(this.f373312d), q.f373311d));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public r(k... delegates) {
        this(z.u0(delegates));
        kotlin.jvm.internal.o.g(delegates, "delegates");
    }
}
