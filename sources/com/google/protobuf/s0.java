package com.google.protobuf;

/* loaded from: classes14.dex */
public final class s0 extends q5 implements r8 {

    /* renamed from: d */
    public int f27092d;

    /* renamed from: e */
    public int f27093e;

    /* renamed from: f */
    public int f27094f;

    /* renamed from: g */
    public p1 f27095g;

    /* renamed from: h */
    public t9 f27096h;

    public s0(o0 o0Var) {
        super(null);
        maybeForceBuilderInitialization();
    }

    @Override // com.google.protobuf.j8
    public j8 addRepeatedField(b4 b4Var, Object obj) {
        addRepeatedField(b4Var, obj);
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public k8 build() {
        t0 t0VarBuildPartial = buildPartial();
        if (t0VarBuildPartial.isInitialized()) {
            return t0VarBuildPartial;
        }
        throw a.newUninitializedMessageException((k8) t0VarBuildPartial);
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    /* renamed from: c */
    public t0 buildPartial() {
        int i16;
        t0 t0Var = new t0(this, null);
        int i17 = this.f27092d;
        if ((i17 & 1) != 0) {
            t0Var.f27126e = this.f27093e;
            i16 = 1;
        } else {
            i16 = 0;
        }
        if ((i17 & 2) != 0) {
            t0Var.f27127f = this.f27094f;
            i16 |= 2;
        }
        if ((i17 & 4) != 0) {
            t9 t9Var = this.f27096h;
            if (t9Var == null) {
                t0Var.f27128g = this.f27095g;
            } else {
                t0Var.f27128g = (p1) t9Var.b();
            }
            i16 |= 4;
        }
        t0Var.f27125d = i16;
        onBuilt();
        return t0Var;
    }

    public Object clone() {
        return (s0) m97clone();
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.protobuf.s0 d(com.google.protobuf.d0 r2, com.google.protobuf.t4 r3) throws java.lang.Throwable {
        /*
            r1 = this;
            com.google.protobuf.e9 r0 = com.google.protobuf.t0.f27124m     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            com.google.protobuf.r0 r0 = (com.google.protobuf.r0) r0     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            java.lang.Object r2 = r0.parsePartialFrom(r2, r3)     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            com.google.protobuf.t0 r2 = (com.google.protobuf.t0) r2     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            r1.e(r2)
            return r1
        Le:
            r2 = move-exception
            goto L1c
        L10:
            r2 = move-exception
            com.google.protobuf.o8 r3 = r2.f27355d     // Catch: java.lang.Throwable -> Le
            com.google.protobuf.t0 r3 = (com.google.protobuf.t0) r3     // Catch: java.lang.Throwable -> Le
            java.io.IOException r2 = r2.j()     // Catch: java.lang.Throwable -> L1a
            throw r2     // Catch: java.lang.Throwable -> L1a
        L1a:
            r2 = move-exception
            goto L1d
        L1c:
            r3 = 0
        L1d:
            if (r3 == 0) goto L22
            r1.e(r3)
        L22:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.s0.d(com.google.protobuf.d0, com.google.protobuf.t4):com.google.protobuf.s0");
    }

    public s0 e(t0 t0Var) {
        p1 p1Var;
        p1 p1Var2;
        if (t0Var == t0.f27123i) {
            return this;
        }
        if ((t0Var.f27125d & 1) != 0) {
            int i16 = t0Var.f27126e;
            this.f27092d |= 1;
            this.f27093e = i16;
            onChanged();
        }
        if ((t0Var.f27125d & 2) != 0) {
            int i17 = t0Var.f27127f;
            this.f27092d |= 2;
            this.f27094f = i17;
            onChanged();
        }
        if (t0Var.g()) {
            p1 p1VarF = t0Var.f();
            t9 t9Var = this.f27096h;
            if (t9Var == null) {
                if ((this.f27092d & 4) == 0 || (p1Var = this.f27095g) == null || p1Var == (p1Var2 = p1.f26988g)) {
                    this.f27095g = p1VarF;
                } else {
                    o1 builder = p1Var2.toBuilder();
                    builder.l(p1Var);
                    builder.l(p1VarF);
                    this.f27095g = builder.buildPartial();
                }
                onChanged();
            } else {
                t9Var.g(p1VarF);
            }
            this.f27092d |= 4;
        }
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return t0.f27123i;
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return p3.f27002e;
    }

    @Override // com.google.protobuf.q5
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = p3.f27003f;
        j6Var.c(t0.class, s0.class);
        return j6Var;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.p8
    public final boolean isInitialized() {
        p1 p1Var;
        if ((this.f27092d & 4) != 0) {
            t9 t9Var = this.f27096h;
            if (t9Var == null) {
                p1Var = this.f27095g;
                if (p1Var == null) {
                    p1Var = p1.f26988g;
                }
            } else {
                p1Var = (p1) t9Var.e();
            }
            if (!p1Var.isInitialized()) {
                return false;
            }
        }
        return true;
    }

    public final void maybeForceBuilderInitialization() {
        t9 t9Var;
        p1 p1Var;
        if (l6.alwaysUseFieldBuilders && (t9Var = this.f27096h) == null) {
            if (t9Var == null) {
                p1Var = this.f27095g;
                if (p1Var == null) {
                    p1Var = p1.f26988g;
                }
            } else {
                p1Var = (p1) t9Var.e();
            }
            this.f27096h = new t9(p1Var, getParentForChildren(), isClean());
            this.f27095g = null;
        }
    }

    @Override // com.google.protobuf.a, com.google.protobuf.e, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ a mergeFrom(d0 d0Var, t4 t4Var) throws Throwable {
        d(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a
    /* renamed from: mergeUnknownFields */
    public a m98mergeUnknownFields(wa waVar) {
        return (s0) m98mergeUnknownFields(waVar);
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
        return t0.f27123i;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.e, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ e mergeFrom(d0 d0Var, t4 t4Var) throws Throwable {
        d(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.j8
    public j8 setUnknownFields(wa waVar) {
        super.setUnknownFields(waVar);
        return this;
    }

    public s0(r5 r5Var, o0 o0Var) {
        super(r5Var);
        maybeForceBuilderInitialization();
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ j8 mergeFrom(d0 d0Var, t4 t4Var) throws Throwable {
        d(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public o8 build() {
        t0 t0VarBuildPartial = buildPartial();
        if (t0VarBuildPartial.isInitialized()) {
            return t0VarBuildPartial;
        }
        throw a.newUninitializedMessageException((k8) t0VarBuildPartial);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ n8 mergeFrom(d0 d0Var, t4 t4Var) throws Throwable {
        d(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public a mergeFrom(k8 k8Var) {
        if (k8Var instanceof t0) {
            e((t0) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public j8 mergeFrom(k8 k8Var) {
        if (k8Var instanceof t0) {
            e((t0) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }
}
