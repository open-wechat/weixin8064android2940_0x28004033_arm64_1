package com.tencent.mm.flutter.plugin.proto;

import com.google.protobuf.b4;
import com.google.protobuf.j6;
import com.google.protobuf.j8;
import com.google.protobuf.k8;
import com.google.protobuf.l6;
import com.google.protobuf.n8;
import com.google.protobuf.o8;
import com.google.protobuf.q5;
import com.google.protobuf.r3;
import com.google.protobuf.r5;
import com.google.protobuf.r8;
import com.google.protobuf.t4;
import com.google.protobuf.t9;
import com.google.protobuf.wa;

/* loaded from: classes14.dex */
public final class i extends q5 implements r8 {

    /* renamed from: d */
    public int f63991d;

    /* renamed from: e */
    public int f63992e;

    /* renamed from: f */
    public Object f63993f;

    /* renamed from: g */
    public Object f63994g;

    /* renamed from: h */
    public k0 f63995h;

    /* renamed from: i */
    public t9 f63996i;

    /* renamed from: m */
    public boolean f63997m;

    /* renamed from: n */
    public Object f63998n;

    public i(g gVar) {
        super(null);
        this.f63993f = "";
        this.f63994g = "";
        this.f63998n = "";
        maybeForceBuilderInitialization();
    }

    @Override // com.google.protobuf.j8
    public j8 addRepeatedField(b4 b4Var, Object obj) {
        addRepeatedField(b4Var, obj);
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    /* renamed from: c */
    public j build() {
        j jVarBuildPartial = buildPartial();
        if (jVarBuildPartial.isInitialized()) {
            return jVarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) jVarBuildPartial);
    }

