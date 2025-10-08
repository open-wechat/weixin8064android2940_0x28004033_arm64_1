package kk5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* loaded from: classes14.dex */
public final class n0 implements c2, nk5.h {

    /* renamed from: a */
    public final o0 f291188a;

    /* renamed from: b */
    public final LinkedHashSet f291189b;

    /* renamed from: c */
    public final int f291190c;

    public n0(Collection typesToIntersect) {
        kotlin.jvm.internal.o.g(typesToIntersect, "typesToIntersect");
        typesToIntersect.isEmpty();
        LinkedHashSet linkedHashSet = new LinkedHashSet(typesToIntersect);
        this.f291189b = linkedHashSet;
        this.f291190c = linkedHashSet.hashCode();
    }

    @Override // kk5.c2
    public Collection a() {
        return this.f291189b;
    }

    public final z0 b() {
        r1.f291205e.getClass();
        return r0.g(r1.f291206f, this, ph5.p0.f327427d, false, dk5.h0.f212224c.a("member scope for intersection type", this.f291189b), new j0(this));
    }

    public final String c(di5.l getProperTypeRelatedToStringify) {
        kotlin.jvm.internal.o.g(getProperTypeRelatedToStringify, "getProperTypeRelatedToStringify");
        return ph5.n0.e0(ph5.n0.D0(this.f291189b, new k0(getProperTypeRelatedToStringify)), " & ", "{", "}", 0, null, new m0(getProperTypeRelatedToStringify), 24, null);
    }

    public n0 d(lk5.l kotlinTypeRefiner) {
        kotlin.jvm.internal.o.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        LinkedHashSet linkedHashSet = this.f291189b;
        ArrayList arrayList = new ArrayList(ph5.d0.q(linkedHashSet, 10));
        Iterator it = linkedHashSet.iterator();
        boolean z16 = false;
        while (it.hasNext()) {
            arrayList.add(((o0) it.next()).y0(kotlinTypeRefiner));
            z16 = true;
        }
        n0 n0Var = null;
        if (z16) {
            o0 o0Var = this.f291188a;
            n0Var = new n0(new n0(arrayList).f291189b, o0Var != null ? o0Var.y0(kotlinTypeRefiner) : null);
        }
        return n0Var == null ? this : n0Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof n0) {
            return kotlin.jvm.internal.o.b(this.f291189b, ((n0) obj).f291189b);
        }
        return false;
    }

    @Override // kk5.c2
    public List getParameters() {
        return ph5.p0.f327427d;
    }

    @Override // kk5.c2
    public qi5.o h() {
        qi5.o oVarH = ((o0) this.f291189b.iterator().next()).w0().h();
        kotlin.jvm.internal.o.f(oVarH, "getBuiltIns(...)");
        return oVarH;
    }

    public int hashCode() {
        return this.f291190c;
    }

    @Override // kk5.c2
    public ti5.j i() {
        return null;
    }

    @Override // kk5.c2
    public boolean j() {
        return false;
    }

    public String toString() {
        return c(l0.f291180d);
    }

    public n0(Collection collection, o0 o0Var) {
        this(collection);
        this.f291188a = o0Var;
    }
}
