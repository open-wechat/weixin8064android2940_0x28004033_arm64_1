package com.google.protobuf;

/* loaded from: classes14.dex */
public final class g3 extends q5 implements r8 {

    /* renamed from: d */
    public int f26737d;

    /* renamed from: e */
    public t6 f26738e;

    /* renamed from: f */
    public t6 f26739f;

    /* renamed from: g */
    public Object f26740g;

    /* renamed from: h */
    public Object f26741h;

    /* renamed from: i */
    public g7 f26742i;

    public g3(o0 o0Var) {
        super(null);
        this.f26738e = l6.emptyIntList();
        this.f26739f = l6.emptyIntList();
        this.f26740g = "";
        this.f26741h = "";
        this.f26742i = f7.f26702f;
    }

    @Override // com.google.protobuf.j8
    public j8 addRepeatedField(b4 b4Var, Object obj) {
        addRepeatedField(b4Var, obj);
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public k8 build() {
        h3 h3VarBuildPartial = buildPartial();
        if (h3VarBuildPartial.isInitialized()) {
            return h3VarBuildPartial;
        }
        throw a.newUninitializedMessageException((k8) h3VarBuildPartial);
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    /* renamed from: c */
    public h3 buildPartial() {
        h3 h3Var = new h3(this, null);
        int i16 = this.f26737d;
        if ((i16 & 1) != 0) {
            ((h) this.f26738e).f26761d = false;
            this.f26737d = i16 & (-2);
        }
        h3Var.f26768e = this.f26738e;
        int i17 = this.f26737d;
        if ((i17 & 2) != 0) {
            ((h) this.f26739f).f26761d = false;
            this.f26737d = i17 & (-3);
        }
        h3Var.f26770g = this.f26739f;
        int i18 = (i16 & 4) != 0 ? 1 : 0;
        h3Var.f26772i = this.f26740g;
        if ((i16 & 8) != 0) {
            i18 |= 2;
        }
        h3Var.f26773m = this.f26741h;
        if ((this.f26737d & 16) != 0) {
            this.f26742i = this.f26742i.b();
            this.f26737d &= -17;
        }
        h3Var.f26774n = this.f26742i;
        h3Var.f26767d = i18;
        onBuilt();
        return h3Var;
    }

    public Object clone() {
        return (g3) m97clone();
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.protobuf.g3 d(com.google.protobuf.d0 r2, com.google.protobuf.t4 r3) throws java.lang.Throwable {
        /*
            r1 = this;
            com.google.protobuf.e9 r0 = com.google.protobuf.h3.f26766q     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            com.google.protobuf.f3 r0 = (com.google.protobuf.f3) r0     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            java.lang.Object r2 = r0.parsePartialFrom(r2, r3)     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            com.google.protobuf.h3 r2 = (com.google.protobuf.h3) r2     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            r1.e(r2)
            return r1
        Le:
            r2 = move-exception
            goto L1c
        L10:
            r2 = move-exception
            com.google.protobuf.o8 r3 = r2.f27355d     // Catch: java.lang.Throwable -> Le
            com.google.protobuf.h3 r3 = (com.google.protobuf.h3) r3     // Catch: java.lang.Throwable -> Le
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.g3.d(com.google.protobuf.d0, com.google.protobuf.t4):com.google.protobuf.g3");
    }

    public g3 e(h3 h3Var) {
        if (h3Var == h3.f26765p) {
            return this;
        }
        if (!h3Var.f26768e.isEmpty()) {
            if (this.f26738e.isEmpty()) {
                this.f26738e = h3Var.f26768e;
                this.f26737d &= -2;
            } else {
                if ((this.f26737d & 1) == 0) {
                    this.f26738e = l6.mutableCopy(this.f26738e);
                    this.f26737d |= 1;
                }
                ((m6) this.f26738e).addAll(h3Var.f26768e);
            }
            onChanged();
        }
        if (!h3Var.f26770g.isEmpty()) {
            if (this.f26739f.isEmpty()) {
                this.f26739f = h3Var.f26770g;
                this.f26737d &= -3;
            } else {
                if ((this.f26737d & 2) == 0) {
                    this.f26739f = l6.mutableCopy(this.f26739f);
                    this.f26737d |= 2;
                }
                ((m6) this.f26739f).addAll(h3Var.f26770g);
            }
            onChanged();
        }
        if ((h3Var.f26767d & 1) != 0) {
            this.f26737d |= 4;
            this.f26740g = h3Var.f26772i;
            onChanged();
        }
        if ((h3Var.f26767d & 2) != 0) {
            this.f26737d |= 8;
            this.f26741h = h3Var.f26773m;
            onChanged();
        }
        if (!h3Var.f26774n.isEmpty()) {
            if (this.f26742i.isEmpty()) {
                this.f26742i = h3Var.f26774n;
                this.f26737d &= -17;
            } else {
                if ((this.f26737d & 16) == 0) {
                    this.f26742i = new f7(this.f26742i);
                    this.f26737d |= 16;
                }
                this.f26742i.addAll(h3Var.f26774n);
            }
            onChanged();
        }
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return h3.f26765p;
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return p3.U;
    }

    @Override // com.google.protobuf.q5
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = p3.V;
        j6Var.c(h3.class, g3.class);
        return j6Var;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.p8
    public final boolean isInitialized() {
        return true;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.e, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ a mergeFrom(d0 d0Var, t4 t4Var) throws Throwable {
        d(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a
    /* renamed from: mergeUnknownFields */
    public a m98mergeUnknownFields(wa waVar) {
        return (g3) m98mergeUnknownFields(waVar);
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
        return h3.f26765p;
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
        h3 h3VarBuildPartial = buildPartial();
        if (h3VarBuildPartial.isInitialized()) {
            return h3VarBuildPartial;
        }
        throw a.newUninitializedMessageException((k8) h3VarBuildPartial);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ n8 mergeFrom(d0 d0Var, t4 t4Var) throws Throwable {
        d(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public a mergeFrom(k8 k8Var) {
        if (k8Var instanceof h3) {
            e((h3) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }

    public g3(r5 r5Var, o0 o0Var) {
        super(r5Var);
        this.f26738e = l6.emptyIntList();
        this.f26739f = l6.emptyIntList();
        this.f26740g = "";
        this.f26741h = "";
        this.f26742i = f7.f26702f;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public j8 mergeFrom(k8 k8Var) {
        if (k8Var instanceof h3) {
            e((h3) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }
}
