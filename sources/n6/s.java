package n6;

import j1.d4;
import j1.p4;
import j1.r4;
import j1.u2;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.p2;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.q3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;

/* loaded from: classes12.dex */
public final class s extends d2.c implements d4 {

    /* renamed from: i, reason: collision with root package name */
    public final x0 f309099i;

    /* renamed from: m, reason: collision with root package name */
    public x0 f309100m;

    /* renamed from: n, reason: collision with root package name */
    public q2 f309101n;

    /* renamed from: o, reason: collision with root package name */
    public final u2 f309102o;

    /* renamed from: p, reason: collision with root package name */
    public final u2 f309103p;

    /* renamed from: q, reason: collision with root package name */
    public final u2 f309104q;

    /* renamed from: r, reason: collision with root package name */
    public final u2 f309105r;

    /* renamed from: s, reason: collision with root package name */
    public e f309106s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f309107t;

    /* renamed from: u, reason: collision with root package name */
    public final u2 f309108u;

    /* renamed from: v, reason: collision with root package name */
    public final u2 f309109v;

    /* renamed from: w, reason: collision with root package name */
    public final u2 f309110w;

    public s(x0 parentScope, v6.j request, k6.j imageLoader) {
        kotlin.jvm.internal.o.g(parentScope, "parentScope");
        kotlin.jvm.internal.o.g(request, "request");
        kotlin.jvm.internal.o.g(imageLoader, "imageLoader");
        this.f309099i = parentScope;
        int i16 = z1.k.f441027d;
        this.f309102o = r4.c(new z1.k(z1.k.f441025b), null, 2, null);
        this.f309103p = r4.c(Float.valueOf(1.0f), null, 2, null);
        this.f309104q = r4.c(null, null, 2, null);
        this.f309105r = r4.c(null, null, 2, null);
        int i17 = e.f309075a;
        this.f309106s = d.f309074b;
        this.f309108u = r4.c(g.f309079a, null, 2, null);
        this.f309109v = r4.c(request, null, 2, null);
        this.f309110w = r4.c(imageLoader, null, 2, null);
    }

    @Override // j1.d4
    public void a() {
        if (this.f309107t) {
            return;
        }
        x0 x0Var = this.f309100m;
        if (x0Var != null) {
            y0.c(x0Var, null);
        }
        th5.l f7257e = this.f309099i.getF7257e();
        int i16 = q2.K0;
        x0 x0VarA = y0.a(f7257e.plus(new q3((q2) f7257e.get(p2.f293217d))));
        this.f309100m = x0VarA;
        kotlinx.coroutines.l.d(x0VarA, null, null, new q(this, null), 3, null);
    }

    @Override // d2.c
    public boolean b(float f16) {
        ((p4) this.f309103p).setValue(Float.valueOf(f16));
        return true;
    }

    @Override // j1.d4
    public void c() {
        d();
    }

    @Override // j1.d4
    public void d() {
        x0 x0Var = this.f309100m;
        if (x0Var != null) {
            y0.c(x0Var, null);
        }
        this.f309100m = null;
        q2 q2Var = this.f309101n;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        this.f309101n = null;
    }

    @Override // d2.c
    public boolean e(a2.z zVar) {
        ((p4) this.f309104q).setValue(zVar);
        return true;
    }

    @Override // d2.c
    public long h() {
        d2.c cVar = (d2.c) ((p4) this.f309105r).getValue();
        z1.k kVar = cVar == null ? null : new z1.k(cVar.h());
        return kVar == null ? z1.k.f441026c : kVar.f441028a;
    }

    @Override // d2.c
    public void i(c2.i iVar) {
        kotlin.jvm.internal.o.g(iVar, "<this>");
        long jA = iVar.a();
        ((p4) this.f309102o).setValue(new z1.k(jA));
        d2.c cVar = (d2.c) ((p4) this.f309105r).getValue();
        if (cVar == null) {
            return;
        }
        cVar.g(iVar, iVar.a(), ((Number) ((p4) this.f309103p).getValue()).floatValue(), (a2.z) ((p4) this.f309104q).getValue());
    }
}
