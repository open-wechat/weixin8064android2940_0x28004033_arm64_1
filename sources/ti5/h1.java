package ti5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes14.dex */
public final class h1 implements j1 {

    /* renamed from: a, reason: collision with root package name */
    public final Collection f364892a;

    public h1(Collection packageFragments) {
        kotlin.jvm.internal.o.g(packageFragments, "packageFragments");
        this.f364892a = packageFragments;
    }

    @Override // ti5.j1
    public boolean a(sj5.c fqName) {
        kotlin.jvm.internal.o.g(fqName, "fqName");
        Collection collection = this.f364892a;
        if ((collection instanceof Collection) && collection.isEmpty()) {
            return true;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (kotlin.jvm.internal.o.b(((wi5.z0) ((d1) it.next())).f392461h, fqName)) {
                return false;
            }
        }
        return true;
    }

    @Override // ti5.j1
    public void b(sj5.c fqName, Collection packageFragments) {
        kotlin.jvm.internal.o.g(fqName, "fqName");
        kotlin.jvm.internal.o.g(packageFragments, "packageFragments");
        for (Object obj : this.f364892a) {
            if (kotlin.jvm.internal.o.b(((wi5.z0) ((d1) obj)).f392461h, fqName)) {
                packageFragments.add(obj);
            }
        }
    }

    @Override // ti5.e1
    public List c(sj5.c fqName) {
        kotlin.jvm.internal.o.g(fqName, "fqName");
        Collection collection = this.f364892a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : collection) {
            if (kotlin.jvm.internal.o.b(((wi5.z0) ((d1) obj)).f392461h, fqName)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // ti5.e1
    public Collection m(sj5.c fqName, di5.l nameFilter) {
        kotlin.jvm.internal.o.g(fqName, "fqName");
        kotlin.jvm.internal.o.g(nameFilter, "nameFilter");
        return vk5.d0.v(vk5.d0.h(vk5.d0.n(ph5.n0.H(this.f364892a), f1.f364880d), new g1(fqName)));
    }
}
