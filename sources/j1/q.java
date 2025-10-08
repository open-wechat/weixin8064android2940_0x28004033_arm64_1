package j1;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* loaded from: classes12.dex */
public final class q extends g1 {

    /* renamed from: a, reason: collision with root package name */
    public final int f275767a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f275768b;

    /* renamed from: c, reason: collision with root package name */
    public Set f275769c;

    /* renamed from: d, reason: collision with root package name */
    public final Set f275770d = new LinkedHashSet();

    /* renamed from: e, reason: collision with root package name */
    public final u2 f275771e = r4.c(n1.d.f308068f, null, 2, null);

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y0 f275772f;

    public q(y0 y0Var, int i16, boolean z16) {
        this.f275772f = y0Var;
        this.f275767a = i16;
        this.f275768b = z16;
    }

    @Override // j1.g1
    public void a(p1 composition, di5.p content) {
        kotlin.jvm.internal.o.g(composition, "composition");
        kotlin.jvm.internal.o.g(content, "content");
        this.f275772f.f275859c.a(composition, content);
    }

    @Override // j1.g1
    public void b() {
        y0 y0Var = this.f275772f;
        y0Var.A--;
    }

    @Override // j1.g1
    public boolean c() {
        return this.f275768b;
    }

    @Override // j1.g1
    public l1.f d() {
        return (l1.f) ((p4) this.f275771e).getValue();
    }

    @Override // j1.g1
    public int e() {
        return this.f275767a;
    }

    @Override // j1.g1
    public th5.l f() {
        return this.f275772f.f275859c.f();
    }

    @Override // j1.g1
    public void g(p1 composition) {
        kotlin.jvm.internal.o.g(composition, "composition");
        y0 y0Var = this.f275772f;
        y0Var.f275859c.g(y0Var.f275864h);
        y0Var.f275859c.g(composition);
    }

    @Override // j1.g1
    public s2 h(t2 reference) {
        kotlin.jvm.internal.o.g(reference, "reference");
        return this.f275772f.f275859c.h(reference);
    }

    @Override // j1.g1
    public void i(Set table) {
        kotlin.jvm.internal.o.g(table, "table");
        Set hashSet = this.f275769c;
        if (hashSet == null) {
            hashSet = new HashSet();
            this.f275769c = hashSet;
        }
        hashSet.add(table);
    }

    @Override // j1.g1
    public void j(o composer) {
        kotlin.jvm.internal.o.g(composer, "composer");
        this.f275770d.add(composer);
    }

    @Override // j1.g1
    public void k() {
        this.f275772f.A++;
    }

    @Override // j1.g1
    public void l(o composer) {
        kotlin.jvm.internal.o.g(composer, "composer");
        Set set = this.f275769c;
        if (set != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((Set) it.next()).remove(((y0) composer).f275860d);
            }
        }
        kotlin.jvm.internal.m0.a(this.f275770d).remove(composer);
    }

    @Override // j1.g1
    public void m(p1 composition) {
        kotlin.jvm.internal.o.g(composition, "composition");
        this.f275772f.f275859c.m(composition);
    }

    public final void n() {
        Set<y0> set = this.f275770d;
        if (!set.isEmpty()) {
            Set set2 = this.f275769c;
            if (set2 != null) {
                for (y0 y0Var : set) {
                    Iterator it = ((HashSet) set2).iterator();
                    while (it.hasNext()) {
                        ((Set) it.next()).remove(y0Var.f275860d);
                    }
                }
            }
            set.clear();
        }
    }
}
