package gj5;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;

/* loaded from: classes14.dex */
public final class g implements dk5.s {

    /* renamed from: f */
    public static final /* synthetic */ ki5.v[] f247616f = {kotlin.jvm.internal.i0.e(new kotlin.jvm.internal.a0(kotlin.jvm.internal.i0.a(g.class), "kotlinScopes", "getKotlinScopes()[Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;"))};

    /* renamed from: b */
    public final fj5.l f247617b;

    /* renamed from: c */
    public final i0 f247618c;

    /* renamed from: d */
    public final q0 f247619d;

    /* renamed from: e */
    public final jk5.x f247620e;

    public g(fj5.l c16, jj5.r jPackage, i0 packageFragment) {
        kotlin.jvm.internal.o.g(c16, "c");
        kotlin.jvm.internal.o.g(jPackage, "jPackage");
        kotlin.jvm.internal.o.g(packageFragment, "packageFragment");
        this.f247617b = c16;
        this.f247618c = packageFragment;
        this.f247619d = new q0(c16, jPackage, packageFragment);
        this.f247620e = ((jk5.u) c16.f229900a.f229866a).b(new f(this));
    }

    @Override // dk5.w
    public ti5.j a(sj5.g name, bj5.a location) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(location, "location");
        i(name, location);
        q0 q0Var = this.f247619d;
        q0Var.getClass();
        ti5.j jVar = null;
        ti5.g gVarV = q0Var.v(name, null);
        if (gVarV != null) {
            return gVarV;
        }
        for (dk5.s sVar : h()) {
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
        dk5.s[] sVarArrH = h();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (dk5.s sVar : sVarArrH) {
            ph5.h0.u(linkedHashSet, sVar.b());
        }
        linkedHashSet.addAll(this.f247619d.b());
        return linkedHashSet;
    }

    @Override // dk5.s
    public Set c() {
        Set setA = dk5.u.a(ph5.z.A(h()));
        if (setA == null) {
            return null;
        }
        setA.addAll(this.f247619d.c());
        return setA;
    }

    @Override // dk5.s
    public Collection d(sj5.g name, bj5.a location) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(location, "location");
        i(name, location);
        dk5.s[] sVarArrH = h();
        Collection collectionD = this.f247619d.d(name, location);
        for (dk5.s sVar : sVarArrH) {
            collectionD = sk5.a.a(collectionD, sVar.d(name, location));
        }
        return collectionD == null ? ph5.r0.f327433d : collectionD;
    }

    @Override // dk5.s
    public Collection e(sj5.g name, bj5.a location) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(location, "location");
        i(name, location);
        dk5.s[] sVarArrH = h();
        Collection collectionE = this.f247619d.e(name, location);
        for (dk5.s sVar : sVarArrH) {
            collectionE = sk5.a.a(collectionE, sVar.e(name, location));
        }
        return collectionE == null ? ph5.r0.f327433d : collectionE;
    }

    @Override // dk5.w
    public Collection f(dk5.i kindFilter, di5.l nameFilter) {
        kotlin.jvm.internal.o.g(kindFilter, "kindFilter");
        kotlin.jvm.internal.o.g(nameFilter, "nameFilter");
        dk5.s[] sVarArrH = h();
        Collection collectionF = this.f247619d.f(kindFilter, nameFilter);
        for (dk5.s sVar : sVarArrH) {
            collectionF = sk5.a.a(collectionF, sVar.f(kindFilter, nameFilter));
        }
        return collectionF == null ? ph5.r0.f327433d : collectionF;
    }

    @Override // dk5.s
    public Set g() {
        dk5.s[] sVarArrH = h();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (dk5.s sVar : sVarArrH) {
            ph5.h0.u(linkedHashSet, sVar.g());
        }
        linkedHashSet.addAll(this.f247619d.g());
        return linkedHashSet;
    }

    public final dk5.s[] h() {
        return (dk5.s[]) jk5.b0.a(this.f247620e, this, f247616f[0]);
    }

    public void i(sj5.g name, bj5.a location) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(location, "location");
        aj5.a.a(this.f247617b.f229900a.f229879n, location, this.f247618c, name);
    }

    public String toString() {
        return "scope for " + this.f247618c;
    }
}
