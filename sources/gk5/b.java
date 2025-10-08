package gk5;

import java.util.Collection;
import java.util.List;

/* loaded from: classes14.dex */
public abstract class b implements ti5.j1 {

    /* renamed from: a, reason: collision with root package name */
    public final jk5.c0 f247937a;

    /* renamed from: b, reason: collision with root package name */
    public final h0 f247938b;

    /* renamed from: c, reason: collision with root package name */
    public final ti5.v0 f247939c;

    /* renamed from: d, reason: collision with root package name */
    public q f247940d;

    /* renamed from: e, reason: collision with root package name */
    public final jk5.w f247941e;

    public b(jk5.c0 storageManager, h0 finder, ti5.v0 moduleDescriptor) {
        kotlin.jvm.internal.o.g(storageManager, "storageManager");
        kotlin.jvm.internal.o.g(finder, "finder");
        kotlin.jvm.internal.o.g(moduleDescriptor, "moduleDescriptor");
        this.f247937a = storageManager;
        this.f247938b = finder;
        this.f247939c = moduleDescriptor;
        this.f247941e = ((jk5.u) storageManager).d(new a(this));
    }

    @Override // ti5.j1
    public boolean a(sj5.c fqName) {
        kotlin.jvm.internal.o.g(fqName, "fqName");
        jk5.w wVar = this.f247941e;
        Object obj = ((jk5.q) wVar).f280816e.get(fqName);
        return (obj != null && obj != jk5.s.COMPUTING ? (ti5.d1) ((jk5.q) wVar).invoke(fqName) : d(fqName)) == null;
    }

    @Override // ti5.j1
    public void b(sj5.c fqName, Collection packageFragments) {
        kotlin.jvm.internal.o.g(fqName, "fqName");
        kotlin.jvm.internal.o.g(packageFragments, "packageFragments");
        tk5.a.a(packageFragments, ((jk5.q) this.f247941e).invoke(fqName));
    }

    @Override // ti5.e1
    public List c(sj5.c fqName) {
        kotlin.jvm.internal.o.g(fqName, "fqName");
        return ph5.c0.j(((jk5.q) this.f247941e).invoke(fqName));
    }

    public abstract v d(sj5.c cVar);

    @Override // ti5.e1
    public Collection m(sj5.c fqName, di5.l nameFilter) {
        kotlin.jvm.internal.o.g(fqName, "fqName");
        kotlin.jvm.internal.o.g(nameFilter, "nameFilter");
        return ph5.r0.f327433d;
    }
}
