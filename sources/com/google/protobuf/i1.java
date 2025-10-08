package com.google.protobuf;

/* loaded from: classes14.dex */
public final class i1 extends q5 implements r8 {

    /* renamed from: d, reason: collision with root package name */
    public int f26791d;

    /* renamed from: e, reason: collision with root package name */
    public Object f26792e;

    /* renamed from: f, reason: collision with root package name */
    public int f26793f;

    /* renamed from: g, reason: collision with root package name */
    public m1 f26794g;

    /* renamed from: h, reason: collision with root package name */
    public t9 f26795h;

    public i1(o0 o0Var) {
        super(null);
        this.f26792e = "";
        maybeForceBuilderInitialization();
    }

    @Override // com.google.protobuf.j8
    public j8 addRepeatedField(b4 b4Var, Object obj) {
        addRepeatedField(b4Var, obj);
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public k8 build() {
        j1 j1VarBuildPartial = buildPartial();
        if (j1VarBuildPartial.isInitialized()) {
            return j1VarBuildPartial;
        }
        throw a.newUninitializedMessageException((k8) j1VarBuildPartial);
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public j1 buildPartial() {
        j1 j1Var = new j1(this, null);
        int i16 = this.f26791d;
        int i17 = (i16 & 1) != 0 ? 1 : 0;
        j1Var.f26835e = this.f26792e;
        if ((i16 & 2) != 0) {
            j1Var.f26836f = this.f26793f;
            i17 |= 2;
        }
        if ((i16 & 4) != 0) {
            t9 t9Var = this.f26795h;
            if (t9Var == null) {
                j1Var.f26837g = this.f26794g;
            } else {
                j1Var.f26837g = (m1) t9Var.b();
            }
            i17 |= 4;
        }
        j1Var.f26834d = i17;
        onBuilt();
        return j1Var;
    }

    public Object clone() {
        return (i1) m65clone();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.protobuf.i1 d(com.google.protobuf.d0 r2, com.google.protobuf.t4 r3) throws java.lang.Throwable {
        /*
            r1 = this;
            com.google.protobuf.e9 r0 = com.google.protobuf.j1.f26833m     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            com.google.protobuf.h1 r0 = (com.google.protobuf.h1) r0     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            java.lang.Object r2 = r0.parsePartialFrom(r2, r3)     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            com.google.protobuf.j1 r2 = (com.google.protobuf.j1) r2     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            r1.e(r2)
            return r1
        Le:
            r2 = move-exception
            goto L1c
        L10:
            r2 = move-exception
            com.google.protobuf.o8 r3 = r2.f27355d     // Catch: java.lang.Throwable -> Le
            com.google.protobuf.j1 r3 = (com.google.protobuf.j1) r3     // Catch: java.lang.Throwable -> Le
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.i1.d(com.google.protobuf.d0, com.google.protobuf.t4):com.google.protobuf.i1");
    }

    public i1 e(j1 j1Var) {
        m1 m1Var;
        m1 m1Var2;
        if (j1Var == j1.f26832i) {
            return this;
        }
        if ((j1Var.f26834d & 1) != 0) {
            this.f26791d |= 1;
            this.f26792e = j1Var.f26835e;
            onChanged();
        }
        if ((j1Var.f26834d & 2) != 0) {
            int i16 = j1Var.f26836f;
            this.f26791d |= 2;
            this.f26793f = i16;
            onChanged();
        }
        if (j1Var.g()) {
            m1 m1VarF = j1Var.f();
            t9 t9Var = this.f26795h;
            if (t9Var == null) {
                if ((this.f26791d & 4) == 0 || (m1Var = this.f26794g) == null || m1Var == (m1Var2 = m1.f26924i)) {
                    this.f26794g = m1VarF;
                } else {
                    l1 builder = m1Var2.toBuilder();
                    builder.l(m1Var);
                    builder.l(m1VarF);
                    this.f26794g = builder.buildPartial();
                }
                onChanged();
            } else {
                t9Var.g(m1VarF);
            }
            this.f26791d |= 4;
        }
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return j1.f26832i;
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return p3.f27016s;
    }

    @Override // com.google.protobuf.q5
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = p3.f27017t;
        j6Var.c(j1.class, i1.class);
        return j6Var;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.p8
    public final boolean isInitialized() {
        m1 m1Var;
        if ((this.f26791d & 4) != 0) {
            t9 t9Var = this.f26795h;
            if (t9Var == null) {
                m1Var = this.f26794g;
                if (m1Var == null) {
                    m1Var = m1.f26924i;
                }
            } else {
                m1Var = (m1) t9Var.e();
            }
            if (!m1Var.isInitialized()) {
                return false;
            }
        }
        return true;
    }

    public final void maybeForceBuilderInitialization() {
        t9 t9Var;
        m1 m1Var;
        if (l6.alwaysUseFieldBuilders && (t9Var = this.f26795h) == null) {
            if (t9Var == null) {
                m1Var = this.f26794g;
                if (m1Var == null) {
                    m1Var = m1.f26924i;
                }
            } else {
                m1Var = (m1) t9Var.e();
            }
            this.f26795h = new t9(m1Var, getParentForChildren(), isClean());
            this.f26794g = null;
        }
    }

    @Override // com.google.protobuf.a, com.google.protobuf.e, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ a mergeFrom(d0 d0Var, t4 t4Var) throws Throwable {
        d(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a
    /* renamed from: mergeUnknownFields */
    public a m66mergeUnknownFields(wa waVar) {
        return (i1) m66mergeUnknownFields(waVar);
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
        return j1.f26832i;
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

    public i1(r5 r5Var, o0 o0Var) {
        super(r5Var);
        this.f26792e = "";
        maybeForceBuilderInitialization();
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public o8 build() {
        j1 j1VarBuildPartial = buildPartial();
        if (j1VarBuildPartial.isInitialized()) {
            return j1VarBuildPartial;
        }
        throw a.newUninitializedMessageException((k8) j1VarBuildPartial);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ n8 mergeFrom(d0 d0Var, t4 t4Var) throws Throwable {
        d(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public a mergeFrom(k8 k8Var) {
        if (k8Var instanceof j1) {
            e((j1) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public j8 mergeFrom(k8 k8Var) {
        if (k8Var instanceof j1) {
            e((j1) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }
}
