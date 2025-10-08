package com.google.protobuf;

/* loaded from: classes14.dex */
public final class r1 extends q5 implements r8 {

    /* renamed from: d, reason: collision with root package name */
    public int f27069d;

    /* renamed from: e, reason: collision with root package name */
    public Object f27070e;

    /* renamed from: f, reason: collision with root package name */
    public int f27071f;

    /* renamed from: g, reason: collision with root package name */
    public int f27072g;

    /* renamed from: h, reason: collision with root package name */
    public int f27073h;

    /* renamed from: i, reason: collision with root package name */
    public Object f27074i;

    /* renamed from: m, reason: collision with root package name */
    public Object f27075m;

    /* renamed from: n, reason: collision with root package name */
    public Object f27076n;

    /* renamed from: o, reason: collision with root package name */
    public int f27077o;

    /* renamed from: p, reason: collision with root package name */
    public Object f27078p;

    /* renamed from: q, reason: collision with root package name */
    public z1 f27079q;

    /* renamed from: r, reason: collision with root package name */
    public t9 f27080r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f27081s;

    public r1(o0 o0Var) {
        super(null);
        this.f27070e = "";
        this.f27072g = 1;
        this.f27073h = 1;
        this.f27074i = "";
        this.f27075m = "";
        this.f27076n = "";
        this.f27078p = "";
        maybeForceBuilderInitialization();
    }

