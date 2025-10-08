package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class y2 extends q5 implements r8 {

    /* renamed from: d, reason: collision with root package name */
    public int f27336d;

    /* renamed from: e, reason: collision with root package name */
    public Object f27337e;

    /* renamed from: f, reason: collision with root package name */
    public List f27338f;

    /* renamed from: g, reason: collision with root package name */
    public p9 f27339g;

    /* renamed from: h, reason: collision with root package name */
    public c3 f27340h;

    /* renamed from: i, reason: collision with root package name */
    public t9 f27341i;

    public y2(o0 o0Var) {
        super(null);
        this.f27337e = "";
        this.f27338f = Collections.emptyList();
        maybeForceBuilderInitialization();
    }

    @Override // com.google.protobuf.j8
    public j8 addRepeatedField(b4 b4Var, Object obj) {
        addRepeatedField(b4Var, obj);
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public k8 build() {
        z2 z2VarBuildPartial = buildPartial();
        if (z2VarBuildPartial.isInitialized()) {
            return z2VarBuildPartial;
        }
        throw a.newUninitializedMessageException((k8) z2VarBuildPartial);
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public z2 buildPartial() {
        z2 z2Var = new z2(this, null);
        int i16 = this.f27336d;
        int i17 = (i16 & 1) != 0 ? 1 : 0;
        z2Var.f27388e = this.f27337e;
        p9 p9Var = this.f27339g;
        if (p9Var == null) {
            if ((this.f27336d & 2) != 0) {
                this.f27338f = Collections.unmodifiableList(this.f27338f);
                this.f27336d &= -3;
            }
            z2Var.f27389f = this.f27338f;
        } else {
            z2Var.f27389f = p9Var.g();
        }
        if ((i16 & 4) != 0) {
            t9 t9Var = this.f27341i;
            if (t9Var == null) {
                z2Var.f27390g = this.f27340h;
            } else {
                z2Var.f27390g = (c3) t9Var.b();
            }
            i17 |= 2;
        }
        z2Var.f27387d = i17;
        onBuilt();
        return z2Var;
    }

    public Object clone() {
        return (y2) m65clone();
    }

    public final p9 d() {
        if (this.f27339g == null) {
            this.f27339g = new p9(this.f27338f, (this.f27336d & 2) != 0, getParentForChildren(), isClean());
            this.f27338f = null;
        }
        return this.f27339g;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.protobuf.y2 e(com.google.protobuf.d0 r2, com.google.protobuf.t4 r3) throws java.lang.Throwable {
        /*
            r1 = this;
            com.google.protobuf.e9 r0 = com.google.protobuf.z2.f27386m     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            com.google.protobuf.x2 r0 = (com.google.protobuf.x2) r0     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            java.lang.Object r2 = r0.parsePartialFrom(r2, r3)     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            com.google.protobuf.z2 r2 = (com.google.protobuf.z2) r2     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            r1.f(r2)
            return r1
        Le:
            r2 = move-exception
            goto L1c
        L10:
            r2 = move-exception
            com.google.protobuf.o8 r3 = r2.f27355d     // Catch: java.lang.Throwable -> Le
            com.google.protobuf.z2 r3 = (com.google.protobuf.z2) r3     // Catch: java.lang.Throwable -> Le
            java.io.IOException r2 = r2.j()     // Catch: java.lang.Throwable -> L1a
            throw r2     // Catch: java.lang.Throwable -> L1a
        L1a:
            r2 = move-exception
            goto L1d
        L1c:
            r3 = 0
        L1d:
            if (r3 == 0) goto L22
            r1.f(r3)
        L22:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.y2.e(com.google.protobuf.d0, com.google.protobuf.t4):com.google.protobuf.y2");
    }

    public y2 f(z2 z2Var) {
        c3 c3Var;
        c3 c3Var2;
        if (z2Var == z2.f27385i) {
            return this;
        }
        if ((z2Var.f27387d & 1) != 0) {
            this.f27336d |= 1;
            this.f27337e = z2Var.f27388e;
            onChanged();
        }
        if (this.f27339g == null) {
            if (!z2Var.f27389f.isEmpty()) {
                if (this.f27338f.isEmpty()) {
                    this.f27338f = z2Var.f27389f;
                    this.f27336d &= -3;
                } else {
                    if ((this.f27336d & 2) == 0) {
                        this.f27338f = new ArrayList(this.f27338f);
                        this.f27336d |= 2;
                    }
                    this.f27338f.addAll(z2Var.f27389f);
                }
                onChanged();
            }
        } else if (!z2Var.f27389f.isEmpty()) {
            if (this.f27339g.p()) {
                this.f27339g.f27025a = null;
                this.f27339g = null;
                this.f27338f = z2Var.f27389f;
                this.f27336d &= -3;
                this.f27339g = l6.alwaysUseFieldBuilders ? d() : null;
            } else {
                this.f27339g.b(z2Var.f27389f);
            }
        }
        if (z2Var.g()) {
            c3 c3VarF = z2Var.f();
            t9 t9Var = this.f27341i;
            if (t9Var == null) {
                if ((this.f27336d & 4) == 0 || (c3Var = this.f27340h) == null || c3Var == (c3Var2 = c3.f26583i)) {
                    this.f27340h = c3VarF;
                } else {
                    b3 builder = c3Var2.toBuilder();
                    builder.l(c3Var);
                    builder.l(c3VarF);
                    this.f27340h = builder.buildPartial();
                }
                onChanged();
            } else {
                t9Var.g(c3VarF);
            }
            this.f27336d |= 4;
        }
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return z2.f27385i;
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return p3.f27018u;
    }

    @Override // com.google.protobuf.q5
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = p3.f27019v;
        j6Var.c(z2.class, y2.class);
        return j6Var;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.p8
    public final boolean isInitialized() {
        c3 c3Var;
        int i16 = 0;
        while (true) {
            p9 p9Var = this.f27339g;
            if (i16 >= (p9Var == null ? this.f27338f.size() : p9Var.l())) {
                if ((this.f27336d & 4) != 0) {
                    t9 t9Var = this.f27341i;
                    if (t9Var == null) {
                        c3Var = this.f27340h;
                        if (c3Var == null) {
                            c3Var = c3.f26583i;
                        }
                    } else {
                        c3Var = (c3) t9Var.e();
                    }
                    if (!c3Var.isInitialized()) {
                        return false;
                    }
                }
                return true;
            }
            p9 p9Var2 = this.f27339g;
            if (!(p9Var2 == null ? (m2) this.f27338f.get(i16) : (m2) p9Var2.m(i16, false)).isInitialized()) {
                return false;
            }
            i16++;
        }
    }

    public final void maybeForceBuilderInitialization() {
        c3 c3Var;
        if (l6.alwaysUseFieldBuilders) {
            d();
            t9 t9Var = this.f27341i;
            if (t9Var == null) {
                if (t9Var == null) {
                    c3Var = this.f27340h;
                    if (c3Var == null) {
                        c3Var = c3.f26583i;
                    }
                } else {
                    c3Var = (c3) t9Var.e();
                }
                this.f27341i = new t9(c3Var, getParentForChildren(), isClean());
                this.f27340h = null;
            }
        }
    }

    @Override // com.google.protobuf.a, com.google.protobuf.e, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ a mergeFrom(d0 d0Var, t4 t4Var) throws Throwable {
        e(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a
    /* renamed from: mergeUnknownFields */
    public a m66mergeUnknownFields(wa waVar) {
        return (y2) m66mergeUnknownFields(waVar);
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
        return z2.f27385i;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.e, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ e mergeFrom(d0 d0Var, t4 t4Var) throws Throwable {
        e(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.j8
    public j8 setUnknownFields(wa waVar) {
        super.setUnknownFields(waVar);
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ j8 mergeFrom(d0 d0Var, t4 t4Var) throws Throwable {
        e(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public o8 build() {
        z2 z2VarBuildPartial = buildPartial();
        if (z2VarBuildPartial.isInitialized()) {
            return z2VarBuildPartial;
        }
        throw a.newUninitializedMessageException((k8) z2VarBuildPartial);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ n8 mergeFrom(d0 d0Var, t4 t4Var) throws Throwable {
        e(d0Var, t4Var);
        return this;
    }

    public y2(r5 r5Var, o0 o0Var) {
        super(r5Var);
        this.f27337e = "";
        this.f27338f = Collections.emptyList();
        maybeForceBuilderInitialization();
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public a mergeFrom(k8 k8Var) {
        if (k8Var instanceof z2) {
            f((z2) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public j8 mergeFrom(k8 k8Var) {
        if (k8Var instanceof z2) {
            f((z2) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }
}
