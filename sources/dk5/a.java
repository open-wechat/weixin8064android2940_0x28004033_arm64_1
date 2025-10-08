package dk5;

import java.util.Collection;
import java.util.Set;

/* loaded from: classes14.dex */
public abstract class a implements s {
    @Override // dk5.w
    public ti5.j a(sj5.g name, bj5.a location) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(location, "location");
        return i().a(name, location);
    }

    @Override // dk5.s
    public Set b() {
        return i().b();
    }

    @Override // dk5.s
    public Set c() {
        return i().c();
    }

    @Override // dk5.s
    public Collection d(sj5.g name, bj5.a location) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(location, "location");
        return i().d(name, location);
    }

    @Override // dk5.s
    public Collection e(sj5.g name, bj5.a location) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(location, "location");
        return i().e(name, location);
    }

    @Override // dk5.w
    public Collection f(i kindFilter, di5.l nameFilter) {
        kotlin.jvm.internal.o.g(kindFilter, "kindFilter");
        kotlin.jvm.internal.o.g(nameFilter, "nameFilter");
        return i().f(kindFilter, nameFilter);
    }

    @Override // dk5.s
    public Set g() {
        return i().g();
    }

    public final s h() {
        if (!(i() instanceof a)) {
            return i();
        }
        s sVarI = i();
        kotlin.jvm.internal.o.e(sVarI, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.AbstractScopeAdapter");
        return ((a) sVarI).h();
    }

    public abstract s i();
}
