package wi5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes14.dex */
public final class u implements ti5.j1 {

    /* renamed from: a, reason: collision with root package name */
    public final List f392430a;

    /* renamed from: b, reason: collision with root package name */
    public final String f392431b;

    public u(List providers, String debugName) {
        kotlin.jvm.internal.o.g(providers, "providers");
        kotlin.jvm.internal.o.g(debugName, "debugName");
        this.f392430a = providers;
        this.f392431b = debugName;
        providers.size();
        ph5.n0.V0(providers).size();
    }

    @Override // ti5.j1
    public boolean a(sj5.c fqName) {
        kotlin.jvm.internal.o.g(fqName, "fqName");
        List list = this.f392430a;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!ti5.i1.b((ti5.e1) it.next(), fqName)) {
                return false;
            }
        }
        return true;
    }

    @Override // ti5.j1
    public void b(sj5.c fqName, Collection packageFragments) {
        kotlin.jvm.internal.o.g(fqName, "fqName");
        kotlin.jvm.internal.o.g(packageFragments, "packageFragments");
        Iterator it = this.f392430a.iterator();
        while (it.hasNext()) {
            ti5.i1.a((ti5.e1) it.next(), fqName, packageFragments);
        }
    }

    @Override // ti5.e1
    public List c(sj5.c fqName) {
        kotlin.jvm.internal.o.g(fqName, "fqName");
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f392430a.iterator();
        while (it.hasNext()) {
            ti5.i1.a((ti5.e1) it.next(), fqName, arrayList);
        }
        return ph5.n0.Q0(arrayList);
    }

    @Override // ti5.e1
    public Collection m(sj5.c fqName, di5.l nameFilter) {
        kotlin.jvm.internal.o.g(fqName, "fqName");
        kotlin.jvm.internal.o.g(nameFilter, "nameFilter");
        HashSet hashSet = new HashSet();
        Iterator it = this.f392430a.iterator();
        while (it.hasNext()) {
            hashSet.addAll(((ti5.e1) it.next()).m(fqName, nameFilter));
        }
        return hashSet;
    }

    public String toString() {
        return this.f392431b;
    }
}
