package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class b3 extends s5 {

    /* renamed from: e */
    public int f26519e;

    /* renamed from: f */
    public boolean f26520f;

    /* renamed from: g */
    public List f26521g;

    /* renamed from: h */
    public p9 f26522h;

    public b3(o0 o0Var) {
        this.f26521g = Collections.emptyList();
        if (l6.alwaysUseFieldBuilders) {
            j();
        }
    }

    @Override // com.google.protobuf.j8
    public j8 addRepeatedField(b4 b4Var, Object obj) {
        return (b3) c(b4Var, obj);
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public k8 build() {
        c3 c3VarBuildPartial = buildPartial();
        if (c3VarBuildPartial.isInitialized()) {
            return c3VarBuildPartial;
        }
        throw a.newUninitializedMessageException((k8) c3VarBuildPartial);
    }

    public Object clone() {
        return (b3) m97clone();
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return c3.f26583i;
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return p3.K;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    /* renamed from: i */
    public c3 buildPartial() {
        int i16;
        c3 c3Var = new c3(this, null);
        int i17 = this.f26519e;
        if ((i17 & 1) != 0) {
            c3Var.f26586f = this.f26520f;
            i16 = 1;
        } else {
            i16 = 0;
        }
        p9 p9Var = this.f26522h;
        if (p9Var == null) {
            if ((i17 & 2) != 0) {
                this.f26521g = Collections.unmodifiableList(this.f26521g);
                this.f26519e &= -3;
            }
            c3Var.f26587g = this.f26521g;
        } else {
            c3Var.f26587g = p9Var.g();
        }
        c3Var.f26585e = i16;
        onBuilt();
        return c3Var;
    }

    @Override // com.google.protobuf.q5
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = p3.L;
        j6Var.c(c3.class, b3.class);
        return j6Var;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.p8
    public final boolean isInitialized() {
        int i16 = 0;
        while (true) {
            p9 p9Var = this.f26522h;
            if (i16 >= (p9Var == null ? this.f26521g.size() : p9Var.l())) {
                return e();
            }
            p9 p9Var2 = this.f26522h;
            if (!(p9Var2 == null ? (o3) this.f26521g.get(i16) : (o3) p9Var2.m(i16, false)).isInitialized()) {
                return false;
            }
            i16++;
        }
    }

    public final p9 j() {
        if (this.f26522h == null) {
            this.f26522h = new p9(this.f26521g, (this.f26519e & 2) != 0, getParentForChildren(), isClean());
            this.f26521g = null;
        }
        return this.f26522h;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.protobuf.b3 k(com.google.protobuf.d0 r2, com.google.protobuf.t4 r3) throws java.lang.Throwable {
        /*
            r1 = this;
            com.google.protobuf.e9 r0 = com.google.protobuf.c3.f26584m     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            com.google.protobuf.a3 r0 = (com.google.protobuf.a3) r0     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            java.lang.Object r2 = r0.parsePartialFrom(r2, r3)     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            com.google.protobuf.c3 r2 = (com.google.protobuf.c3) r2     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            r1.l(r2)
            return r1
        Le:
            r2 = move-exception
            goto L1c
        L10:
            r2 = move-exception
            com.google.protobuf.o8 r3 = r2.f27355d     // Catch: java.lang.Throwable -> Le
            com.google.protobuf.c3 r3 = (com.google.protobuf.c3) r3     // Catch: java.lang.Throwable -> Le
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.b3.k(com.google.protobuf.d0, com.google.protobuf.t4):com.google.protobuf.b3");
    }

    public b3 l(c3 c3Var) {
        if (c3Var == c3.f26583i) {
            return this;
        }
        if ((c3Var.f26585e & 1) != 0) {
            boolean z16 = c3Var.f26586f;
            this.f26519e = 1 | this.f26519e;
            this.f26520f = z16;
            onChanged();
        }
        if (this.f26522h == null) {
            if (!c3Var.f26587g.isEmpty()) {
                if (this.f26521g.isEmpty()) {
                    this.f26521g = c3Var.f26587g;
                    this.f26519e &= -3;
                } else {
                    if ((this.f26519e & 2) == 0) {
                        this.f26521g = new ArrayList(this.f26521g);
                        this.f26519e |= 2;
                    }
                    this.f26521g.addAll(c3Var.f26587g);
                }
                onChanged();
            }
        } else if (!c3Var.f26587g.isEmpty()) {
            if (this.f26522h.p()) {
                this.f26522h.f27025a = null;
                this.f26522h = null;
                this.f26521g = c3Var.f26587g;
                this.f26519e &= -3;
                this.f26522h = l6.alwaysUseFieldBuilders ? j() : null;
            } else {
                this.f26522h.b(c3Var.f26587g);
            }
        }
        f(c3Var);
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
        return (b3) m98mergeUnknownFields(waVar);
    }

    @Override // com.google.protobuf.j8
    public j8 setField(b4 b4Var, Object obj) {
        return (b3) g(b4Var, obj);
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.j8
    public q5 setUnknownFields(wa waVar) {
        super.setUnknownFields(waVar);
        return this;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return c3.f26583i;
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
        c3 c3VarBuildPartial = buildPartial();
        if (c3VarBuildPartial.isInitialized()) {
            return c3VarBuildPartial;
        }
        throw a.newUninitializedMessageException((k8) c3VarBuildPartial);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ n8 mergeFrom(d0 d0Var, t4 t4Var) throws Throwable {
        k(d0Var, t4Var);
        return this;
    }

    public b3(r5 r5Var, o0 o0Var) {
        super(r5Var);
        this.f26521g = Collections.emptyList();
        if (l6.alwaysUseFieldBuilders) {
            j();
        }
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public a mergeFrom(k8 k8Var) {
        if (k8Var instanceof c3) {
            l((c3) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public j8 mergeFrom(k8 k8Var) {
        if (k8Var instanceof c3) {
            l((c3) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }
}
