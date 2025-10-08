package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class v2 extends s5 {

    /* renamed from: e */
    public int f27218e;

    /* renamed from: f */
    public List f27219f;

    /* renamed from: g */
    public p9 f27220g;

    public v2(o0 o0Var) {
        this.f27219f = Collections.emptyList();
        if (l6.alwaysUseFieldBuilders) {
            j();
        }
    }

    @Override // com.google.protobuf.j8
    public j8 addRepeatedField(b4 b4Var, Object obj) {
        return (v2) c(b4Var, obj);
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public k8 build() {
        w2 w2VarBuildPartial = buildPartial();
        if (w2VarBuildPartial.isInitialized()) {
            return w2VarBuildPartial;
        }
        throw a.newUninitializedMessageException((k8) w2VarBuildPartial);
    }

    public Object clone() {
        return (v2) m361clone();
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return w2.f27258g;
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return p3.E;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    /* renamed from: i */
    public w2 buildPartial() {
        w2 w2Var = new w2(this, null);
        int i16 = this.f27218e;
        p9 p9Var = this.f27220g;
        if (p9Var == null) {
            if ((i16 & 1) != 0) {
                this.f27219f = Collections.unmodifiableList(this.f27219f);
                this.f27218e &= -2;
            }
            w2Var.f27260e = this.f27219f;
        } else {
            w2Var.f27260e = p9Var.g();
        }
        onBuilt();
        return w2Var;
    }

    @Override // com.google.protobuf.q5
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = p3.F;
        j6Var.c(w2.class, v2.class);
        return j6Var;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.p8
    public final boolean isInitialized() {
        int i16 = 0;
        while (true) {
            p9 p9Var = this.f27220g;
            if (i16 >= (p9Var == null ? this.f27219f.size() : p9Var.l())) {
                return e();
            }
            p9 p9Var2 = this.f27220g;
            if (!(p9Var2 == null ? (o3) this.f27219f.get(i16) : (o3) p9Var2.m(i16, false)).isInitialized()) {
                return false;
            }
            i16++;
        }
    }

    public final p9 j() {
        if (this.f27220g == null) {
            this.f27220g = new p9(this.f27219f, (this.f27218e & 1) != 0, getParentForChildren(), isClean());
            this.f27219f = null;
        }
        return this.f27220g;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.protobuf.v2 k(com.google.protobuf.d0 r2, com.google.protobuf.t4 r3) throws java.lang.Throwable {
        /*
            r1 = this;
            com.google.protobuf.e9 r0 = com.google.protobuf.w2.f27259h     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            com.google.protobuf.u2 r0 = (com.google.protobuf.u2) r0     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            java.lang.Object r2 = r0.parsePartialFrom(r2, r3)     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            com.google.protobuf.w2 r2 = (com.google.protobuf.w2) r2     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            r1.l(r2)
            return r1
        Le:
            r2 = move-exception
            goto L1c
        L10:
            r2 = move-exception
            com.google.protobuf.o8 r3 = r2.f27355d     // Catch: java.lang.Throwable -> Le
            com.google.protobuf.w2 r3 = (com.google.protobuf.w2) r3     // Catch: java.lang.Throwable -> Le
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.v2.k(com.google.protobuf.d0, com.google.protobuf.t4):com.google.protobuf.v2");
    }

    public v2 l(w2 w2Var) {
        if (w2Var == w2.f27258g) {
            return this;
        }
        if (this.f27220g == null) {
            if (!w2Var.f27260e.isEmpty()) {
                if (this.f27219f.isEmpty()) {
                    this.f27219f = w2Var.f27260e;
                    this.f27218e &= -2;
                } else {
                    if ((this.f27218e & 1) == 0) {
                        this.f27219f = new ArrayList(this.f27219f);
                        this.f27218e |= 1;
                    }
                    this.f27219f.addAll(w2Var.f27260e);
                }
                onChanged();
            }
        } else if (!w2Var.f27260e.isEmpty()) {
            if (this.f27220g.p()) {
                this.f27220g.f27025a = null;
                this.f27220g = null;
                this.f27219f = w2Var.f27260e;
                this.f27218e &= -2;
                this.f27220g = l6.alwaysUseFieldBuilders ? j() : null;
            } else {
                this.f27220g.b(w2Var.f27260e);
            }
        }
        f(w2Var);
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
        return (v2) m362mergeUnknownFields(waVar);
    }

    @Override // com.google.protobuf.j8
    public j8 setField(b4 b4Var, Object obj) {
        return (v2) g(b4Var, obj);
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.j8
    public q5 setUnknownFields(wa waVar) {
        super.setUnknownFields(waVar);
        return this;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return w2.f27258g;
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
        w2 w2VarBuildPartial = buildPartial();
        if (w2VarBuildPartial.isInitialized()) {
            return w2VarBuildPartial;
        }
        throw a.newUninitializedMessageException((k8) w2VarBuildPartial);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ n8 mergeFrom(d0 d0Var, t4 t4Var) throws Throwable {
        k(d0Var, t4Var);
        return this;
    }

    public v2(r5 r5Var, o0 o0Var) {
        super(r5Var);
        this.f27219f = Collections.emptyList();
        if (l6.alwaysUseFieldBuilders) {
            j();
        }
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public a mergeFrom(k8 k8Var) {
        if (k8Var instanceof w2) {
            l((w2) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public j8 mergeFrom(k8 k8Var) {
        if (k8Var instanceof w2) {
            l((w2) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }
}
