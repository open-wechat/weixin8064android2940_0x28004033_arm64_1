package mk5;

import dk5.s;
import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import kotlin.jvm.internal.o;
import ph5.o1;
import ph5.p0;
import ph5.r0;

/* loaded from: classes14.dex */
public class h implements s {

    /* renamed from: b, reason: collision with root package name */
    public final String f305705b;

    public h(i kind, String... formatParams) {
        o.g(kind, "kind");
        o.g(formatParams, "formatParams");
        Object[] objArrCopyOf = Arrays.copyOf(formatParams, formatParams.length);
        String str = String.format(kind.f305712d, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        o.f(str, "format(...)");
        this.f305705b = str;
    }

    @Override // dk5.w
    public ti5.j a(sj5.g name, bj5.a location) {
        o.g(name, "name");
        o.g(location, "location");
        b[] bVarArr = b.f305697d;
        String str = String.format("<Error class: %s>", Arrays.copyOf(new Object[]{name}, 1));
        o.f(str, "format(...)");
        return new a(sj5.g.m(str));
    }

    @Override // dk5.s
    public Set b() {
        return r0.f327433d;
    }

    @Override // dk5.s
    public Set c() {
        return r0.f327433d;
    }

    @Override // dk5.w
    public Collection f(dk5.i kindFilter, di5.l nameFilter) {
        o.g(kindFilter, "kindFilter");
        o.g(nameFilter, "nameFilter");
        return p0.f327427d;
    }

    @Override // dk5.s
    public Set g() {
        return r0.f327433d;
    }

    @Override // dk5.s
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public Set d(sj5.g name, bj5.a location) {
        o.g(name, "name");
        o.g(location, "location");
        m mVar = m.f305744a;
        return o1.a(new d(m.f305746c));
    }

    @Override // dk5.s
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public Set e(sj5.g name, bj5.a location) {
        o.g(name, "name");
        o.g(location, "location");
        m mVar = m.f305744a;
        return m.f305749f;
    }

    public String toString() {
        return "ErrorScope{" + this.f305705b + '}';
    }
}
