package com.google.protobuf;

/* loaded from: classes14.dex */
public final class s2 extends q5 implements r8 {

    /* renamed from: d */
    public int f27102d;

    /* renamed from: e */
    public Object f27103e;

    /* renamed from: f */
    public w2 f27104f;

    /* renamed from: g */
    public t9 f27105g;

    public s2(o0 o0Var) {
        super(null);
        this.f27103e = "";
        maybeForceBuilderInitialization();
    }

    @Override // com.google.protobuf.j8
    public j8 addRepeatedField(b4 b4Var, Object obj) {
        addRepeatedField(b4Var, obj);
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public k8 build() {
        t2 t2VarBuildPartial = buildPartial();
        if (t2VarBuildPartial.isInitialized()) {
            return t2VarBuildPartial;
        }
        throw a.newUninitializedMessageException((k8) t2VarBuildPartial);
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    /* renamed from: c */
    public t2 buildPartial() {
        t2 t2Var = new t2(this, null);
        int i16 = this.f27102d;
        int i17 = (i16 & 1) != 0 ? 1 : 0;
        t2Var.f27153e = this.f27103e;
        if ((i16 & 2) != 0) {
            t9 t9Var = this.f27105g;
            if (t9Var == null) {
                t2Var.f27154f = this.f27104f;
            } else {
                t2Var.f27154f = (w2) t9Var.b();
            }
            i17 |= 2;
        }
        t2Var.f27152d = i17;
        onBuilt();
        return t2Var;
    }

    public Object clone() {
        return (s2) m97clone();
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.protobuf.s2 d(com.google.protobuf.d0 r2, com.google.protobuf.t4 r3) throws java.lang.Throwable {
        /*
            r1 = this;
            com.google.protobuf.e9 r0 = com.google.protobuf.t2.f27151i     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            com.google.protobuf.r2 r0 = (com.google.protobuf.r2) r0     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            java.lang.Object r2 = r0.parsePartialFrom(r2, r3)     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            com.google.protobuf.t2 r2 = (com.google.protobuf.t2) r2     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            r1.e(r2)
            return r1
        Le:
            r2 = move-exception
            goto L1c
        L10:
            r2 = move-exception
            com.google.protobuf.o8 r3 = r2.f27355d     // Catch: java.lang.Throwable -> Le
            com.google.protobuf.t2 r3 = (com.google.protobuf.t2) r3     // Catch: java.lang.Throwable -> Le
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.s2.d(com.google.protobuf.d0, com.google.protobuf.t4):com.google.protobuf.s2");
    }

    public s2 e(t2 t2Var) {
        w2 w2Var;
        w2 w2Var2;
        if (t2Var == t2.f27150h) {
            return this;
        }
        if ((t2Var.f27152d & 1) != 0) {
            this.f27102d |= 1;
            this.f27103e = t2Var.f27153e;
            onChanged();
        }
        if (t2Var.g()) {
            w2 w2VarF = t2Var.f();
            t9 t9Var = this.f27105g;
            if (t9Var == null) {
                if ((this.f27102d & 2) == 0 || (w2Var = this.f27104f) == null || w2Var == (w2Var2 = w2.f27258g)) {
                    this.f27104f = w2VarF;
                } else {
                    v2 builder = w2Var2.toBuilder();
                    builder.l(w2Var);
                    builder.l(w2VarF);
                    this.f27104f = builder.buildPartial();
                }
                onChanged();
            } else {
                t9Var.g(w2VarF);
            }
            this.f27102d |= 2;
        }
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return t2.f27150h;
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return p3.f27010m;
    }

    @Override // com.google.protobuf.q5
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = p3.f27011n;
        j6Var.c(t2.class, s2.class);
        return j6Var;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.p8
    public final boolean isInitialized() {
        w2 w2Var;
        if ((this.f27102d & 2) != 0) {
            t9 t9Var = this.f27105g;
            if (t9Var == null) {
                w2Var = this.f27104f;
                if (w2Var == null) {
                    w2Var = w2.f27258g;
                }
            } else {
                w2Var = (w2) t9Var.e();
            }
            if (!w2Var.isInitialized()) {
                return false;
            }
        }
        return true;
    }

    public final void maybeForceBuilderInitialization() {
        t9 t9Var;
        w2 w2Var;
        if (l6.alwaysUseFieldBuilders && (t9Var = this.f27105g) == null) {
            if (t9Var == null) {
                w2Var = this.f27104f;
                if (w2Var == null) {
                    w2Var = w2.f27258g;
                }
            } else {
                w2Var = (w2) t9Var.e();
            }
            this.f27105g = new t9(w2Var, getParentForChildren(), isClean());
            this.f27104f = null;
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
        return (s2) m98mergeUnknownFields(waVar);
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
        return t2.f27150h;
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

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ j8 mergeFrom(d0 d0Var, t4 t4Var) throws Throwable {
        d(d0Var, t4Var);
        return this;
    }

    public s2(r5 r5Var, o0 o0Var) {
        super(r5Var);
        this.f27103e = "";
        maybeForceBuilderInitialization();
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public o8 build() {
        t2 t2VarBuildPartial = buildPartial();
        if (t2VarBuildPartial.isInitialized()) {
            return t2VarBuildPartial;
        }
        throw a.newUninitializedMessageException((k8) t2VarBuildPartial);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ n8 mergeFrom(d0 d0Var, t4 t4Var) throws Throwable {
        d(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public a mergeFrom(k8 k8Var) {
        if (k8Var instanceof t2) {
            e((t2) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public j8 mergeFrom(k8 k8Var) {
        if (k8Var instanceof t2) {
            e((t2) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }
}
