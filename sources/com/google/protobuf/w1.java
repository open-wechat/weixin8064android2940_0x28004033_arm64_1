package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class w1 extends s5 {

    /* renamed from: e */
    public int f27249e;

    /* renamed from: f */
    public int f27250f;

    /* renamed from: g */
    public boolean f27251g;

    /* renamed from: h */
    public int f27252h;

    /* renamed from: i */
    public boolean f27253i;

    /* renamed from: m */
    public boolean f27254m;

    /* renamed from: n */
    public boolean f27255n;

    /* renamed from: o */
    public List f27256o;

    /* renamed from: p */
    public p9 f27257p;

    public w1(o0 o0Var) {
        this.f27250f = 0;
        this.f27252h = 0;
        this.f27256o = Collections.emptyList();
        if (l6.alwaysUseFieldBuilders) {
            j();
        }
    }

    @Override // com.google.protobuf.j8
    public j8 addRepeatedField(b4 b4Var, Object obj) {
        return (w1) c(b4Var, obj);
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public k8 build() {
        z1 z1VarBuildPartial = buildPartial();
        if (z1VarBuildPartial.isInitialized()) {
            return z1VarBuildPartial;
        }
        throw a.newUninitializedMessageException((k8) z1VarBuildPartial);
    }

    public Object clone() {
        return (w1) m361clone();
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return z1.f27374q;
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return p3.C;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    /* renamed from: i */
    public z1 buildPartial() {
        z1 z1Var = new z1(this, null);
        int i16 = this.f27249e;
        int i17 = (i16 & 1) != 0 ? 1 : 0;
        z1Var.f27377f = this.f27250f;
        if ((i16 & 2) != 0) {
            z1Var.f27378g = this.f27251g;
            i17 |= 2;
        }
        if ((i16 & 4) != 0) {
            i17 |= 4;
        }
        z1Var.f27379h = this.f27252h;
        if ((i16 & 8) != 0) {
            z1Var.f27380i = this.f27253i;
            i17 |= 8;
        }
        if ((i16 & 16) != 0) {
            z1Var.f27381m = this.f27254m;
            i17 |= 16;
        }
        if ((i16 & 32) != 0) {
            z1Var.f27382n = this.f27255n;
            i17 |= 32;
        }
        p9 p9Var = this.f27257p;
        if (p9Var == null) {
            if ((i16 & 64) != 0) {
                this.f27256o = Collections.unmodifiableList(this.f27256o);
                this.f27249e &= -65;
            }
            z1Var.f27383o = this.f27256o;
        } else {
            z1Var.f27383o = p9Var.g();
        }
        z1Var.f27376e = i17;
        onBuilt();
        return z1Var;
    }

    @Override // com.google.protobuf.q5
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = p3.D;
        j6Var.c(z1.class, w1.class);
        return j6Var;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.p8
    public final boolean isInitialized() {
        int i16 = 0;
        while (true) {
            p9 p9Var = this.f27257p;
            if (i16 >= (p9Var == null ? this.f27256o.size() : p9Var.l())) {
                return e();
            }
            p9 p9Var2 = this.f27257p;
            if (!(p9Var2 == null ? (o3) this.f27256o.get(i16) : (o3) p9Var2.m(i16, false)).isInitialized()) {
                return false;
            }
            i16++;
        }
    }

    public final p9 j() {
        if (this.f27257p == null) {
            this.f27257p = new p9(this.f27256o, (this.f27249e & 64) != 0, getParentForChildren(), isClean());
            this.f27256o = null;
        }
        return this.f27257p;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.protobuf.w1 k(com.google.protobuf.d0 r2, com.google.protobuf.t4 r3) throws java.lang.Throwable {
        /*
            r1 = this;
            com.google.protobuf.e9 r0 = com.google.protobuf.z1.f27375r     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            com.google.protobuf.v1 r0 = (com.google.protobuf.v1) r0     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            java.lang.Object r2 = r0.parsePartialFrom(r2, r3)     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            com.google.protobuf.z1 r2 = (com.google.protobuf.z1) r2     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            r1.l(r2)
            return r1
        Le:
            r2 = move-exception
            goto L1c
        L10:
            r2 = move-exception
            com.google.protobuf.o8 r3 = r2.f27355d     // Catch: java.lang.Throwable -> Le
            com.google.protobuf.z1 r3 = (com.google.protobuf.z1) r3     // Catch: java.lang.Throwable -> Le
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.w1.k(com.google.protobuf.d0, com.google.protobuf.t4):com.google.protobuf.w1");
    }

    public w1 l(z1 z1Var) {
        if (z1Var == z1.f27374q) {
            return this;
        }
        if ((z1Var.f27376e & 1) != 0) {
            x1 x1VarA = x1.a(z1Var.f27377f);
            if (x1VarA == null) {
                x1VarA = x1.STRING;
            }
            this.f27249e |= 1;
            this.f27250f = x1VarA.f27287d;
            onChanged();
        }
        if (z1Var.k()) {
            boolean z16 = z1Var.f27378g;
            this.f27249e |= 2;
            this.f27251g = z16;
            onChanged();
        }
        if ((z1Var.f27376e & 4) != 0) {
            y1 y1VarA = y1.a(z1Var.f27379h);
            if (y1VarA == null) {
                y1VarA = y1.JS_NORMAL;
            }
            this.f27249e |= 4;
            this.f27252h = y1VarA.f27335d;
            onChanged();
        }
        if ((z1Var.f27376e & 8) != 0) {
            boolean z17 = z1Var.f27380i;
            this.f27249e |= 8;
            this.f27253i = z17;
            onChanged();
        }
        if ((z1Var.f27376e & 16) != 0) {
            boolean z18 = z1Var.f27381m;
            this.f27249e |= 16;
            this.f27254m = z18;
            onChanged();
        }
        if ((z1Var.f27376e & 32) != 0) {
            boolean z19 = z1Var.f27382n;
            this.f27249e |= 32;
            this.f27255n = z19;
            onChanged();
        }
        if (this.f27257p == null) {
            if (!z1Var.f27383o.isEmpty()) {
                if (this.f27256o.isEmpty()) {
                    this.f27256o = z1Var.f27383o;
                    this.f27249e &= -65;
                } else {
                    if ((this.f27249e & 64) == 0) {
                        this.f27256o = new ArrayList(this.f27256o);
                        this.f27249e |= 64;
                    }
                    this.f27256o.addAll(z1Var.f27383o);
                }
                onChanged();
            }
        } else if (!z1Var.f27383o.isEmpty()) {
            if (this.f27257p.p()) {
                this.f27257p.f27025a = null;
                this.f27257p = null;
                this.f27256o = z1Var.f27383o;
                this.f27249e &= -65;
                this.f27257p = l6.alwaysUseFieldBuilders ? j() : null;
            } else {
                this.f27257p.b(z1Var.f27383o);
            }
        }
        f(z1Var);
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
        return (w1) m362mergeUnknownFields(waVar);
    }

    @Override // com.google.protobuf.j8
    public j8 setField(b4 b4Var, Object obj) {
        return (w1) g(b4Var, obj);
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.j8
    public q5 setUnknownFields(wa waVar) {
        super.setUnknownFields(waVar);
        return this;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return z1.f27374q;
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
        z1 z1VarBuildPartial = buildPartial();
        if (z1VarBuildPartial.isInitialized()) {
            return z1VarBuildPartial;
        }
        throw a.newUninitializedMessageException((k8) z1VarBuildPartial);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ n8 mergeFrom(d0 d0Var, t4 t4Var) throws Throwable {
        k(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public a mergeFrom(k8 k8Var) {
        if (k8Var instanceof z1) {
            l((z1) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }

    public w1(r5 r5Var, o0 o0Var) {
        super(r5Var);
        this.f27250f = 0;
        this.f27252h = 0;
        this.f27256o = Collections.emptyList();
        if (l6.alwaysUseFieldBuilders) {
            j();
        }
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public j8 mergeFrom(k8 k8Var) {
        if (k8Var instanceof z1) {
            l((z1) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }
}