    public Object clone() {
        return (i) m393clone();
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    /* renamed from: d */
    public j buildPartial() {
        int i16;
        j jVar = new j(this, null);
        int i17 = this.f63991d;
        if ((i17 & 1) != 0) {
            jVar.f64002e = this.f63992e;
            i16 = 1;
        } else {
            i16 = 0;
        }
        if ((i17 & 2) != 0) {
            i16 |= 2;
        }
        jVar.f64003f = this.f63993f;
        if ((i17 & 4) != 0) {
            i16 |= 4;
        }
        jVar.f64004g = this.f63994g;
        if ((i17 & 8) != 0) {
            t9 t9Var = this.f63996i;
            if (t9Var == null) {
                jVar.f64005h = this.f63995h;
            } else {
                jVar.f64005h = (k0) t9Var.b();
            }
            i16 |= 8;
        }
        if ((i17 & 16) != 0) {
            jVar.f64006i = this.f63997m;
            i16 |= 16;
        }
        if ((i17 & 32) != 0) {
            i16 |= 32;
        }
        jVar.f64007m = this.f63998n;
        jVar.f64001d = i16;
        onBuilt();
        return jVar;
    }

    public k0 e() {
        t9 t9Var = this.f63996i;
        if (t9Var != null) {
            return (k0) t9Var.e();
        }
        k0 k0Var = this.f63995h;
        return k0Var == null ? k0.f64014m : k0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.flutter.plugin.proto.i f(com.google.protobuf.d0 r2, com.google.protobuf.t4 r3) throws java.lang.Throwable {
        /*
            r1 = this;
            com.google.protobuf.e9 r0 = com.tencent.mm.flutter.plugin.proto.j.f64000p     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            com.tencent.mm.flutter.plugin.proto.h r0 = (com.tencent.mm.flutter.plugin.proto.h) r0     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            java.lang.Object r2 = r0.parsePartialFrom(r2, r3)     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            com.tencent.mm.flutter.plugin.proto.j r2 = (com.tencent.mm.flutter.plugin.proto.j) r2     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            r1.g(r2)
            return r1
        Le:
            r2 = move-exception
            goto L1c
        L10:
            r2 = move-exception
            com.google.protobuf.o8 r3 = r2.f27355d     // Catch: java.lang.Throwable -> Le
            com.tencent.mm.flutter.plugin.proto.j r3 = (com.tencent.mm.flutter.plugin.proto.j) r3     // Catch: java.lang.Throwable -> Le
            java.io.IOException r2 = r2.j()     // Catch: java.lang.Throwable -> L1a
            throw r2     // Catch: java.lang.Throwable -> L1a
        L1a:
            r2 = move-exception
            goto L1d
        L1c:
            r3 = 0
        L1d:
            if (r3 == 0) goto L22
            r1.g(r3)
        L22:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.flutter.plugin.proto.i.f(com.google.protobuf.d0, com.google.protobuf.t4):com.tencent.mm.flutter.plugin.proto.i");
    }

    public i g(j jVar) {
        k0 k0Var;
        k0 k0Var2;
        if (jVar == j.f63999o) {
            return this;
        }
        if (jVar.m()) {
            int i16 = jVar.f64002e;
            this.f63991d |= 1;
            this.f63992e = i16;
            onChanged();
        }
        if (jVar.hasFrameSetName()) {
            this.f63991d |= 2;
            this.f63993f = jVar.f64003f;
            onChanged();
        }
        if (jVar.k()) {
            this.f63991d |= 4;
            this.f63994g = jVar.f64004g;
            onChanged();
        }
        if (jVar.hasPosition()) {
            k0 k0VarI = jVar.i();
            t9 t9Var = this.f63996i;
            if (t9Var == null) {
                if ((this.f63991d & 8) == 0 || (k0Var = this.f63995h) == null || k0Var == (k0Var2 = k0.f64014m)) {
                    this.f63995h = k0VarI;
                } else {
                    j0 builder = k0Var2.toBuilder();
                    builder.f(k0Var);
                    builder.f(k0VarI);
                    this.f63995h = builder.buildPartial();
                }
                onChanged();
            } else {
                t9Var.g(k0VarI);
            }
            this.f63991d |= 8;
        }
        if (jVar.l()) {
            boolean z16 = jVar.f64006i;
            this.f63991d |= 16;
            this.f63997m = z16;
            onChanged();
        }
        if ((jVar.f64001d & 32) != 0) {
            this.f63991d |= 32;
            this.f63998n = jVar.f64007m;
            onChanged();
        }
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return j.f63999o;
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return l0.f64026c;
    }

    @Override // com.google.protobuf.q5
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = l0.f64027d;
        j6Var.c(j.class, i.class);
        return j6Var;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.p8
    public final boolean isInitialized() {
        int i16 = this.f63991d;
        if (!((i16 & 1) != 0)) {
            return false;
        }
        if (!((i16 & 2) != 0)) {
            return false;
        }
        if (!((i16 & 4) != 0)) {
            return false;
        }
        if ((i16 & 8) != 0) {
            return ((i16 & 16) != 0) && e().isInitialized();
        }
        return false;
    }

    public final void maybeForceBuilderInitialization() {
        if (l6.alwaysUseFieldBuilders && this.f63996i == null) {
            this.f63996i = new t9(e(), getParentForChildren(), isClean());
            this.f63995h = null;
        }
    }

    @Override // com.google.protobuf.a, com.google.protobuf.e, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ com.google.protobuf.a mergeFrom(com.google.protobuf.d0 d0Var, t4 t4Var) throws Throwable {
        f(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a
    /* renamed from: mergeUnknownFields */
    public com.google.protobuf.a m394mergeUnknownFields(wa waVar) {
        return (i) m394mergeUnknownFields(waVar);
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
        return j.f63999o;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.e, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ com.google.protobuf.e mergeFrom(com.google.protobuf.d0 d0Var, t4 t4Var) throws Throwable {
        f(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.j8
    public j8 setUnknownFields(wa waVar) {
        super.setUnknownFields(waVar);
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ j8 mergeFrom(com.google.protobuf.d0 d0Var, t4 t4Var) throws Throwable {
        f(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ n8 mergeFrom(com.google.protobuf.d0 d0Var, t4 t4Var) throws Throwable {
        f(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public com.google.protobuf.a mergeFrom(k8 k8Var) {
        if (k8Var instanceof j) {
            g((j) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }

    public i(r5 r5Var, g gVar) {
        super(r5Var);
        this.f63993f = "";
        this.f63994g = "";
        this.f63998n = "";
        maybeForceBuilderInitialization();
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public j8 mergeFrom(k8 k8Var) {
        if (k8Var instanceof j) {
            g((j) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }
}