    @Override // com.google.protobuf.j8
    public j8 addRepeatedField(b4 b4Var, Object obj) {
        addRepeatedField(b4Var, obj);
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public k8 build() {
        u1 u1VarBuildPartial = buildPartial();
        if (u1VarBuildPartial.isInitialized()) {
            return u1VarBuildPartial;
        }
        throw a.newUninitializedMessageException((k8) u1VarBuildPartial);
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public u1 buildPartial() {
        u1 u1Var = new u1(this, null);
        int i16 = this.f27069d;
        int i17 = (i16 & 1) != 0 ? 1 : 0;
        u1Var.f27178e = this.f27070e;
        if ((i16 & 2) != 0) {
            u1Var.f27179f = this.f27071f;
            i17 |= 2;
        }
        if ((i16 & 4) != 0) {
            i17 |= 4;
        }
        u1Var.f27180g = this.f27072g;
        if ((i16 & 8) != 0) {
            i17 |= 8;
        }
        u1Var.f27181h = this.f27073h;
        if ((i16 & 16) != 0) {
            i17 |= 16;
        }
        u1Var.f27182i = this.f27074i;
        if ((i16 & 32) != 0) {
            i17 |= 32;
        }
        u1Var.f27183m = this.f27075m;
        if ((i16 & 64) != 0) {
            i17 |= 64;
        }
        u1Var.f27184n = this.f27076n;
        if ((i16 & 128) != 0) {
            u1Var.f27185o = this.f27077o;
            i17 |= 128;
        }
        if ((i16 & 256) != 0) {
            i17 |= 256;
        }
        u1Var.f27186p = this.f27078p;
        if ((i16 & 512) != 0) {
            t9 t9Var = this.f27080r;
            if (t9Var == null) {
                u1Var.f27187q = this.f27079q;
            } else {
                u1Var.f27187q = (z1) t9Var.b();
            }
            i17 |= 512;
        }
        if ((i16 & 1024) != 0) {
            u1Var.f27188r = this.f27081s;
            i17 |= 1024;
        }
        u1Var.f27177d = i17;
        onBuilt();
        return u1Var;
    }

    public Object clone() {
        return (r1) m65clone();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.protobuf.r1 d(com.google.protobuf.d0 r2, com.google.protobuf.t4 r3) throws java.lang.Throwable {
        /*
            r1 = this;
            com.google.protobuf.e9 r0 = com.google.protobuf.u1.f27176u     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            com.google.protobuf.q1 r0 = (com.google.protobuf.q1) r0     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            java.lang.Object r2 = r0.parsePartialFrom(r2, r3)     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            com.google.protobuf.u1 r2 = (com.google.protobuf.u1) r2     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            r1.e(r2)
            return r1
        Le:
            r2 = move-exception
            goto L1c
        L10:
            r2 = move-exception
            com.google.protobuf.o8 r3 = r2.f27355d     // Catch: java.lang.Throwable -> Le
            com.google.protobuf.u1 r3 = (com.google.protobuf.u1) r3     // Catch: java.lang.Throwable -> Le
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.r1.d(com.google.protobuf.d0, com.google.protobuf.t4):com.google.protobuf.r1");
    }

    public r1 e(u1 u1Var) {
        z1 z1Var;
        z1 z1Var2;
        if (u1Var == u1.f27175t) {
            return this;
        }
        if ((u1Var.f27177d & 1) != 0) {
            this.f27069d |= 1;
            this.f27070e = u1Var.f27178e;
            onChanged();
        }
        if ((u1Var.f27177d & 2) != 0) {
            int i16 = u1Var.f27179f;
            this.f27069d |= 2;
            this.f27071f = i16;
            onChanged();
        }
        if ((u1Var.f27177d & 4) != 0) {
            s1 s1VarA = s1.a(u1Var.f27180g);
            if (s1VarA == null) {
                s1VarA = s1.LABEL_OPTIONAL;
            }
            this.f27069d |= 4;
            this.f27072g = s1VarA.f27101d;
            onChanged();
        }
        if (u1Var.p()) {
            t1 t1VarA = t1.a(u1Var.f27181h);
            if (t1VarA == null) {
                t1VarA = t1.TYPE_DOUBLE;
            }
            this.f27069d |= 8;
            this.f27073h = t1VarA.f27149d;
            onChanged();
        }
        if (u1Var.q()) {
            this.f27069d |= 16;
            this.f27074i = u1Var.f27182i;
            onChanged();
        }
        if (u1Var.l()) {
            this.f27069d |= 32;
            this.f27075m = u1Var.f27183m;
            onChanged();
        }
        if (u1Var.k()) {
            this.f27069d |= 64;
            this.f27076n = u1Var.f27184n;
            onChanged();
        }
        if (u1Var.n()) {
            int i17 = u1Var.f27185o;
            this.f27069d |= 128;
            this.f27077o = i17;
            onChanged();
        }
        if (u1Var.m()) {
            this.f27069d |= 256;
            this.f27078p = u1Var.f27186p;
            onChanged();
        }
        if (u1Var.o()) {
            z1 z1VarI = u1Var.i();
            t9 t9Var = this.f27080r;
            if (t9Var == null) {
                if ((this.f27069d & 512) == 0 || (z1Var = this.f27079q) == null || z1Var == (z1Var2 = z1.f27374q)) {
                    this.f27079q = z1VarI;
                } else {
                    w1 builder = z1Var2.toBuilder();
                    builder.l(z1Var);
                    builder.l(z1VarI);
                    this.f27079q = builder.buildPartial();
                }
                onChanged();
            } else {
                t9Var.g(z1VarI);
            }
            this.f27069d |= 512;
        }
        if ((u1Var.f27177d & 1024) != 0) {
            boolean z16 = u1Var.f27188r;
            this.f27069d |= 1024;
            this.f27081s = z16;
            onChanged();
        }
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return u1.f27175t;
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return p3.f27008k;
    }

    @Override // com.google.protobuf.q5
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = p3.f27009l;
        j6Var.c(u1.class, r1.class);
        return j6Var;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.p8
    public final boolean isInitialized() {
        z1 z1Var;
        if ((this.f27069d & 512) != 0) {
            t9 t9Var = this.f27080r;
            if (t9Var == null) {
                z1Var = this.f27079q;
                if (z1Var == null) {
                    z1Var = z1.f27374q;
                }
            } else {
                z1Var = (z1) t9Var.e();
            }
            if (!z1Var.isInitialized()) {
                return false;
            }
        }
        return true;
    }

    public final void maybeForceBuilderInitialization() {
        t9 t9Var;
        z1 z1Var;
        if (l6.alwaysUseFieldBuilders && (t9Var = this.f27080r) == null) {
            if (t9Var == null) {
                z1Var = this.f27079q;
                if (z1Var == null) {
                    z1Var = z1.f27374q;
                }
            } else {
                z1Var = (z1) t9Var.e();
            }
            this.f27080r = new t9(z1Var, getParentForChildren(), isClean());
            this.f27079q = null;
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
        return (r1) m66mergeUnknownFields(waVar);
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
        return u1.f27175t;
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
        u1 u1VarBuildPartial = buildPartial();
        if (u1VarBuildPartial.isInitialized()) {
            return u1VarBuildPartial;
        }
        throw a.newUninitializedMessageException((k8) u1VarBuildPartial);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ n8 mergeFrom(d0 d0Var, t4 t4Var) throws Throwable {
        d(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public a mergeFrom(k8 k8Var) {
        if (k8Var instanceof u1) {
            e((u1) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public j8 mergeFrom(k8 k8Var) {
        if (k8Var instanceof u1) {
            e((u1) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }

    public r1(r5 r5Var, o0 o0Var) {
        super(r5Var);
        this.f27070e = "";
        this.f27072g = 1;
        this.f27073h = 1;
        this.f27074i = "";
        this.f27075m = "";
        this.f27076n = "";
        this.f27078p = "";
        maybeForceBuilderInitialization();
    }
}
