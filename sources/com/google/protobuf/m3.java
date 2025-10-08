package com.google.protobuf;

/* loaded from: classes14.dex */
public final class m3 extends q5 implements r8 {

    /* renamed from: d */
    public int f26940d;

    /* renamed from: e */
    public Object f26941e;

    /* renamed from: f */
    public boolean f26942f;

    public m3(o0 o0Var) {
        super(null);
        this.f26941e = "";
    }

    @Override // com.google.protobuf.j8
    public j8 addRepeatedField(b4 b4Var, Object obj) {
        addRepeatedField(b4Var, obj);
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public k8 build() {
        n3 n3VarBuildPartial = buildPartial();
        if (n3VarBuildPartial.isInitialized()) {
            return n3VarBuildPartial;
        }
        throw a.newUninitializedMessageException((k8) n3VarBuildPartial);
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    /* renamed from: c */
    public n3 buildPartial() {
        n3 n3Var = new n3(this, null);
        int i16 = this.f26940d;
        int i17 = (i16 & 1) != 0 ? 1 : 0;
        n3Var.f26951e = this.f26941e;
        if ((i16 & 2) != 0) {
            n3Var.f26952f = this.f26942f;
            i17 |= 2;
        }
        n3Var.f26950d = i17;
        onBuilt();
        return n3Var;
    }

    public Object clone() {
        return (m3) m97clone();
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.protobuf.m3 d(com.google.protobuf.d0 r2, com.google.protobuf.t4 r3) throws java.lang.Throwable {
        /*
            r1 = this;
            com.google.protobuf.e9 r0 = com.google.protobuf.n3.f26949i     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            com.google.protobuf.l3 r0 = (com.google.protobuf.l3) r0     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            java.lang.Object r2 = r0.parsePartialFrom(r2, r3)     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            com.google.protobuf.n3 r2 = (com.google.protobuf.n3) r2     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            r1.e(r2)
            return r1
        Le:
            r2 = move-exception
            goto L1c
        L10:
            r2 = move-exception
            com.google.protobuf.o8 r3 = r2.f27355d     // Catch: java.lang.Throwable -> Le
            com.google.protobuf.n3 r3 = (com.google.protobuf.n3) r3     // Catch: java.lang.Throwable -> Le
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.m3.d(com.google.protobuf.d0, com.google.protobuf.t4):com.google.protobuf.m3");
    }

    public m3 e(n3 n3Var) {
        if (n3Var == n3.f26948h) {
            return this;
        }
        if (n3Var.h()) {
            this.f26940d |= 1;
            this.f26941e = n3Var.f26951e;
            onChanged();
        }
        if (n3Var.g()) {
            boolean z16 = n3Var.f26952f;
            this.f26940d |= 2;
            this.f26942f = z16;
            onChanged();
        }
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return n3.f26948h;
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return p3.Q;
    }

    @Override // com.google.protobuf.q5
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = p3.R;
        j6Var.c(n3.class, m3.class);
        return j6Var;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.p8
    public final boolean isInitialized() {
        int i16 = this.f26940d;
        if ((i16 & 1) != 0) {
            return (i16 & 2) != 0;
        }
        return false;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.e, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ a mergeFrom(d0 d0Var, t4 t4Var) throws Throwable {
        d(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a
    /* renamed from: mergeUnknownFields */
    public a m98mergeUnknownFields(wa waVar) {
        return (m3) m98mergeUnknownFields(waVar);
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
        return n3.f26948h;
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

    public m3(r5 r5Var, o0 o0Var) {
        super(r5Var);
        this.f26941e = "";
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ j8 mergeFrom(d0 d0Var, t4 t4Var) throws Throwable {
        d(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public o8 build() {
        n3 n3VarBuildPartial = buildPartial();
        if (n3VarBuildPartial.isInitialized()) {
            return n3VarBuildPartial;
        }
        throw a.newUninitializedMessageException((k8) n3VarBuildPartial);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ n8 mergeFrom(d0 d0Var, t4 t4Var) throws Throwable {
        d(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public a mergeFrom(k8 k8Var) {
        if (k8Var instanceof n3) {
            e((n3) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public j8 mergeFrom(k8 k8Var) {
        if (k8Var instanceof n3) {
            e((n3) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }
}
