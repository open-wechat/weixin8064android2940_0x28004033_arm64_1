package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class i2 extends s5 {

    /* renamed from: e */
    public int f26796e;

    /* renamed from: f */
    public boolean f26797f;

    /* renamed from: g */
    public boolean f26798g;

    /* renamed from: h */
    public boolean f26799h;

    /* renamed from: i */
    public boolean f26800i;

    /* renamed from: m */
    public List f26801m;

    /* renamed from: n */
    public p9 f26802n;

    public i2(o0 o0Var) {
        this.f26801m = Collections.emptyList();
        if (l6.alwaysUseFieldBuilders) {
            j();
        }
    }

    @Override // com.google.protobuf.j8
    public j8 addRepeatedField(b4 b4Var, Object obj) {
        return (i2) c(b4Var, obj);
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public k8 build() {
        j2 j2VarBuildPartial = buildPartial();
        if (j2VarBuildPartial.isInitialized()) {
            return j2VarBuildPartial;
        }
        throw a.newUninitializedMessageException((k8) j2VarBuildPartial);
    }

    public Object clone() {
        return (i2) m97clone();
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return j2.f26839o;
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return p3.A;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    /* renamed from: i */
    public j2 buildPartial() {
        int i16;
        j2 j2Var = new j2(this, null);
        int i17 = this.f26796e;
        if ((i17 & 1) != 0) {
            j2Var.f26842f = this.f26797f;
            i16 = 1;
        } else {
            i16 = 0;
        }
        if ((i17 & 2) != 0) {
            j2Var.f26843g = this.f26798g;
            i16 |= 2;
        }
        if ((i17 & 4) != 0) {
            j2Var.f26844h = this.f26799h;
            i16 |= 4;
        }
        if ((i17 & 8) != 0) {
            j2Var.f26845i = this.f26800i;
            i16 |= 8;
        }
        p9 p9Var = this.f26802n;
        if (p9Var == null) {
            if ((i17 & 16) != 0) {
                this.f26801m = Collections.unmodifiableList(this.f26801m);
                this.f26796e &= -17;
            }
            j2Var.f26846m = this.f26801m;
        } else {
            j2Var.f26846m = p9Var.g();
        }
        j2Var.f26841e = i16;
        onBuilt();
        return j2Var;
    }

    @Override // com.google.protobuf.q5
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = p3.B;
        j6Var.c(j2.class, i2.class);
        return j6Var;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.p8
    public final boolean isInitialized() {
        int i16 = 0;
        while (true) {
            p9 p9Var = this.f26802n;
            if (i16 >= (p9Var == null ? this.f26801m.size() : p9Var.l())) {
                return e();
            }
            p9 p9Var2 = this.f26802n;
            if (!(p9Var2 == null ? (o3) this.f26801m.get(i16) : (o3) p9Var2.m(i16, false)).isInitialized()) {
                return false;
            }
            i16++;
        }
    }

    public final p9 j() {
        if (this.f26802n == null) {
            this.f26802n = new p9(this.f26801m, (this.f26796e & 16) != 0, getParentForChildren(), isClean());
            this.f26801m = null;
        }
        return this.f26802n;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.protobuf.i2 k(com.google.protobuf.d0 r2, com.google.protobuf.t4 r3) throws java.lang.Throwable {
        /*
            r1 = this;
            com.google.protobuf.e9 r0 = com.google.protobuf.j2.f26840p     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            com.google.protobuf.h2 r0 = (com.google.protobuf.h2) r0     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            java.lang.Object r2 = r0.parsePartialFrom(r2, r3)     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            com.google.protobuf.j2 r2 = (com.google.protobuf.j2) r2     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            r1.l(r2)
            return r1
        Le:
            r2 = move-exception
            goto L1c
        L10:
            r2 = move-exception
            com.google.protobuf.o8 r3 = r2.f27355d     // Catch: java.lang.Throwable -> Le
            com.google.protobuf.j2 r3 = (com.google.protobuf.j2) r3     // Catch: java.lang.Throwable -> Le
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.i2.k(com.google.protobuf.d0, com.google.protobuf.t4):com.google.protobuf.i2");
    }

    public i2 l(j2 j2Var) {
        if (j2Var == j2.f26839o) {
            return this;
        }
        if ((j2Var.f26841e & 1) != 0) {
            boolean z16 = j2Var.f26842f;
            this.f26796e |= 1;
            this.f26797f = z16;
            onChanged();
        }
        if ((j2Var.f26841e & 2) != 0) {
            boolean z17 = j2Var.f26843g;
            this.f26796e |= 2;
            this.f26798g = z17;
            onChanged();
        }
        if ((j2Var.f26841e & 4) != 0) {
            boolean z18 = j2Var.f26844h;
            this.f26796e |= 4;
            this.f26799h = z18;
            onChanged();
        }
        if ((j2Var.f26841e & 8) != 0) {
            boolean z19 = j2Var.f26845i;
            this.f26796e |= 8;
            this.f26800i = z19;
            onChanged();
        }
        if (this.f26802n == null) {
            if (!j2Var.f26846m.isEmpty()) {
                if (this.f26801m.isEmpty()) {
                    this.f26801m = j2Var.f26846m;
                    this.f26796e &= -17;
                } else {
                    if ((this.f26796e & 16) == 0) {
                        this.f26801m = new ArrayList(this.f26801m);
                        this.f26796e |= 16;
                    }
                    this.f26801m.addAll(j2Var.f26846m);
                }
                onChanged();
            }
        } else if (!j2Var.f26846m.isEmpty()) {
            if (this.f26802n.p()) {
                this.f26802n.f27025a = null;
                this.f26802n = null;
                this.f26801m = j2Var.f26846m;
                this.f26796e &= -17;
                this.f26802n = l6.alwaysUseFieldBuilders ? j() : null;
            } else {
                this.f26802n.b(j2Var.f26846m);
            }
        }
        f(j2Var);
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
        return (i2) m98mergeUnknownFields(waVar);
    }

    @Override // com.google.protobuf.j8
    public j8 setField(b4 b4Var, Object obj) {
        return (i2) g(b4Var, obj);
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.j8
    public q5 setUnknownFields(wa waVar) {
        super.setUnknownFields(waVar);
        return this;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return j2.f26839o;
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
        j2 j2VarBuildPartial = buildPartial();
        if (j2VarBuildPartial.isInitialized()) {
            return j2VarBuildPartial;
        }
        throw a.newUninitializedMessageException((k8) j2VarBuildPartial);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ n8 mergeFrom(d0 d0Var, t4 t4Var) throws Throwable {
        k(d0Var, t4Var);
        return this;
    }

    public i2(r5 r5Var, o0 o0Var) {
        super(r5Var);
        this.f26801m = Collections.emptyList();
        if (l6.alwaysUseFieldBuilders) {
            j();
        }
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public a mergeFrom(k8 k8Var) {
        if (k8Var instanceof j2) {
            l((j2) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public j8 mergeFrom(k8 k8Var) {
        if (k8Var instanceof j2) {
            l((j2) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }
}
