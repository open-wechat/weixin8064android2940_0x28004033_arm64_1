package kj5;

import java.util.Iterator;

/* loaded from: classes14.dex */
public final class g implements ui5.k {

    /* renamed from: d, reason: collision with root package name */
    public final sj5.c f290733d;

    public g(sj5.c fqNameToMatch) {
        kotlin.jvm.internal.o.g(fqNameToMatch, "fqNameToMatch");
        this.f290733d = fqNameToMatch;
    }

    @Override // ui5.k
    public boolean A(sj5.c cVar) {
        return ui5.j.b(this, cVar);
    }

    @Override // ui5.k
    public ui5.c a(sj5.c fqName) {
        kotlin.jvm.internal.o.g(fqName, "fqName");
        if (kotlin.jvm.internal.o.b(fqName, this.f290733d)) {
            return f.f290729a;
        }
        return null;
    }

    @Override // ui5.k
    public boolean isEmpty() {
        return false;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return ph5.o0.f327424d;
    }
}
