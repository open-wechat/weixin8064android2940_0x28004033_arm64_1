package com.google.protobuf;

/* loaded from: classes14.dex */
public final class l2 extends q5 implements r8 {

    /* renamed from: d, reason: collision with root package name */
    public int f26894d;

    /* renamed from: e, reason: collision with root package name */
    public Object f26895e;

    /* renamed from: f, reason: collision with root package name */
    public Object f26896f;

    /* renamed from: g, reason: collision with root package name */
    public Object f26897g;

    /* renamed from: h, reason: collision with root package name */
    public q2 f26898h;

    /* renamed from: i, reason: collision with root package name */
    public t9 f26899i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f26900m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f26901n;

    public l2(o0 o0Var) {
        super(null);
        this.f26895e = "";
        this.f26896f = "";
        this.f26897g = "";
        maybeForceBuilderInitialization();
    }

    @Override // com.google.protobuf.j8
    public j8 addRepeatedField(b4 b4Var, Object obj) {
        addRepeatedField(b4Var, obj);
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public k8 build() {
        m2 m2VarBuildPartial = buildPartial();
        if (m2VarBuildPartial.isInitialized()) {
            return m2VarBuildPartial;
        }
        throw a.newUninitializedMessageException((k8) m2VarBuildPartial);
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public m2 buildPartial() {
        m2 m2Var = new m2(this, null);
        int i16 = this.f26894d;
        int i17 = (i16 & 1) != 0 ? 1 : 0;
        m2Var.f26933e = this.f26895e;
        if ((i16 & 2) != 0) {
            i17 |= 2;
        }
        m2Var.f26934f = this.f26896f;
        if ((i16 & 4) != 0) {
            i17 |= 4;
        }
        m2Var.f26935g = this.f26897g;
        if ((i16 & 8) != 0) {
            t9 t9Var = this.f26899i;
            if (t9Var == null) {
                m2Var.f26936h = this.f26898h;
            } else {
                m2Var.f26936h = (q2) t9Var.b();
            }
            i17 |= 8;
        }
        if ((i16 & 16) != 0) {
            m2Var.f26937i = this.f26900m;
            i17 |= 16;
        }
        if ((i16 & 32) != 0) {
            m2Var.f26938m = this.f26901n;
            i17 |= 32;
        }
        m2Var.f26932d = i17;
        onBuilt();
        return m2Var;
    }

    public Object clone() {
        return (l2) m65clone();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.protobuf.l2 d(com.google.protobuf.d0 r2, com.google.protobuf.t4 r3) throws java.lang.Throwable {
        /*
            r1 = this;
            com.google.protobuf.e9 r0 = com.google.protobuf.m2.f26931p     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            com.google.protobuf.k2 r0 = (com.google.protobuf.k2) r0     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            java.lang.Object r2 = r0.parsePartialFrom(r2, r3)     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            com.google.protobuf.m2 r2 = (com.google.protobuf.m2) r2     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            r1.e(r2)
            return r1
        Le:
            r2 = move-exception
            goto L1c
        L10:
            r2 = move-exception
            com.google.protobuf.o8 r3 = r2.f27355d     // Catch: java.lang.Throwable -> Le
            com.google.protobuf.m2 r3 = (com.google.protobuf.m2) r3     // Catch: java.lang.Throwable -> Le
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.l2.d(com.google.protobuf.d0, com.google.protobuf.t4):com.google.protobuf.l2");
    }

    public l2 e(m2 m2Var) {
        q2 q2Var;
        q2 q2Var2;
        if (m2Var == m2.f26930o) {
            return this;
        }
        if ((m2Var.f26932d & 1) != 0) {
            this.f26894d |= 1;
            this.f26895e = m2Var.f26933e;
            onChanged();
        }
        if ((m2Var.f26932d & 2) != 0) {
            this.f26894d |= 2;
            this.f26896f = m2Var.f26934f;
            onChanged();
        }
        if ((m2Var.f26932d & 4) != 0) {
            this.f26894d |= 4;
            this.f26897g = m2Var.f26935g;
            onChanged();
        }
        if (m2Var.i()) {
            q2 q2VarG = m2Var.g();
            t9 t9Var = this.f26899i;
            if (t9Var == null) {
                if ((this.f26894d & 8) == 0 || (q2Var = this.f26898h) == null || q2Var == (q2Var2 = q2.f27055m)) {
                    this.f26898h = q2VarG;
                } else {
                    o2 builder = q2Var2.toBuilder();
                    builder.l(q2Var);
                    builder.l(q2VarG);
                    this.f26898h = builder.buildPartial();
                }
                onChanged();
            } else {
                t9Var.g(q2VarG);
            }
            this.f26894d |= 8;
        }
        if ((m2Var.f26932d & 16) != 0) {
            boolean z16 = m2Var.f26937i;
            this.f26894d |= 16;
            this.f26900m = z16;
            onChanged();
        }
        if ((m2Var.f26932d & 32) != 0) {
            boolean z17 = m2Var.f26938m;
            this.f26894d |= 32;
            this.f26901n = z17;
            onChanged();
        }
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return m2.f26930o;
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return p3.f27020w;
    }

    @Override // com.google.protobuf.q5
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = p3.f27021x;
        j6Var.c(m2.class, l2.class);
        return j6Var;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.p8
    public final boolean isInitialized() {
        q2 q2Var;
        if ((this.f26894d & 8) != 0) {
            t9 t9Var = this.f26899i;
            if (t9Var == null) {
                q2Var = this.f26898h;
                if (q2Var == null) {
                    q2Var = q2.f27055m;
                }
            } else {
                q2Var = (q2) t9Var.e();
            }
            if (!q2Var.isInitialized()) {
                return false;
            }
        }
        return true;
    }

    public final void maybeForceBuilderInitialization() {
        t9 t9Var;
        q2 q2Var;
        if (l6.alwaysUseFieldBuilders && (t9Var = this.f26899i) == null) {
            if (t9Var == null) {
                q2Var = this.f26898h;
                if (q2Var == null) {
                    q2Var = q2.f27055m;
                }
            } else {
                q2Var = (q2) t9Var.e();
            }
            this.f26899i = new t9(q2Var, getParentForChildren(), isClean());
            this.f26898h = null;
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
        return (l2) m66mergeUnknownFields(waVar);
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
        return m2.f26930o;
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

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public o8 build() {
        m2 m2VarBuildPartial = buildPartial();
        if (m2VarBuildPartial.isInitialized()) {
            return m2VarBuildPartial;
        }
        throw a.newUninitializedMessageException((k8) m2VarBuildPartial);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ n8 mergeFrom(d0 d0Var, t4 t4Var) throws Throwable {
        d(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public a mergeFrom(k8 k8Var) {
        if (k8Var instanceof m2) {
            e((m2) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }

    public l2(r5 r5Var, o0 o0Var) {
        super(r5Var);
        this.f26895e = "";
        this.f26896f = "";
        this.f26897g = "";
        maybeForceBuilderInitialization();
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public j8 mergeFrom(k8 k8Var) {
        if (k8Var instanceof m2) {
            e((m2) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }
}
