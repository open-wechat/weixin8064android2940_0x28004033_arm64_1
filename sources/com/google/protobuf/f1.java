package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class f1 extends s5 {

    /* renamed from: e */
    public int f26680e;

    /* renamed from: f */
    public boolean f26681f;

    /* renamed from: g */
    public boolean f26682g;

    /* renamed from: h */
    public List f26683h;

    /* renamed from: i */
    public p9 f26684i;

    public f1(o0 o0Var) {
        this.f26683h = Collections.emptyList();
        if (l6.alwaysUseFieldBuilders) {
            j();
        }
    }

    @Override // com.google.protobuf.j8
    public j8 addRepeatedField(b4 b4Var, Object obj) {
        return (f1) c(b4Var, obj);
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public k8 build() {
        g1 g1VarBuildPartial = buildPartial();
        if (g1VarBuildPartial.isInitialized()) {
            return g1VarBuildPartial;
        }
        throw a.newUninitializedMessageException((k8) g1VarBuildPartial);
    }

    public Object clone() {
        return (f1) m97clone();
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return g1.f26711m;
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return p3.G;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    /* renamed from: i */
    public g1 buildPartial() {
        int i16;
        g1 g1Var = new g1(this, null);
        int i17 = this.f26680e;
        if ((i17 & 1) != 0) {
            g1Var.f26714f = this.f26681f;
            i16 = 1;
        } else {
            i16 = 0;
        }
        if ((i17 & 2) != 0) {
            g1Var.f26715g = this.f26682g;
            i16 |= 2;
        }
        p9 p9Var = this.f26684i;
        if (p9Var == null) {
            if ((i17 & 4) != 0) {
                this.f26683h = Collections.unmodifiableList(this.f26683h);
                this.f26680e &= -5;
            }
            g1Var.f26716h = this.f26683h;
        } else {
            g1Var.f26716h = p9Var.g();
        }
        g1Var.f26713e = i16;
        onBuilt();
        return g1Var;
    }

    @Override // com.google.protobuf.q5
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = p3.H;
        j6Var.c(g1.class, f1.class);
        return j6Var;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.p8
    public final boolean isInitialized() {
        int i16 = 0;
        while (true) {
            p9 p9Var = this.f26684i;
            if (i16 >= (p9Var == null ? this.f26683h.size() : p9Var.l())) {
                return e();
            }
            p9 p9Var2 = this.f26684i;
            if (!(p9Var2 == null ? (o3) this.f26683h.get(i16) : (o3) p9Var2.m(i16, false)).isInitialized()) {
                return false;
            }
            i16++;
        }
    }

    public final p9 j() {
        if (this.f26684i == null) {
            this.f26684i = new p9(this.f26683h, (this.f26680e & 4) != 0, getParentForChildren(), isClean());
            this.f26683h = null;
        }
        return this.f26684i;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.protobuf.f1 k(com.google.protobuf.d0 r2, com.google.protobuf.t4 r3) throws java.lang.Throwable {
        /*
            r1 = this;
            com.google.protobuf.e9 r0 = com.google.protobuf.g1.f26712n     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            com.google.protobuf.e1 r0 = (com.google.protobuf.e1) r0     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            java.lang.Object r2 = r0.parsePartialFrom(r2, r3)     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            com.google.protobuf.g1 r2 = (com.google.protobuf.g1) r2     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            r1.l(r2)
            return r1
        Le:
            r2 = move-exception
            goto L1c
        L10:
            r2 = move-exception
            com.google.protobuf.o8 r3 = r2.f27355d     // Catch: java.lang.Throwable -> Le
            com.google.protobuf.g1 r3 = (com.google.protobuf.g1) r3     // Catch: java.lang.Throwable -> Le
            java.io.IOException r2 = r2.j()     // Catch: java.lang.Throwable -> L1a
            throw r2     // Catch: java.lang.Throwable -> L1a
        L1a:
            r2 = move-exception
            goto L1d
        L1c:
            r3 = 0
        L1d:
            if (r3 == 0) goto L22
            r1.l(r3)
        L22:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.f1.k(com.google.protobuf.d0, com.google.protobuf.t4):com.google.protobuf.f1");
    }

    public f1 l(g1 g1Var) {
        if (g1Var == g1.f26711m) {
            return this;
        }
        if ((g1Var.f26713e & 1) != 0) {
            boolean z16 = g1Var.f26714f;
            this.f26680e |= 1;
            this.f26681f = z16;
            onChanged();
        }
        if ((g1Var.f26713e & 2) != 0) {
            boolean z17 = g1Var.f26715g;
            this.f26680e |= 2;
            this.f26682g = z17;
            onChanged();
        }
        if (this.f26684i == null) {
            if (!g1Var.f26716h.isEmpty()) {
                if (this.f26683h.isEmpty()) {
                    this.f26683h = g1Var.f26716h;
                    this.f26680e &= -5;
                } else {
                    if ((this.f26680e & 4) == 0) {
                        this.f26683h = new ArrayList(this.f26683h);
                        this.f26680e |= 4;
                    }
                    this.f26683h.addAll(g1Var.f26716h);
                }
                onChanged();
            }
        } else if (!g1Var.f26716h.isEmpty()) {
            if (this.f26684i.p()) {
                this.f26684i.f27025a = null;
                this.f26684i = null;
                this.f26683h = g1Var.f26716h;
                this.f26680e &= -5;
                this.f26684i = l6.alwaysUseFieldBuilders ? j() : null;
            } else {
                this.f26684i.b(g1Var.f26716h);
            }
        }
        f(g1Var);
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.e, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ a mergeFrom(d0 d0Var, t4 t4Var) throws Throwable {
        k(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a
    /* renamed from: mergeUnknownFields */
    public a m98mergeUnknownFields(wa waVar) {
        return (f1) m98mergeUnknownFields(waVar);
    }

    @Override // com.google.protobuf.j8
    public j8 setField(b4 b4Var, Object obj) {
        return (f1) g(b4Var, obj);
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.j8
    public q5 setUnknownFields(wa waVar) {
        super.setUnknownFields(waVar);
        return this;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return g1.f26711m;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.e, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ e mergeFrom(d0 d0Var, t4 t4Var) throws Throwable {
        k(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.j8
    public j8 setUnknownFields(wa waVar) {
        super.setUnknownFields(waVar);
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ j8 mergeFrom(d0 d0Var, t4 t4Var) throws Throwable {
        k(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public o8 build() {
        g1 g1VarBuildPartial = buildPartial();
        if (g1VarBuildPartial.isInitialized()) {
            return g1VarBuildPartial;
        }
        throw a.newUninitializedMessageException((k8) g1VarBuildPartial);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ n8 mergeFrom(d0 d0Var, t4 t4Var) throws Throwable {
        k(d0Var, t4Var);
        return this;
    }

    public f1(r5 r5Var, o0 o0Var) {
        super(r5Var);
        this.f26683h = Collections.emptyList();
        if (l6.alwaysUseFieldBuilders) {
            j();
        }
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public a mergeFrom(k8 k8Var) {
        if (k8Var instanceof g1) {
            l((g1) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public j8 mergeFrom(k8 k8Var) {
        if (k8Var instanceof g1) {
            l((g1) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }
}
