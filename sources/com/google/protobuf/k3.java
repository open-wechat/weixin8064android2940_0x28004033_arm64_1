package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class k3 extends q5 implements r8 {

    /* renamed from: d */
    public int f26865d;

    /* renamed from: e */
    public List f26866e;

    /* renamed from: f */
    public p9 f26867f;

    /* renamed from: g */
    public Object f26868g;

    /* renamed from: h */
    public long f26869h;

    /* renamed from: i */
    public long f26870i;

    /* renamed from: m */
    public double f26871m;

    /* renamed from: n */
    public y f26872n;

    /* renamed from: o */
    public Object f26873o;

    public k3(o0 o0Var) {
        super(null);
        this.f26866e = Collections.emptyList();
        this.f26868g = "";
        this.f26872n = y.f27328e;
        this.f26873o = "";
        if (l6.alwaysUseFieldBuilders) {
            d();
        }
    }

    @Override // com.google.protobuf.j8
    public j8 addRepeatedField(b4 b4Var, Object obj) {
        addRepeatedField(b4Var, obj);
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public k8 build() {
        o3 o3VarBuildPartial = buildPartial();
        if (o3VarBuildPartial.isInitialized()) {
            return o3VarBuildPartial;
        }
        throw a.newUninitializedMessageException((k8) o3VarBuildPartial);
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    /* renamed from: c */
    public o3 buildPartial() {
        o3 o3Var = new o3(this, null);
        int i16 = this.f26865d;
        p9 p9Var = this.f26867f;
        if (p9Var == null) {
            if ((i16 & 1) != 0) {
                this.f26866e = Collections.unmodifiableList(this.f26866e);
                this.f26865d &= -2;
            }
            o3Var.f26971e = this.f26866e;
        } else {
            o3Var.f26971e = p9Var.g();
        }
        int i17 = (i16 & 2) != 0 ? 1 : 0;
        o3Var.f26972f = this.f26868g;
        if ((i16 & 4) != 0) {
            o3Var.f26973g = this.f26869h;
            i17 |= 2;
        }
        if ((i16 & 8) != 0) {
            o3Var.f26974h = this.f26870i;
            i17 |= 4;
        }
        if ((i16 & 16) != 0) {
            o3Var.f26975i = this.f26871m;
            i17 |= 8;
        }
        if ((i16 & 32) != 0) {
            i17 |= 16;
        }
        o3Var.f26976m = this.f26872n;
        if ((i16 & 64) != 0) {
            i17 |= 32;
        }
        o3Var.f26977n = this.f26873o;
        o3Var.f26970d = i17;
        onBuilt();
        return o3Var;
    }

    public Object clone() {
        return (k3) m97clone();
    }

    public final p9 d() {
        if (this.f26867f == null) {
            this.f26867f = new p9(this.f26866e, (this.f26865d & 1) != 0, getParentForChildren(), isClean());
            this.f26866e = null;
        }
        return this.f26867f;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.protobuf.k3 e(com.google.protobuf.d0 r2, com.google.protobuf.t4 r3) throws java.lang.Throwable {
        /*
            r1 = this;
            com.google.protobuf.e9 r0 = com.google.protobuf.o3.f26969q     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            com.google.protobuf.j3 r0 = (com.google.protobuf.j3) r0     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            java.lang.Object r2 = r0.parsePartialFrom(r2, r3)     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            com.google.protobuf.o3 r2 = (com.google.protobuf.o3) r2     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            r1.f(r2)
            return r1
        Le:
            r2 = move-exception
            goto L1c
        L10:
            r2 = move-exception
            com.google.protobuf.o8 r3 = r2.f27355d     // Catch: java.lang.Throwable -> Le
            com.google.protobuf.o3 r3 = (com.google.protobuf.o3) r3     // Catch: java.lang.Throwable -> Le
            java.io.IOException r2 = r2.j()     // Catch: java.lang.Throwable -> L1a
            throw r2     // Catch: java.lang.Throwable -> L1a
        L1a:
            r2 = move-exception
            goto L1d
        L1c:
            r3 = 0
        L1d:
            if (r3 == 0) goto L22
            r1.f(r3)
        L22:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.k3.e(com.google.protobuf.d0, com.google.protobuf.t4):com.google.protobuf.k3");
    }

    public k3 f(o3 o3Var) {
        if (o3Var == o3.f26968p) {
            return this;
        }
        if (this.f26867f == null) {
            if (!o3Var.f26971e.isEmpty()) {
                if (this.f26866e.isEmpty()) {
                    this.f26866e = o3Var.f26971e;
                    this.f26865d &= -2;
                } else {
                    if ((this.f26865d & 1) == 0) {
                        this.f26866e = new ArrayList(this.f26866e);
                        this.f26865d |= 1;
                    }
                    this.f26866e.addAll(o3Var.f26971e);
                }
                onChanged();
            }
        } else if (!o3Var.f26971e.isEmpty()) {
            if (this.f26867f.p()) {
                this.f26867f.f27025a = null;
                this.f26867f = null;
                this.f26866e = o3Var.f26971e;
                this.f26865d &= -2;
                this.f26867f = l6.alwaysUseFieldBuilders ? d() : null;
            } else {
                this.f26867f.b(o3Var.f26971e);
            }
        }
        if ((o3Var.f26970d & 1) != 0) {
            this.f26865d |= 2;
            this.f26868g = o3Var.f26972f;
            onChanged();
        }
        if ((o3Var.f26970d & 2) != 0) {
            long j16 = o3Var.f26973g;
            this.f26865d |= 4;
            this.f26869h = j16;
            onChanged();
        }
        if ((o3Var.f26970d & 4) != 0) {
            long j17 = o3Var.f26974h;
            this.f26865d |= 8;
            this.f26870i = j17;
            onChanged();
        }
        if ((o3Var.f26970d & 8) != 0) {
            double d16 = o3Var.f26975i;
            this.f26865d |= 16;
            this.f26871m = d16;
            onChanged();
        }
        if ((o3Var.f26970d & 16) != 0) {
            y yVar = o3Var.f26976m;
            yVar.getClass();
            this.f26865d |= 32;
            this.f26872n = yVar;
            onChanged();
        }
        if ((o3Var.f26970d & 32) != 0) {
            this.f26865d |= 64;
            this.f26873o = o3Var.f26977n;
            onChanged();
        }
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return o3.f26968p;
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return p3.O;
    }

    @Override // com.google.protobuf.q5
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = p3.P;
        j6Var.c(o3.class, k3.class);
        return j6Var;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.p8
    public final boolean isInitialized() {
        int i16 = 0;
        while (true) {
            p9 p9Var = this.f26867f;
            if (i16 >= (p9Var == null ? this.f26866e.size() : p9Var.l())) {
                return true;
            }
            p9 p9Var2 = this.f26867f;
            if (!(p9Var2 == null ? (n3) this.f26866e.get(i16) : (n3) p9Var2.m(i16, false)).isInitialized()) {
                return false;
            }
            i16++;
        }
    }

    @Override // com.google.protobuf.a, com.google.protobuf.e, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ a mergeFrom(d0 d0Var, t4 t4Var) throws Throwable {
        e(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a
    /* renamed from: mergeUnknownFields */
    public a m98mergeUnknownFields(wa waVar) {
        return (k3) m98mergeUnknownFields(waVar);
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
        return o3.f26968p;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.e, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ e mergeFrom(d0 d0Var, t4 t4Var) throws Throwable {
        e(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.j8
    public j8 setUnknownFields(wa waVar) {
        super.setUnknownFields(waVar);
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ j8 mergeFrom(d0 d0Var, t4 t4Var) throws Throwable {
        e(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public o8 build() {
        o3 o3VarBuildPartial = buildPartial();
        if (o3VarBuildPartial.isInitialized()) {
            return o3VarBuildPartial;
        }
        throw a.newUninitializedMessageException((k8) o3VarBuildPartial);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ n8 mergeFrom(d0 d0Var, t4 t4Var) throws Throwable {
        e(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public a mergeFrom(k8 k8Var) {
        if (k8Var instanceof o3) {
            f((o3) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }

    public k3(r5 r5Var, o0 o0Var) {
        super(r5Var);
        this.f26866e = Collections.emptyList();
        this.f26868g = "";
        this.f26872n = y.f27328e;
        this.f26873o = "";
        if (l6.alwaysUseFieldBuilders) {
            d();
        }
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public j8 mergeFrom(k8 k8Var) {
        if (k8Var instanceof o3) {
            f((o3) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }
}
