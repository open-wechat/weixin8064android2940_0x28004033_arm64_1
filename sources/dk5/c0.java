package dk5;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kk5.q2;
import kk5.v2;
import ti5.a2;

/* loaded from: classes14.dex */
public final class c0 implements s {

    /* renamed from: b */
    public final s f212212b;

    /* renamed from: c */
    public final v2 f212213c;

    /* renamed from: d */
    public Map f212214d;

    /* renamed from: e */
    public final oh5.g f212215e;

    public c0(s workerScope, v2 givenSubstitutor) {
        kotlin.jvm.internal.o.g(workerScope, "workerScope");
        kotlin.jvm.internal.o.g(givenSubstitutor, "givenSubstitutor");
        this.f212212b = workerScope;
        oh5.h.a(new b0(givenSubstitutor));
        q2 q2VarG = givenSubstitutor.g();
        kotlin.jvm.internal.o.f(q2VarG, "getSubstitution(...)");
        this.f212213c = v2.e(xj5.f.b(q2VarG, false, 1, null));
        this.f212215e = oh5.h.a(new a0(this));
    }

    @Override // dk5.w
    public ti5.j a(sj5.g name, bj5.a location) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(location, "location");
        ti5.j jVarA = this.f212212b.a(name, location);
        if (jVarA != null) {
            return (ti5.j) i(jVarA);
        }
        return null;
    }

    @Override // dk5.s
    public Set b() {
        return this.f212212b.b();
    }

    @Override // dk5.s
    public Set c() {
        return this.f212212b.c();
    }

    @Override // dk5.s
    public Collection d(sj5.g name, bj5.a location) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(location, "location");
        return h(this.f212212b.d(name, location));
    }

    @Override // dk5.s
    public Collection e(sj5.g name, bj5.a location) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(location, "location");
        return h(this.f212212b.e(name, location));
    }

    @Override // dk5.w
    public Collection f(i kindFilter, di5.l nameFilter) {
        kotlin.jvm.internal.o.g(kindFilter, "kindFilter");
        kotlin.jvm.internal.o.g(nameFilter, "nameFilter");
        return (Collection) ((oh5.n) this.f212215e).getValue();
    }

    @Override // dk5.s
    public Set g() {
        return this.f212212b.g();
    }

    public final Collection h(Collection collection) {
        if (this.f212213c.h() || collection.isEmpty()) {
            return collection;
        }
        int size = collection.size();
        LinkedHashSet linkedHashSet = new LinkedHashSet(size >= 3 ? size + (size / 3) + 1 : 3);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(i((ti5.m) it.next()));
        }
        return linkedHashSet;
    }

    public final ti5.m i(ti5.m mVar) {
        v2 v2Var = this.f212213c;
        if (v2Var.h()) {
            return mVar;
        }
        if (this.f212214d == null) {
            this.f212214d = new HashMap();
        }
        Map map = this.f212214d;
        kotlin.jvm.internal.o.d(map);
        Object objD = map.get(mVar);
        if (objD == null) {
            if (!(mVar instanceof a2)) {
                throw new IllegalStateException(("Unknown descriptor in scope: " + mVar).toString());
            }
            objD = ((a2) mVar).d(v2Var);
            if (objD == null) {
                throw new AssertionError("We expect that no conflict should happen while substitution is guaranteed to generate invariant projection, but " + mVar + " substitution fails");
            }
            map.put(mVar, objD);
        }
        return (ti5.m) objD;
    }
}
