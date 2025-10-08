package dk5;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import ph5.p0;
import ph5.r0;

/* loaded from: classes14.dex */
public final class c implements s {

    /* renamed from: d, reason: collision with root package name */
    public static final b f212209d = new b(null);

    /* renamed from: b, reason: collision with root package name */
    public final String f212210b;

    /* renamed from: c, reason: collision with root package name */
    public final s[] f212211c;

    public c(String str, s[] sVarArr, kotlin.jvm.internal.i iVar) {
        this.f212210b = str;
        this.f212211c = sVarArr;
    }

    @Override // dk5.w
    public ti5.j a(sj5.g name, bj5.a location) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(location, "location");
        ti5.j jVar = null;
        for (s sVar : this.f212211c) {
            ti5.j jVarA = sVar.a(name, location);
            if (jVarA != null) {
                if (!(jVarA instanceof ti5.k) || !((ti5.k) jVarA).k0()) {
                    return jVarA;
                }
                if (jVar == null) {
                    jVar = jVarA;
                }
            }
        }
        return jVar;
    }

    @Override // dk5.s
    public Set b() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (s sVar : this.f212211c) {
            ph5.h0.u(linkedHashSet, sVar.b());
        }
        return linkedHashSet;
    }

    @Override // dk5.s
    public Set c() {
        return u.a(ph5.z.A(this.f212211c));
    }

    @Override // dk5.s
    public Collection d(sj5.g name, bj5.a location) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(location, "location");
        s[] sVarArr = this.f212211c;
        int length = sVarArr.length;
        if (length == 0) {
            return p0.f327427d;
        }
        if (length == 1) {
            return sVarArr[0].d(name, location);
        }
        Collection collectionA = null;
        for (s sVar : sVarArr) {
            collectionA = sk5.a.a(collectionA, sVar.d(name, location));
        }
        return collectionA == null ? r0.f327433d : collectionA;
    }

    @Override // dk5.s
    public Collection e(sj5.g name, bj5.a location) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(location, "location");
        s[] sVarArr = this.f212211c;
        int length = sVarArr.length;
        if (length == 0) {
            return p0.f327427d;
        }
        if (length == 1) {
            return sVarArr[0].e(name, location);
        }
        Collection collectionA = null;
        for (s sVar : sVarArr) {
            collectionA = sk5.a.a(collectionA, sVar.e(name, location));
        }
        return collectionA == null ? r0.f327433d : collectionA;
    }

    @Override // dk5.w
    public Collection f(i kindFilter, di5.l nameFilter) {
        kotlin.jvm.internal.o.g(kindFilter, "kindFilter");
        kotlin.jvm.internal.o.g(nameFilter, "nameFilter");
        s[] sVarArr = this.f212211c;
        int length = sVarArr.length;
        if (length == 0) {
            return p0.f327427d;
        }
        if (length == 1) {
            return sVarArr[0].f(kindFilter, nameFilter);
        }
        Collection collectionA = null;
        for (s sVar : sVarArr) {
            collectionA = sk5.a.a(collectionA, sVar.f(kindFilter, nameFilter));
        }
        return collectionA == null ? r0.f327433d : collectionA;
    }

    @Override // dk5.s
    public Set g() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (s sVar : this.f212211c) {
            ph5.h0.u(linkedHashSet, sVar.g());
        }
        return linkedHashSet;
    }

    public String toString() {
        return this.f212210b;
    }
}
