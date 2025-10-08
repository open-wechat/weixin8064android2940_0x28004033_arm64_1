package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class o2 extends s5 {

    /* renamed from: e */
    public int f26963e;

    /* renamed from: f */
    public boolean f26964f;

    /* renamed from: g */
    public int f26965g;

    /* renamed from: h */
    public List f26966h;

    /* renamed from: i */
    public p9 f26967i;

    public o2(o0 o0Var) {
        this.f26965g = 0;
        this.f26966h = Collections.emptyList();
        if (l6.alwaysUseFieldBuilders) {
            j();
        }
    }

    @Override // com.google.protobuf.j8
    public j8 addRepeatedField(b4 b4Var, Object obj) {
        return (o2) c(b4Var, obj);
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public k8 build() {
        q2 q2VarBuildPartial = buildPartial();
        if (q2VarBuildPartial.isInitialized()) {
            return q2VarBuildPartial;
        }
        throw a.newUninitializedMessageException((k8) q2VarBuildPartial);
    }

    public Object clone() {
        return (o2) m361clone();
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return q2.f27055m;
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return p3.M;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    /* renamed from: i */
    public q2 buildPartial() {
        int i16;
        q2 q2Var = new q2(this, null);
        int i17 = this.f26963e;
        if ((i17 & 1) != 0) {
            q2Var.f27058f = this.f26964f;
            i16 = 1;
        } else {
            i16 = 0;
        }
        if ((i17 & 2) != 0) {
            i16 |= 2;
        }
        q2Var.f27059g = this.f26965g;
        p9 p9Var = this.f26967i;
        if (p9Var == null) {
            if ((i17 & 4) != 0) {
                this.f26966h = Collections.unmodifiableList(this.f26966h);
                this.f26963e &= -5;
            }
            q2Var.f27060h = this.f26966h;
        } else {
            q2Var.f27060h = p9Var.g();
        }
        q2Var.f27057e = i16;
        onBuilt();
        return q2Var;
    }

    @Override // com.google.protobuf.q5
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = p3.N;
        j6Var.c(q2.class, o2.class);
        return j6Var;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.p8
    public final boolean isInitialized() {
        int i16 = 0;
        while (true) {
            p9 p9Var = this.f26967i;
            if (i16 >= (p9Var == null ? this.f26966h.size() : p9Var.l())) {
                return e();
            }
            p9 p9Var2 = this.f26967i;
            if (!(p9Var2 == null ? (o3) this.f26966h.get(i16) : (o3) p9Var2.m(i16, false)).isInitialized()) {
                return false;
            }
            i16++;
        }
    }

    public final p9 j() {
        if (this.f26967i == null) {
            this.f26967i = new p9(this.f26966h, (this.f26963e & 4) != 0, getParentForChildren(), isClean());
            this.f26966h = null;
        }
        return this.f26967i;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.protobuf.o2 k(com.google.protobuf.d0 r2, com.google.protobuf.t4 r3) throws java.lang.Throwable {
        /*
            r1 = this;
            com.google.protobuf.e9 r0 = com.google.protobuf.q2.f27056n     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            com.google.protobuf.n2 r0 = (com.google.protobuf.n2) r0     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            java.lang.Object r2 = r0.parsePartialFrom(r2, r3)     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            com.google.protobuf.q2 r2 = (com.google.protobuf.q2) r2     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            r1.l(r2)
            return r1
        Le:
            r2 = move-exception
            goto L1c
        L10:
            r2 = move-exception
            com.google.protobuf.o8 r3 = r2.f27355d     // Catch: java.lang.Throwable -> Le
            com.google.protobuf.q2 r3 = (com.google.protobuf.q2) r3     // Catch: java.lang.Throwable -> Le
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.o2.k(com.google.protobuf.d0, com.google.protobuf.t4):com.google.protobuf.o2");
    }

    public o2 l(q2 q2Var) {
        if (q2Var == q2.f27055m) {
            return this;
        }
        if ((q2Var.f27057e & 1) != 0) {
            boolean z16 = q2Var.f27058f;
            this.f26963e |= 1;
            this.f26964f = z16;
            onChanged();
        }
        if ((q2Var.f27057e & 2) != 0) {
            p2 p2VarA = p2.a(q2Var.f27059g);
            if (p2VarA == null) {
                p2VarA = p2.IDEMPOTENCY_UNKNOWN;
            }
            this.f26963e |= 2;
            this.f26965g = p2VarA.f26996d;
            onChanged();
        }
        if (this.f26967i == null) {
            if (!q2Var.f27060h.isEmpty()) {
                if (this.f26966h.isEmpty()) {
                    this.f26966h = q2Var.f27060h;
                    this.f26963e &= -5;
                } else {
                    if ((this.f26963e & 4) == 0) {
                        this.f26966h = new ArrayList(this.f26966h);
                        this.f26963e |= 4;
                    }
                    this.f26966h.addAll(q2Var.f27060h);
                }
                onChanged();
            }
        } else if (!q2Var.f27060h.isEmpty()) {
            if (this.f26967i.p()) {
                this.f26967i.f27025a = null;
                this.f26967i = null;
                this.f26966h = q2Var.f27060h;
                this.f26963e &= -5;
                this.f26967i = l6.alwaysUseFieldBuilders ? j() : null;
            } else {
                this.f26967i.b(q2Var.f27060h);
            }
        }
        f(q2Var);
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
        return (o2) m362mergeUnknownFields(waVar);
    }

    @Override // com.google.protobuf.j8
    public j8 setField(b4 b4Var, Object obj) {
        return (o2) g(b4Var, obj);
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.j8
    public q5 setUnknownFields(wa waVar) {
        super.setUnknownFields(waVar);
        return this;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return q2.f27055m;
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
        q2 q2VarBuildPartial = buildPartial();
        if (q2VarBuildPartial.isInitialized()) {
            return q2VarBuildPartial;
        }
        throw a.newUninitializedMessageException((k8) q2VarBuildPartial);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ n8 mergeFrom(d0 d0Var, t4 t4Var) throws Throwable {
        k(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public a mergeFrom(k8 k8Var) {
        if (k8Var instanceof q2) {
            l((q2) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }

    public o2(r5 r5Var, o0 o0Var) {
        super(r5Var);
        this.f26965g = 0;
        this.f26966h = Collections.emptyList();
        if (l6.alwaysUseFieldBuilders) {
            j();
        }
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public j8 mergeFrom(k8 k8Var) {
        if (k8Var instanceof q2) {
            l((q2) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }
}
