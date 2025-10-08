package dk5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;
import ph5.p0;
import ti5.d2;

/* loaded from: classes14.dex */
public final class m extends t {

    /* renamed from: b, reason: collision with root package name */
    public final s f212251b;

    public m(s workerScope) {
        kotlin.jvm.internal.o.g(workerScope, "workerScope");
        this.f212251b = workerScope;
    }

    @Override // dk5.t, dk5.w
    public ti5.j a(sj5.g name, bj5.a location) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(location, "location");
        ti5.j jVarA = this.f212251b.a(name, location);
        if (jVarA == null) {
            return null;
        }
        ti5.g gVar = jVarA instanceof ti5.g ? (ti5.g) jVarA : null;
        if (gVar != null) {
            return gVar;
        }
        if (jVarA instanceof d2) {
            return (d2) jVarA;
        }
        return null;
    }

    @Override // dk5.t, dk5.s
    public Set b() {
        return this.f212251b.b();
    }

    @Override // dk5.t, dk5.s
    public Set c() {
        return this.f212251b.c();
    }

    @Override // dk5.t, dk5.w
    public Collection f(i kindFilter, di5.l nameFilter) {
        kotlin.jvm.internal.o.g(kindFilter, "kindFilter");
        kotlin.jvm.internal.o.g(nameFilter, "nameFilter");
        int i16 = i.f212235l & kindFilter.f212244b;
        i iVar = i16 == 0 ? null : new i(i16, kindFilter.f212243a);
        if (iVar == null) {
            return p0.f327427d;
        }
        Collection collectionF = this.f212251b.f(iVar, nameFilter);
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionF) {
            if (obj instanceof ti5.k) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // dk5.t, dk5.s
    public Set g() {
        return this.f212251b.g();
    }

    public String toString() {
        return "Classes from " + this.f212251b;
    }
}
