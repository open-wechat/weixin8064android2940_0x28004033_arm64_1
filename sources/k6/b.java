package k6;

import java.util.List;
import ph5.n0;

/* loaded from: classes12.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final List f286529a;

    /* renamed from: b, reason: collision with root package name */
    public final List f286530b;

    /* renamed from: c, reason: collision with root package name */
    public final List f286531c;

    /* renamed from: d, reason: collision with root package name */
    public final List f286532d;

    public b(c registry) {
        kotlin.jvm.internal.o.g(registry, "registry");
        this.f286529a = n0.T0(registry.f286533a);
        this.f286530b = n0.T0(registry.f286534b);
        this.f286531c = n0.T0(registry.f286535c);
        this.f286532d = n0.T0(registry.f286536d);
    }

    public final b a(q6.g fetcher, Class type) {
        kotlin.jvm.internal.o.g(fetcher, "fetcher");
        kotlin.jvm.internal.o.g(type, "type");
        this.f286531c.add(new oh5.l(fetcher, type));
        return this;
    }

    public final b b(s6.b mapper, Class type) {
        kotlin.jvm.internal.o.g(mapper, "mapper");
        kotlin.jvm.internal.o.g(type, "type");
        this.f286530b.add(new oh5.l(mapper, type));
        return this;
    }
}
