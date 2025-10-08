package ui5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes14.dex */
public final class s implements k {

    /* renamed from: d, reason: collision with root package name */
    public final k f373313d;

    /* renamed from: e, reason: collision with root package name */
    public final di5.l f373314e;

    public s(k delegate, di5.l fqNameFilter) {
        kotlin.jvm.internal.o.g(delegate, "delegate");
        kotlin.jvm.internal.o.g(fqNameFilter, "fqNameFilter");
        this.f373313d = delegate;
        this.f373314e = fqNameFilter;
    }

    @Override // ui5.k
    public boolean A(sj5.c fqName) {
        kotlin.jvm.internal.o.g(fqName, "fqName");
        if (((Boolean) this.f373314e.invoke(fqName)).booleanValue()) {
            return this.f373313d.A(fqName);
        }
        return false;
    }

    @Override // ui5.k
    public c a(sj5.c fqName) {
        kotlin.jvm.internal.o.g(fqName, "fqName");
        if (((Boolean) this.f373314e.invoke(fqName)).booleanValue()) {
            return this.f373313d.a(fqName);
        }
        return null;
    }

    @Override // ui5.k
    public boolean isEmpty() {
        k kVar = this.f373313d;
        if ((kVar instanceof Collection) && ((Collection) kVar).isEmpty()) {
            return false;
        }
        Iterator it = kVar.iterator();
        while (it.hasNext()) {
            sj5.c cVarA = ((c) it.next()).a();
            if (cVarA != null && ((Boolean) this.f373314e.invoke(cVarA)).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.f373313d) {
            sj5.c cVarA = ((c) obj).a();
            if (cVarA != null && ((Boolean) this.f373314e.invoke(cVarA)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        return arrayList.iterator();
    }
}
