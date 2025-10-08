package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class o1 extends s5 {

    /* renamed from: e */
    public int f26960e;

    /* renamed from: f */
    public List f26961f;

    /* renamed from: g */
    public p9 f26962g;

    public o1(o0 o0Var) {
        this.f26961f = Collections.emptyList();
        if (l6.alwaysUseFieldBuilders) {
            j();
        }
    }

    @Override // com.google.protobuf.j8
    public j8 addRepeatedField(b4 b4Var, Object obj) {
        return (o1) c(b4Var, obj);
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public k8 build() {
        p1 p1VarBuildPartial = buildPartial();
        if (p1VarBuildPartial.isInitialized()) {
            return p1VarBuildPartial;
        }
        throw a.newUninitializedMessageException((k8) p1VarBuildPartial);
    }

    public Object clone() {
        return (o1) m361clone();
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return p1.f26988g;
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return p3.f27006i;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    /* renamed from: i */
    public p1 buildPartial() {
        p1 p1Var = new p1(this, null);
        int i16 = this.f26960e;
        p9 p9Var = this.f26962g;
        if (p9Var == null) {
            if ((i16 & 1) != 0) {
                this.f26961f = Collections.unmodifiableList(this.f26961f);
                this.f26960e &= -2;
            }
            p1Var.f26990e = this.f26961f;
        } else {
            p1Var.f26990e = p9Var.g();
        }
        onBuilt();
        return p1Var;
    }

    @Override // com.google.protobuf.q5
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = p3.f27007j;
        j6Var.c(p1.class, o1.class);
        return j6Var;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.p8
    public final boolean isInitialized() {
        int i16 = 0;
        while (true) {
            p9 p9Var = this.f26962g;
            if (i16 >= (p9Var == null ? this.f26961f.size() : p9Var.l())) {
                return e();
            }
            p9 p9Var2 = this.f26962g;
            if (!(p9Var2 == null ? (o3) this.f26961f.get(i16) : (o3) p9Var2.m(i16, false)).isInitialized()) {
                return false;
            }
            i16++;
        }
    }

    public final p9 j() {
        if (this.f26962g == null) {
            this.f26962g = new p9(this.f26961f, (this.f26960e & 1) != 0, getParentForChildren(), isClean());
            this.f26961f = null;
        }
        return this.f26962g;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.protobuf.o1 k(com.google.protobuf.d0 r2, com.google.protobuf.t4 r3) throws java.lang.Throwable {
        /*
            r1 = this;
            com.google.protobuf.e9 r0 = com.google.protobuf.p1.f26989h     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            com.google.protobuf.n1 r0 = (com.google.protobuf.n1) r0     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            java.lang.Object r2 = r0.parsePartialFrom(r2, r3)     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            com.google.protobuf.p1 r2 = (com.google.protobuf.p1) r2     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            r1.l(r2)
            return r1
        Le:
            r2 = move-exception
            goto L1c
        L10:
            r2 = move-exception
            com.google.protobuf.o8 r3 = r2.f27355d     // Catch: java.lang.Throwable -> Le
            com.google.protobuf.p1 r3 = (com.google.protobuf.p1) r3     // Catch: java.lang.Throwable -> Le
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.o1.k(com.google.protobuf.d0, com.google.protobuf.t4):com.google.protobuf.o1");
    }

    public o1 l(p1 p1Var) {
        if (p1Var == p1.f26988g) {
            return this;
        }
        if (this.f26962g == null) {
            if (!p1Var.f26990e.isEmpty()) {
                if (this.f26961f.isEmpty()) {
                    this.f26961f = p1Var.f26990e;
                    this.f26960e &= -2;
                } else {
                    if ((this.f26960e & 1) == 0) {
                        this.f26961f = new ArrayList(this.f26961f);
                        this.f26960e |= 1;
                    }
                    this.f26961f.addAll(p1Var.f26990e);
                }
                onChanged();
            }
        } else if (!p1Var.f26990e.isEmpty()) {
            if (this.f26962g.p()) {
                this.f26962g.f27025a = null;
                this.f26962g = null;
                this.f26961f = p1Var.f26990e;
                this.f26960e &= -2;
                this.f26962g = l6.alwaysUseFieldBuilders ? j() : null;
            } else {
                this.f26962g.b(p1Var.f26990e);
            }
        }
        f(p1Var);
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
    public a m362mergeUnknownFields(wa waVar) {
        return (o1) m362mergeUnknownFields(waVar);
    }

    @Override // com.google.protobuf.j8
    public j8 setField(b4 b4Var, Object obj) {
        return (o1) g(b4Var, obj);
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.j8
    public q5 setUnknownFields(wa waVar) {
        super.setUnknownFields(waVar);
        return this;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return p1.f26988g;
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
        p1 p1VarBuildPartial = buildPartial();
        if (p1VarBuildPartial.isInitialized()) {
            return p1VarBuildPartial;
        }
        throw a.newUninitializedMessageException((k8) p1VarBuildPartial);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ n8 mergeFrom(d0 d0Var, t4 t4Var) throws Throwable {
        k(d0Var, t4Var);
        return this;
    }

    public o1(r5 r5Var, o0 o0Var) {
        super(r5Var);
        this.f26961f = Collections.emptyList();
        if (l6.alwaysUseFieldBuilders) {
            j();
        }
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public a mergeFrom(k8 k8Var) {
        if (k8Var instanceof p1) {
            l((p1) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public j8 mergeFrom(k8 k8Var) {
        if (k8Var instanceof p1) {
            l((p1) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }
}
