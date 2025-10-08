package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class z0 extends q5 implements r8 {

    /* renamed from: d, reason: collision with root package name */
    public int f27365d;

    /* renamed from: e, reason: collision with root package name */
    public Object f27366e;

    /* renamed from: f, reason: collision with root package name */
    public List f27367f;

    /* renamed from: g, reason: collision with root package name */
    public p9 f27368g;

    /* renamed from: h, reason: collision with root package name */
    public g1 f27369h;

    /* renamed from: i, reason: collision with root package name */
    public t9 f27370i;

    /* renamed from: m, reason: collision with root package name */
    public List f27371m;

    /* renamed from: n, reason: collision with root package name */
    public p9 f27372n;

    /* renamed from: o, reason: collision with root package name */
    public g7 f27373o;

    public z0(o0 o0Var) {
        super(null);
        this.f27366e = "";
        this.f27367f = Collections.emptyList();
        this.f27371m = Collections.emptyList();
        this.f27373o = f7.f26702f;
        maybeForceBuilderInitialization();
    }

    @Override // com.google.protobuf.j8
    public j8 addRepeatedField(b4 b4Var, Object obj) {
        addRepeatedField(b4Var, obj);
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public k8 build() {
        d1 d1VarBuildPartial = buildPartial();
        if (d1VarBuildPartial.isInitialized()) {
            return d1VarBuildPartial;
        }
        throw a.newUninitializedMessageException((k8) d1VarBuildPartial);
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public d1 buildPartial() {
        d1 d1Var = new d1(this, null);
        int i16 = this.f27365d;
        int i17 = (i16 & 1) != 0 ? 1 : 0;
        d1Var.f26614e = this.f27366e;
        p9 p9Var = this.f27368g;
        if (p9Var == null) {
            if ((this.f27365d & 2) != 0) {
                this.f27367f = Collections.unmodifiableList(this.f27367f);
                this.f27365d &= -3;
            }
            d1Var.f26615f = this.f27367f;
        } else {
            d1Var.f26615f = p9Var.g();
        }
        if ((i16 & 4) != 0) {
            t9 t9Var = this.f27370i;
            if (t9Var == null) {
                d1Var.f26616g = this.f27369h;
            } else {
                d1Var.f26616g = (g1) t9Var.b();
            }
            i17 |= 2;
        }
        p9 p9Var2 = this.f27372n;
        if (p9Var2 == null) {
            if ((this.f27365d & 8) != 0) {
                this.f27371m = Collections.unmodifiableList(this.f27371m);
                this.f27365d &= -9;
            }
            d1Var.f26617h = this.f27371m;
        } else {
            d1Var.f26617h = p9Var2.g();
        }
        if ((this.f27365d & 16) != 0) {
            this.f27373o = this.f27373o.b();
            this.f27365d &= -17;
        }
        d1Var.f26618i = this.f27373o;
        d1Var.f26613d = i17;
        onBuilt();
        return d1Var;
    }

    public Object clone() {
        return (z0) m65clone();
    }

    public final p9 d() {
        if (this.f27372n == null) {
            this.f27372n = new p9(this.f27371m, (this.f27365d & 8) != 0, getParentForChildren(), isClean());
            this.f27371m = null;
        }
        return this.f27372n;
    }

    public final p9 e() {
        if (this.f27368g == null) {
            this.f27368g = new p9(this.f27367f, (this.f27365d & 2) != 0, getParentForChildren(), isClean());
            this.f27367f = null;
        }
        return this.f27368g;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.protobuf.z0 f(com.google.protobuf.d0 r2, com.google.protobuf.t4 r3) throws java.lang.Throwable {
        /*
            r1 = this;
            com.google.protobuf.e9 r0 = com.google.protobuf.d1.f26612o     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            com.google.protobuf.y0 r0 = (com.google.protobuf.y0) r0     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            java.lang.Object r2 = r0.parsePartialFrom(r2, r3)     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            com.google.protobuf.d1 r2 = (com.google.protobuf.d1) r2     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            r1.g(r2)
            return r1
        Le:
            r2 = move-exception
            goto L1c
        L10:
            r2 = move-exception
            com.google.protobuf.o8 r3 = r2.f27355d     // Catch: java.lang.Throwable -> Le
            com.google.protobuf.d1 r3 = (com.google.protobuf.d1) r3     // Catch: java.lang.Throwable -> Le
            java.io.IOException r2 = r2.j()     // Catch: java.lang.Throwable -> L1a
            throw r2     // Catch: java.lang.Throwable -> L1a
        L1a:
            r2 = move-exception
            goto L1d
        L1c:
            r3 = 0
        L1d:
            if (r3 == 0) goto L22
            r1.g(r3)
        L22:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.z0.f(com.google.protobuf.d0, com.google.protobuf.t4):com.google.protobuf.z0");
    }

    public z0 g(d1 d1Var) {
        g1 g1Var;
        g1 g1Var2;
        if (d1Var == d1.f26611n) {
            return this;
        }
        if ((d1Var.f26613d & 1) != 0) {
            this.f27365d |= 1;
            this.f27366e = d1Var.f26614e;
            onChanged();
        }
        if (this.f27368g == null) {
            if (!d1Var.f26615f.isEmpty()) {
                if (this.f27367f.isEmpty()) {
                    this.f27367f = d1Var.f26615f;
                    this.f27365d &= -3;
                } else {
                    if ((this.f27365d & 2) == 0) {
                        this.f27367f = new ArrayList(this.f27367f);
                        this.f27365d |= 2;
                    }
                    this.f27367f.addAll(d1Var.f26615f);
                }
                onChanged();
            }
        } else if (!d1Var.f26615f.isEmpty()) {
            if (this.f27368g.p()) {
                this.f27368g.f27025a = null;
                this.f27368g = null;
                this.f27367f = d1Var.f26615f;
                this.f27365d &= -3;
                this.f27368g = l6.alwaysUseFieldBuilders ? e() : null;
            } else {
                this.f27368g.b(d1Var.f26615f);
            }
        }
        if (d1Var.g()) {
            g1 g1VarF = d1Var.f();
            t9 t9Var = this.f27370i;
            if (t9Var == null) {
                if ((this.f27365d & 4) == 0 || (g1Var = this.f27369h) == null || g1Var == (g1Var2 = g1.f26711m)) {
                    this.f27369h = g1VarF;
                } else {
                    f1 builder = g1Var2.toBuilder();
                    builder.l(g1Var);
                    builder.l(g1VarF);
                    this.f27369h = builder.buildPartial();
                }
                onChanged();
            } else {
                t9Var.g(g1VarF);
            }
            this.f27365d |= 4;
        }
        if (this.f27372n == null) {
            if (!d1Var.f26617h.isEmpty()) {
                if (this.f27371m.isEmpty()) {
                    this.f27371m = d1Var.f26617h;
                    this.f27365d &= -9;
                } else {
                    if ((this.f27365d & 8) == 0) {
                        this.f27371m = new ArrayList(this.f27371m);
                        this.f27365d |= 8;
                    }
                    this.f27371m.addAll(d1Var.f26617h);
                }
                onChanged();
            }
        } else if (!d1Var.f26617h.isEmpty()) {
            if (this.f27372n.p()) {
                this.f27372n.f27025a = null;
                this.f27372n = null;
                this.f27371m = d1Var.f26617h;
                this.f27365d &= -9;
                this.f27372n = l6.alwaysUseFieldBuilders ? d() : null;
            } else {
                this.f27372n.b(d1Var.f26617h);
            }
        }
        if (!d1Var.f26618i.isEmpty()) {
            if (this.f27373o.isEmpty()) {
                this.f27373o = d1Var.f26618i;
                this.f27365d &= -17;
            } else {
                if ((this.f27365d & 16) == 0) {
                    this.f27373o = new f7(this.f27373o);
                    this.f27365d |= 16;
                }
                this.f27373o.addAll(d1Var.f26618i);
            }
            onChanged();
        }
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return d1.f26611n;
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return p3.f27012o;
    }

    @Override // com.google.protobuf.q5
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = p3.f27013p;
        j6Var.c(d1.class, z0.class);
        return j6Var;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.p8
    public final boolean isInitialized() {
        g1 g1Var;
        int i16 = 0;
        while (true) {
            p9 p9Var = this.f27368g;
            if (i16 >= (p9Var == null ? this.f27367f.size() : p9Var.l())) {
                if ((this.f27365d & 4) != 0) {
                    t9 t9Var = this.f27370i;
                    if (t9Var == null) {
                        g1Var = this.f27369h;
                        if (g1Var == null) {
                            g1Var = g1.f26711m;
                        }
                    } else {
                        g1Var = (g1) t9Var.e();
                    }
                    if (!g1Var.isInitialized()) {
                        return false;
                    }
                }
                return true;
            }
            p9 p9Var2 = this.f27368g;
            if (!(p9Var2 == null ? (j1) this.f27367f.get(i16) : (j1) p9Var2.m(i16, false)).isInitialized()) {
                return false;
            }
            i16++;
        }
    }

    public final void maybeForceBuilderInitialization() {
        g1 g1Var;
        if (l6.alwaysUseFieldBuilders) {
            e();
            t9 t9Var = this.f27370i;
            if (t9Var == null) {
                if (t9Var == null) {
                    g1Var = this.f27369h;
                    if (g1Var == null) {
                        g1Var = g1.f26711m;
                    }
                } else {
                    g1Var = (g1) t9Var.e();
                }
                this.f27370i = new t9(g1Var, getParentForChildren(), isClean());
                this.f27369h = null;
            }
            d();
        }
    }

    @Override // com.google.protobuf.a, com.google.protobuf.e, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ a mergeFrom(d0 d0Var, t4 t4Var) throws Throwable {
        f(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a
    /* renamed from: mergeUnknownFields */
    public a m66mergeUnknownFields(wa waVar) {
        return (z0) m66mergeUnknownFields(waVar);
    }

    @Override // com.google.protobuf.j8
    public j8 setField(b4 b4Var, Object obj) {
        setField(b4Var, obj);
        return this;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.j8
    public q5 setUnknownFields(wa waVar) {
        super.setUnknownFields(waVar);
        return this;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return d1.f26611n;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.e, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ e mergeFrom(d0 d0Var, t4 t4Var) throws Throwable {
        f(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.j8
    public j8 setUnknownFields(wa waVar) {
        super.setUnknownFields(waVar);
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ j8 mergeFrom(d0 d0Var, t4 t4Var) throws Throwable {
        f(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public o8 build() {
        d1 d1VarBuildPartial = buildPartial();
        if (d1VarBuildPartial.isInitialized()) {
            return d1VarBuildPartial;
        }
        throw a.newUninitializedMessageException((k8) d1VarBuildPartial);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ n8 mergeFrom(d0 d0Var, t4 t4Var) throws Throwable {
        f(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public a mergeFrom(k8 k8Var) {
        if (k8Var instanceof d1) {
            g((d1) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }

    public z0(r5 r5Var, o0 o0Var) {
        super(r5Var);
        this.f27366e = "";
        this.f27367f = Collections.emptyList();
        this.f27371m = Collections.emptyList();
        this.f27373o = f7.f26702f;
        maybeForceBuilderInitialization();
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public j8 mergeFrom(k8 k8Var) {
        if (k8Var instanceof d1) {
            g((d1) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }
}
