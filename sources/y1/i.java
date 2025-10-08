package y1;

/* loaded from: classes12.dex */
public final class i implements p2.d, p2.b {

    /* renamed from: d, reason: collision with root package name */
    public final di5.l f428651d;

    /* renamed from: e, reason: collision with root package name */
    public i f428652e;

    /* renamed from: f, reason: collision with root package name */
    public final k1.i f428653f;

    /* renamed from: g, reason: collision with root package name */
    public final k1.i f428654g;

    public i(di5.l onFocusEvent) {
        kotlin.jvm.internal.o.g(onFocusEvent, "onFocusEvent");
        this.f428651d = onFocusEvent;
        this.f428653f = new k1.i(new i[16], 0);
        this.f428654g = new k1.i(new p[16], 0);
    }

    @Override // p2.b
    public void N(p2.e scope) {
        kotlin.jvm.internal.o.g(scope, "scope");
        p2.f fVar = h.f428648a;
        i iVar = (i) scope.a(fVar);
        if (!kotlin.jvm.internal.o.b(iVar, this.f428652e)) {
            i iVar2 = this.f428652e;
            k1.i iVar3 = this.f428654g;
            if (iVar2 != null) {
                iVar2.f428653f.k(this);
                iVar2.f(iVar3);
            }
            this.f428652e = iVar;
            if (iVar != null) {
                iVar.f428653f.b(this);
                iVar.b(iVar3);
            }
        }
        this.f428652e = (i) scope.a(fVar);
    }

    public final void a(p focusModifier) {
        kotlin.jvm.internal.o.g(focusModifier, "focusModifier");
        this.f428654g.b(focusModifier);
        i iVar = this.f428652e;
        if (iVar != null) {
            iVar.a(focusModifier);
        }
    }

    public final void b(k1.i iVar) {
        k1.i iVar2 = this.f428654g;
        iVar2.d(iVar2.f285542f, iVar);
        i iVar3 = this.f428652e;
        if (iVar3 != null) {
            iVar3.b(iVar);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c() {
        /*
            r10 = this;
            k1.i r0 = r10.f428654g
            int r1 = r0.f285542f
            y1.j0 r2 = y1.j0.Inactive
            if (r1 == 0) goto L5c
            r3 = 0
            r4 = 1
            if (r1 == r4) goto L54
            r5 = 0
            if (r1 <= 0) goto L3f
            java.lang.Object[] r0 = r0.f285540d
            r6 = r5
        L12:
            r7 = r0[r3]
            y1.p r7 = (y1.p) r7
            y1.j0 r8 = r7.f428674f
            int r8 = r8.ordinal()
            if (r8 == 0) goto L35
            if (r8 == r4) goto L35
            r9 = 2
            if (r8 == r9) goto L35
            r9 = 3
            if (r8 == r9) goto L30
            r9 = 4
            if (r8 == r9) goto L35
            r7 = 5
            if (r8 == r7) goto L2d
            goto L38
        L2d:
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            goto L38
        L30:
            if (r5 != 0) goto L38
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            goto L38
        L35:
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            r6 = r7
        L38:
            int r3 = r3 + 1
            if (r3 < r1) goto L12
            r0 = r5
            r5 = r6
            goto L40
        L3f:
            r0 = r5
        L40:
            if (r5 == 0) goto L49
            y1.j0 r1 = r5.f428674f
            if (r1 != 0) goto L47
            goto L49
        L47:
            r2 = r1
            goto L5c
        L49:
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.o.b(r0, r1)
            if (r0 == 0) goto L5c
            y1.j0 r2 = y1.j0.Deactivated
            goto L5c
        L54:
            java.lang.Object[] r0 = r0.f285540d
            r0 = r0[r3]
            y1.p r0 = (y1.p) r0
            y1.j0 r2 = r0.f428674f
        L5c:
            di5.l r0 = r10.f428651d
            r0.invoke(r2)
            y1.i r0 = r10.f428652e
            if (r0 == 0) goto L68
            r0.c()
        L68:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: y1.i.c():void");
    }

    public final void d(p focusModifier) {
        kotlin.jvm.internal.o.g(focusModifier, "focusModifier");
        this.f428654g.k(focusModifier);
        i iVar = this.f428652e;
        if (iVar != null) {
            iVar.d(focusModifier);
        }
    }

    public final void f(k1.i iVar) {
        this.f428654g.l(iVar);
        i iVar2 = this.f428652e;
        if (iVar2 != null) {
            iVar2.f(iVar);
        }
    }

    @Override // p2.d
    public p2.f getKey() {
        return h.f428648a;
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
