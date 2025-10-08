package fj5;

import gj5.i0;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import jk5.u;
import ph5.c0;
import ph5.p0;
import ti5.j1;
import zi5.h0;

/* loaded from: classes14.dex */
public final class k implements j1 {

    /* renamed from: a */
    public final l f229898a;

    /* renamed from: b */
    public final jk5.a f229899b;

    public k(d components) {
        kotlin.jvm.internal.o.g(components, "components");
        l lVar = new l(components, q.f229912a, new oh5.c(null));
        this.f229898a = lVar;
        u uVar = (u) lVar.f229900a.f229866a;
        uVar.getClass();
        this.f229899b = new jk5.g(uVar, new ConcurrentHashMap(3, 1.0f, 2), null);
    }

    @Override // ti5.j1
    public boolean a(sj5.c fqName) {
        kotlin.jvm.internal.o.g(fqName, "fqName");
        ((yi5.d) this.f229898a.f229900a.f229867b).getClass();
        return false;
    }

    @Override // ti5.j1
    public void b(sj5.c fqName, Collection packageFragments) {
        kotlin.jvm.internal.o.g(fqName, "fqName");
        kotlin.jvm.internal.o.g(packageFragments, "packageFragments");
        tk5.a.a(packageFragments, d(fqName));
    }

    @Override // ti5.e1
    public List c(sj5.c fqName) {
        kotlin.jvm.internal.o.g(fqName, "fqName");
        return c0.j(d(fqName));
    }

    public final i0 d(sj5.c fqName) {
        ((yi5.d) this.f229898a.f229900a.f229867b).getClass();
        kotlin.jvm.internal.o.g(fqName, "fqName");
        h0 h0Var = new h0(fqName);
        return (i0) ((jk5.g) this.f229899b).g(fqName, new j(this, h0Var));
    }

    @Override // ti5.e1
    public Collection m(sj5.c fqName, di5.l nameFilter) {
        kotlin.jvm.internal.o.g(fqName, "fqName");
        kotlin.jvm.internal.o.g(nameFilter, "nameFilter");
        i0 i0VarD = d(fqName);
        List list = i0VarD != null ? (List) ((jk5.o) i0VarD.f247632q).invoke() : null;
        return list == null ? p0.f327427d : list;
    }

    public String toString() {
        return "LazyJavaPackageFragmentProvider of module " + this.f229898a.f229900a.f229880o;
    }
}
