package ui5;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes14.dex */
public final class l implements k {

    /* renamed from: d, reason: collision with root package name */
    public final List f373304d;

    public l(List annotations) {
        kotlin.jvm.internal.o.g(annotations, "annotations");
        this.f373304d = annotations;
    }

    @Override // ui5.k
    public boolean A(sj5.c cVar) {
        return j.b(this, cVar);
    }

    @Override // ui5.k
    public c a(sj5.c cVar) {
        return j.a(this, cVar);
    }

    @Override // ui5.k
    public boolean isEmpty() {
        return this.f373304d.isEmpty();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return this.f373304d.iterator();
    }

    public String toString() {
        return this.f373304d.toString();
    }
}
