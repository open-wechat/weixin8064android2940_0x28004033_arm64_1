package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class e2 extends s5 {
    public Object A;
    public Object B;
    public List C;
    public p9 D;

    /* renamed from: e, reason: collision with root package name */
    public int f26652e;

    /* renamed from: f, reason: collision with root package name */
    public Object f26653f;

    /* renamed from: g, reason: collision with root package name */
    public Object f26654g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f26655h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f26656i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f26657m;

    /* renamed from: n, reason: collision with root package name */
    public int f26658n;

    /* renamed from: o, reason: collision with root package name */
    public Object f26659o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f26660p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f26661q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f26662r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f26663s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f26664t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f26665u;

    /* renamed from: v, reason: collision with root package name */
    public Object f26666v;

    /* renamed from: w, reason: collision with root package name */
    public Object f26667w;

    /* renamed from: x, reason: collision with root package name */
    public Object f26668x;

    /* renamed from: y, reason: collision with root package name */
    public Object f26669y;

    /* renamed from: z, reason: collision with root package name */
    public Object f26670z;

    public e2(o0 o0Var) {
        this.f26653f = "";
        this.f26654g = "";
        this.f26658n = 1;
        this.f26659o = "";
        this.f26665u = true;
        this.f26666v = "";
        this.f26667w = "";
        this.f26668x = "";
        this.f26669y = "";
        this.f26670z = "";
        this.A = "";
        this.B = "";
        this.C = Collections.emptyList();
        if (l6.alwaysUseFieldBuilders) {
            j();
        }
    }

    @Override // com.google.protobuf.j8
    public j8 addRepeatedField(b4 b4Var, Object obj) {
        return (e2) c(b4Var, obj);
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public k8 build() {
        g2 g2VarBuildPartial = buildPartial();
        if (g2VarBuildPartial.isInitialized()) {
            return g2VarBuildPartial;
        }
        throw a.newUninitializedMessageException((k8) g2VarBuildPartial);
    }

    public Object clone() {
        return (e2) m65clone();
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return g2.E;
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return p3.f27022y;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public g2 buildPartial() {
        g2 g2Var = new g2(this, null);
        int i16 = this.f26652e;
        int i17 = (i16 & 1) != 0 ? 1 : 0;
        g2Var.f26719f = this.f26653f;
        if ((i16 & 2) != 0) {
            i17 |= 2;
        }
        g2Var.f26720g = this.f26654g;
        if ((i16 & 4) != 0) {
            g2Var.f26721h = this.f26655h;
            i17 |= 4;
        }
        if ((i16 & 8) != 0) {
            g2Var.f26722i = this.f26656i;
            i17 |= 8;
        }
        if ((i16 & 16) != 0) {
            g2Var.f26723m = this.f26657m;
            i17 |= 16;
        }
        if ((i16 & 32) != 0) {
            i17 |= 32;
        }
        g2Var.f26724n = this.f26658n;
        if ((i16 & 64) != 0) {
            i17 |= 64;
        }
        g2Var.f26725o = this.f26659o;
        if ((i16 & 128) != 0) {
            g2Var.f26726p = this.f26660p;
            i17 |= 128;
        }
        if ((i16 & 256) != 0) {
            g2Var.f26727q = this.f26661q;
            i17 |= 256;
        }
        if ((i16 & 512) != 0) {
            g2Var.f26728r = this.f26662r;
            i17 |= 512;
        }
        if ((i16 & 1024) != 0) {
            g2Var.f26729s = this.f26663s;
            i17 |= 1024;
        }
        if ((i16 & 2048) != 0) {
            g2Var.f26730t = this.f26664t;
            i17 |= 2048;
        }
        if ((i16 & 4096) != 0) {
            i17 |= 4096;
        }
        g2Var.f26731u = this.f26665u;
        if ((i16 & 8192) != 0) {
            i17 |= 8192;
        }
        g2Var.f26732v = this.f26666v;
        if ((i16 & 16384) != 0) {
            i17 |= 16384;
        }
        g2Var.f26733w = this.f26667w;
        if ((i16 & 32768) != 0) {
            i17 |= 32768;
        }
        g2Var.f26734x = this.f26668x;
        if ((i16 & 65536) != 0) {
            i17 |= 65536;
        }
        g2Var.f26735y = this.f26669y;
        if ((i16 & 131072) != 0) {
            i17 |= 131072;
        }
        g2Var.f26736z = this.f26670z;
        if ((i16 & 262144) != 0) {
            i17 |= 262144;
        }
        g2Var.A = this.A;
        if ((i16 & 524288) != 0) {
            i17 |= 524288;
        }
        g2Var.B = this.B;
        p9 p9Var = this.D;
        if (p9Var == null) {
            if ((this.f26652e & 1048576) != 0) {
                this.C = Collections.unmodifiableList(this.C);
                this.f26652e &= -1048577;
            }
            g2Var.C = this.C;
        } else {
            g2Var.C = p9Var.g();
        }
        g2Var.f26718e = i17;
        onBuilt();
        return g2Var;
    }

    @Override // com.google.protobuf.q5
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = p3.f27023z;
        j6Var.c(g2.class, e2.class);
        return j6Var;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.p8
    public final boolean isInitialized() {
        int i16 = 0;
        while (true) {
            p9 p9Var = this.D;
            if (i16 >= (p9Var == null ? this.C.size() : p9Var.l())) {
                return e();
            }
            p9 p9Var2 = this.D;
            if (!(p9Var2 == null ? (o3) this.C.get(i16) : (o3) p9Var2.m(i16, false)).isInitialized()) {
                return false;
            }
            i16++;
        }
    }

    public final p9 j() {
        if (this.D == null) {
            this.D = new p9(this.C, (this.f26652e & 1048576) != 0, getParentForChildren(), isClean());
            this.C = null;
        }
        return this.D;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.protobuf.e2 k(com.google.protobuf.d0 r2, com.google.protobuf.t4 r3) throws java.lang.Throwable {
        /*
            r1 = this;
            com.google.protobuf.e9 r0 = com.google.protobuf.g2.F     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            com.google.protobuf.d2 r0 = (com.google.protobuf.d2) r0     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            java.lang.Object r2 = r0.parsePartialFrom(r2, r3)     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            com.google.protobuf.g2 r2 = (com.google.protobuf.g2) r2     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            r1.l(r2)
            return r1
        Le:
            r2 = move-exception
            goto L1c
        L10:
            r2 = move-exception
            com.google.protobuf.o8 r3 = r2.f27355d     // Catch: java.lang.Throwable -> Le
            com.google.protobuf.g2 r3 = (com.google.protobuf.g2) r3     // Catch: java.lang.Throwable -> Le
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.e2.k(com.google.protobuf.d0, com.google.protobuf.t4):com.google.protobuf.e2");
    }

    public e2 l(g2 g2Var) {
        if (g2Var == g2.E) {
            return this;
        }
        if ((g2Var.f26718e & 1) != 0) {
            this.f26652e |= 1;
            this.f26653f = g2Var.f26719f;
            onChanged();
        }
        if ((g2Var.f26718e & 2) != 0) {
            this.f26652e |= 2;
            this.f26654g = g2Var.f26720g;
            onChanged();
        }
        if ((g2Var.f26718e & 4) != 0) {
            boolean z16 = g2Var.f26721h;
            this.f26652e |= 4;
            this.f26655h = z16;
            onChanged();
        }
        if ((g2Var.f26718e & 8) != 0) {
            boolean z17 = g2Var.f26722i;
            this.f26652e |= 8;
            this.f26656i = z17;
            onChanged();
        }
        if ((g2Var.f26718e & 16) != 0) {
            boolean z18 = g2Var.f26723m;
            this.f26652e |= 16;
            this.f26657m = z18;
            onChanged();
        }
        if ((g2Var.f26718e & 32) != 0) {
            f2 f2VarA = f2.a(g2Var.f26724n);
            if (f2VarA == null) {
                f2VarA = f2.SPEED;
            }
            this.f26652e |= 32;
            this.f26658n = f2VarA.f26689d;
            onChanged();
        }
        if ((g2Var.f26718e & 64) != 0) {
            this.f26652e |= 64;
            this.f26659o = g2Var.f26725o;
            onChanged();
        }
        if ((g2Var.f26718e & 128) != 0) {
            boolean z19 = g2Var.f26726p;
            this.f26652e |= 128;
            this.f26660p = z19;
            onChanged();
        }
        if ((g2Var.f26718e & 256) != 0) {
            boolean z26 = g2Var.f26727q;
            this.f26652e |= 256;
            this.f26661q = z26;
            onChanged();
        }
        if ((g2Var.f26718e & 512) != 0) {
            boolean z27 = g2Var.f26728r;
            this.f26652e |= 512;
            this.f26662r = z27;
            onChanged();
        }
        if ((g2Var.f26718e & 1024) != 0) {
            boolean z28 = g2Var.f26729s;
            this.f26652e |= 1024;
            this.f26663s = z28;
            onChanged();
        }
        if ((g2Var.f26718e & 2048) != 0) {
            boolean z29 = g2Var.f26730t;
            this.f26652e |= 2048;
            this.f26664t = z29;
            onChanged();
        }
        if ((g2Var.f26718e & 4096) != 0) {
            boolean z36 = g2Var.f26731u;
            this.f26652e |= 4096;
            this.f26665u = z36;
            onChanged();
        }
        if ((g2Var.f26718e & 8192) != 0) {
            this.f26652e |= 8192;
            this.f26666v = g2Var.f26732v;
            onChanged();
        }
        if ((g2Var.f26718e & 16384) != 0) {
            this.f26652e |= 16384;
            this.f26667w = g2Var.f26733w;
            onChanged();
        }
        if (g2Var.y()) {
            this.f26652e |= 32768;
            this.f26668x = g2Var.f26734x;
            onChanged();
        }
        if (g2Var.u()) {
            this.f26652e |= 65536;
            this.f26669y = g2Var.f26735y;
            onChanged();
        }
        if (g2Var.w()) {
            this.f26652e |= 131072;
            this.f26670z = g2Var.f26736z;
            onChanged();
        }
        if (g2Var.v()) {
            this.f26652e |= 262144;
            this.A = g2Var.A;
            onChanged();
        }
        if (g2Var.x()) {
            this.f26652e |= 524288;
            this.B = g2Var.B;
            onChanged();
        }
        if (this.D == null) {
            if (!g2Var.C.isEmpty()) {
                if (this.C.isEmpty()) {
                    this.C = g2Var.C;
                    this.f26652e &= -1048577;
                } else {
                    if ((this.f26652e & 1048576) == 0) {
                        this.C = new ArrayList(this.C);
                        this.f26652e |= 1048576;
                    }
                    this.C.addAll(g2Var.C);
                }
                onChanged();
            }
        } else if (!g2Var.C.isEmpty()) {
            if (this.D.p()) {
                this.D.f27025a = null;
                this.D = null;
                this.C = g2Var.C;
                this.f26652e &= -1048577;
                this.D = l6.alwaysUseFieldBuilders ? j() : null;
            } else {
                this.D.b(g2Var.C);
            }
        }
        f(g2Var);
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
    public a m66mergeUnknownFields(wa waVar) {
        return (e2) m66mergeUnknownFields(waVar);
    }

    @Override // com.google.protobuf.j8
    public j8 setField(b4 b4Var, Object obj) {
        return (e2) g(b4Var, obj);
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.j8
    public q5 setUnknownFields(wa waVar) {
        super.setUnknownFields(waVar);
        return this;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        return g2.E;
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
        g2 g2VarBuildPartial = buildPartial();
        if (g2VarBuildPartial.isInitialized()) {
            return g2VarBuildPartial;
        }
        throw a.newUninitializedMessageException((k8) g2VarBuildPartial);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ n8 mergeFrom(d0 d0Var, t4 t4Var) throws Throwable {
        k(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public a mergeFrom(k8 k8Var) {
        if (k8Var instanceof g2) {
            l((g2) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public j8 mergeFrom(k8 k8Var) {
        if (k8Var instanceof g2) {
            l((g2) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }

    public e2(r5 r5Var, o0 o0Var) {
        super(r5Var);
        this.f26653f = "";
        this.f26654g = "";
        this.f26658n = 1;
        this.f26659o = "";
        this.f26665u = true;
        this.f26666v = "";
        this.f26667w = "";
        this.f26668x = "";
        this.f26669y = "";
        this.f26670z = "";
        this.A = "";
        this.B = "";
        this.C = Collections.emptyList();
        if (l6.alwaysUseFieldBuilders) {
            j();
        }
    }
}
