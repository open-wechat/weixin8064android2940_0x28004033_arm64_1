package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class l1 extends s5 {

    /* renamed from: e */
    public int f26890e;

    /* renamed from: f */
    public boolean f26891f;

    /* renamed from: g */
    public List f26892g;

    /* renamed from: h */
    public p9 f26893h;

    public l1(o0 o0Var) {
        this.f26892g = Collections.emptyList();
        if (l6.alwaysUseFieldBuilders) {
            j();
        }
    }

    @Override // com.google.protobuf.j8
    public j8 addRepeatedField(b4 b4Var, Object obj) {
        return (l1) c(b4Var, obj);
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public k8 build() {
        m1 m1VarBuildPartial = buildPartial();
        if (m1VarBuildPartial.isInitialized()) {
            return m1VarBuildPartial;
        }
        throw a.newUninitializedMessageException((k8) m1VarBuildPartial);
    }

    public Object clone() {
        return (l1) m361clone();
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return m1.f26924i;
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return p3.I;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    /* renamed from: i */
    public m1 buildPartial() {
        int i16;
        m1 m1Var = new m1(this, null);
        int i17 = this.f26890e;
        if ((i17 & 1) != 0) {
            m1Var.f26927f = this.f26891f;
            i16 = 1;
        } else {
            i16 = 0;
        }
        p9 p9Var = this.f26893h;
        if (p9Var == null) {
            if ((i17 & 2) != 0) {
                this.f26892g = Collections.unmodifiableList(this.f26892g);
                this.f26890e &= -3;
            }
            m1Var.f26928g = this.f26892g;
        } else {
            m1Var.f26928g = p9Var.g();
        }
        m1Var.f26926e = i16;
        onBuilt();
        return m1Var;
    }

    @Override // com.google.protobuf.q5
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = p3.f26997J;
        j6Var.c(m1.class, l1.class);
        return j6Var;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.p8
    public final boolean isInitialized() {
        int i16 = 0;
        while (true) {
            p9 p9Var = this.f26893h;
            if (i16 >= (p9Var == null ? this.f26892g.size() : p9Var.l())) {
                return e();
            }
            p9 p9Var2 = this.f26893h;
            if (!(p9Var2 == null ? (o3) this.f26892g.get(i16) : (o3) p9Var2.m(i16, false)).isInitialized()) {
                return false;
            }
            i16++;
        }
    }

    public final p9 j() {
        if (this.f26893h == null) {
            this.f26893h = new p9(this.f26892g, (this.f26890e & 2) != 0, getParentForChildren(), isClean());
            this.f26892g = null;
        }
        return this.f26893h;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.protobuf.l1 k(com.google.protobuf.d0 r2, com.google.protobuf.t4 r3) throws java.lang.Throwable {
        /*
            r1 = this;
            com.google.protobuf.e9 r0 = com.google.protobuf.m1.f26925m     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            com.google.protobuf.k1 r0 = (com.google.protobuf.k1) r0     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            java.lang.Object r2 = r0.parsePartialFrom(r2, r3)     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            com.google.protobuf.m1 r2 = (com.google.protobuf.m1) r2     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            r1.l(r2)
            return r1
        Le:
            r2 = move-exception
            goto L1c
        L10:
            r2 = move-exception
            com.google.protobuf.o8 r3 = r2.f27355d     // Catch: java.lang.Throwable -> Le
            com.google.protobuf.m1 r3 = (com.google.protobuf.m1) r3     // Catch: java.lang.Throwable -> Le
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.l1.k(com.google.protobuf.d0, com.google.protobuf.t4):com.google.protobuf.l1");
    }

    public l1 l(m1 m1Var) {
        if (m1Var == m1.f26924i) {
            return this;
        }
        if ((m1Var.f26926e & 1) != 0) {
            boolean z16 = m1Var.f26927f;
            this.f26890e = 1 | this.f26890e;
            this.f26891f = z16;
            onChanged();
        }
        if (this.f26893h == null) {
            if (!m1Var.f26928g.isEmpty()) {
                if (this.f26892g.isEmpty()) {
                    this.f26892g = m1Var.f26928g;
                    this.f26890e &= -3;
                } else {
                    if ((this.f26890e & 2) == 0) {
                        this.f26892g = new ArrayList(this.f26892g);
                        this.f26890e |= 2;
                    }
                    this.f26892g.addAll(m1Var.f26928g);
                }
                onChanged();
            }
        } else if (!m1Var.f26928g.isEmpty()) {
            if (this.f26893h.p()) {
                this.f26893h.f27025a = null;
                this.f26893h = null;
                this.f26892g = m1Var.f26928g;
                this.f26890e &= -3;
                this.f26893h = l6.alwaysUseFieldBuilders ? j() : null;
            } else {
                this.f26893h.b(m1Var.f26928g);
            }
        }
        f(m1Var);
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
        return (l1) m362mergeUnknownFields(waVar);
    }

    @Override // com.google.protobuf.j8
    public j8 setField(b4 b4Var, Object obj) {
        return (l1) g(b4Var, obj);
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.j8
    public q5 setUnknownFields(wa waVar) {
        super.setUnknownFields(waVar);
        return this;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return m1.f26924i;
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
        m1 m1VarBuildPartial = buildPartial();
        if (m1VarBuildPartial.isInitialized()) {
            return m1VarBuildPartial;
        }
        throw a.newUninitializedMessageException((k8) m1VarBuildPartial);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ n8 mergeFrom(d0 d0Var, t4 t4Var) throws Throwable {
        k(d0Var, t4Var);
        return this;
    }

    public l1(r5 r5Var, o0 o0Var) {
        super(r5Var);
        this.f26892g = Collections.emptyList();
        if (l6.alwaysUseFieldBuilders) {
            j();
        }
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public a mergeFrom(k8 k8Var) {
        if (k8Var instanceof m1) {
            l((m1) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public j8 mergeFrom(k8 k8Var) {
        if (k8Var instanceof m1) {
            l((m1) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }
}
