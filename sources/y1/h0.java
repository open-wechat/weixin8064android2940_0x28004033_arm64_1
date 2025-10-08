package y1;

/* loaded from: classes12.dex */
public final class h0 implements p2.b, p2.d {

    /* renamed from: d */
    public h0 f428649d;

    /* renamed from: e */
    public final k1.i f428650e;

    public h0(d0 focusRequester) {
        kotlin.jvm.internal.o.g(focusRequester, "focusRequester");
        this.f428650e = new k1.i(new p[16], 0);
        focusRequester.f428641a.b(this);
    }

    @Override // p2.b
    public void N(p2.e scope) {
        kotlin.jvm.internal.o.g(scope, "scope");
        h0 h0Var = (h0) scope.a(g0.f428647a);
        if (kotlin.jvm.internal.o.b(h0Var, this.f428649d)) {
            return;
        }
        h0 h0Var2 = this.f428649d;
        k1.i iVar = this.f428650e;
        if (h0Var2 != null) {
            h0Var2.d(iVar);
        }
        if (h0Var != null) {
            h0Var.b(iVar);
        }
        this.f428649d = h0Var;
    }

    public final void a(p focusModifier) {
        kotlin.jvm.internal.o.g(focusModifier, "focusModifier");
        this.f428650e.b(focusModifier);
        h0 h0Var = this.f428649d;
        if (h0Var != null) {
            h0Var.a(focusModifier);
        }
    }

    public final void b(k1.i newModifiers) {
        kotlin.jvm.internal.o.g(newModifiers, "newModifiers");
        k1.i iVar = this.f428650e;
        iVar.d(iVar.f285542f, newModifiers);
        h0 h0Var = this.f428649d;
        if (h0Var != null) {
            h0Var.b(newModifiers);
        }
    }

    public final void c(p focusModifier) {
        kotlin.jvm.internal.o.g(focusModifier, "focusModifier");
        this.f428650e.k(focusModifier);
        h0 h0Var = this.f428649d;
        if (h0Var != null) {
            h0Var.c(focusModifier);
        }
    }

    public final void d(k1.i removedModifiers) {
        kotlin.jvm.internal.o.g(removedModifiers, "removedModifiers");
        this.f428650e.l(removedModifiers);
        h0 h0Var = this.f428649d;
        if (h0Var != null) {
            h0Var.d(removedModifiers);
        }
    }

    @Override // p2.d
    public p2.f getKey() {
        return g0.f428647a;
    }

    @Override // p2.d
    public Object getValue() {
        return this;
    }

    @Override // v1.t
    public boolean m(di5.l predicate) {
        kotlin.jvm.internal.o.g(predicate, "predicate");
        return v1.r.a(this, predicate);
    }

    @Override // v1.t
    public v1.t p(v1.t other) {
        kotlin.jvm.internal.o.g(other, "other");
        return v1.q.a(this, other);
    }

    @Override // v1.t
    public Object w(Object obj, di5.p operation) {
        kotlin.jvm.internal.o.g(operation, "operation");
        return operation.invoke(this, obj);
    }

    @Override // v1.t
    public Object x(Object obj, di5.p operation) {
        kotlin.jvm.internal.o.g(operation, "operation");
        return operation.invoke(obj, this);
    }
}
