package mk5;

import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import kotlin.jvm.internal.o;

/* loaded from: classes14.dex */
public final class n extends h {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(i kind, String... formatParams) {
        super(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length));
        o.g(kind, "kind");
        o.g(formatParams, "formatParams");
    }

    @Override // mk5.h, dk5.w
    public ti5.j a(sj5.g name, bj5.a location) {
        o.g(name, "name");
        o.g(location, "location");
        throw new IllegalStateException(this.f305705b + ", required name: " + name);
    }

    @Override // mk5.h, dk5.s
    public Set b() {
        throw new IllegalStateException();
    }

    @Override // mk5.h, dk5.s
    public Set c() {
        throw new IllegalStateException();
    }

    @Override // mk5.h, dk5.s
    public /* bridge */ /* synthetic */ Collection d(sj5.g gVar, bj5.a aVar) {
        d(gVar, aVar);
        throw null;
    }

    @Override // mk5.h, dk5.s
    public /* bridge */ /* synthetic */ Collection e(sj5.g gVar, bj5.a aVar) {
        e(gVar, aVar);
        throw null;
    }

    @Override // mk5.h, dk5.w
    public Collection f(dk5.i kindFilter, di5.l nameFilter) {
        o.g(kindFilter, "kindFilter");
        o.g(nameFilter, "nameFilter");
        throw new IllegalStateException(this.f305705b);
    }

    @Override // mk5.h, dk5.s
    public Set g() {
        throw new IllegalStateException();
    }

    @Override // mk5.h
    /* renamed from: h */
    public Set d(sj5.g name, bj5.a location) {
        o.g(name, "name");
        o.g(location, "location");
        throw new IllegalStateException(this.f305705b + ", required name: " + name);
    }

    @Override // mk5.h
    /* renamed from: i */
    public Set e(sj5.g name, bj5.a location) {
        o.g(name, "name");
        o.g(location, "location");
        throw new IllegalStateException(this.f305705b + ", required name: " + name);
    }

    @Override // mk5.h
    public String toString() {
        return "ThrowingScope{" + this.f305705b + '}';
    }
}
