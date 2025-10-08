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
public final class g0 extends q5 implements r8 {

    /* renamed from: d */
    public int f63979d;

    /* renamed from: e */
    public int f63980e;

    /* renamed from: f */
    public boolean f63981f;

    /* renamed from: g */
    public k0 f63982g;

    /* renamed from: h */
    public t9 f63983h;

    public g0(g gVar) {
        super(null);
        maybeForceBuilderInitialization();
    }

    @Override // com.google.protobuf.j8
    public j8 addRepeatedField(b4 b4Var, Object obj) {
        addRepeatedField(b4Var, obj);
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    /* renamed from: c */
    public h0 build() {
        h0 h0VarBuildPartial = buildPartial();
        if (h0VarBuildPartial.isInitialized()) {
            return h0VarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) h0VarBuildPartial);
    }

    public Object clone() {
        return (g0) m97clone();
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    /* renamed from: d */
    public h0 buildPartial() {
        int i16;
        h0 h0Var = new h0(this, null);
        int i17 = this.f63979d;
        if ((i17 & 1) != 0) {
            h0Var.f63987e = this.f63980e;
            i16 = 1;
        } else {
            i16 = 0;
        }
        if ((i17 & 2) != 0) {
            h0Var.f63988f = this.f63981f;
            i16 |= 2;
        }
        if ((i17 & 4) != 0) {
            t9 t9Var = this.f63983h;
            if (t9Var == null) {
                h0Var.f63989g = this.f63982g;
            } else {
                h0Var.f63989g = (k0) t9Var.b();
            }
            i16 |= 4;
        }
        h0Var.f63986d = i16;
        onBuilt();
        return h0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.flutter.plugin.proto.g0 e(com.google.protobuf.d0 r2, com.google.protobuf.t4 r3) throws java.lang.Throwable {
        /*
            r1 = this;
            com.google.protobuf.e9 r0 = com.tencent.mm.flutter.plugin.proto.h0.f63985m     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            com.tencent.mm.flutter.plugin.proto.f0 r0 = (com.tencent.mm.flutter.plugin.proto.f0) r0     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            java.lang.Object r2 = r0.parsePartialFrom(r2, r3)     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            com.tencent.mm.flutter.plugin.proto.h0 r2 = (com.tencent.mm.flutter.plugin.proto.h0) r2     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            r1.f(r2)
            return r1
        Le:
            r2 = move-exception
            goto L1c
        L10:
            r2 = move-exception
            com.google.protobuf.o8 r3 = r2.f27355d     // Catch: java.lang.Throwable -> Le
            com.tencent.mm.flutter.plugin.proto.h0 r3 = (com.tencent.mm.flutter.plugin.proto.h0) r3     // Catch: java.lang.Throwable -> Le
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
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.flutter.plugin.proto.g0.e(com.google.protobuf.d0, com.google.protobuf.t4):com.tencent.mm.flutter.plugin.proto.g0");
    }

    public g0 f(h0 h0Var) {
        k0 k0Var;
        k0 k0Var2;
        if (h0Var == h0.f63984i) {
            return this;
        }
        if (h0Var.h()) {
            int i16 = h0Var.f63987e;
            this.f63979d |= 1;
            this.f63980e = i16;
            onChanged();
        }
        if ((h0Var.f63986d & 2) != 0) {
            boolean z16 = h0Var.f63988f;
            this.f63979d |= 2;
            this.f63981f = z16;
            onChanged();
        }
        if (h0Var.hasPosition()) {
            k0 k0VarG = h0Var.g();
            t9 t9Var = this.f63983h;
            if (t9Var == null) {
                if ((this.f63979d & 4) == 0 || (k0Var = this.f63982g) == null || k0Var == (k0Var2 = k0.f64014m)) {
                    this.f63982g = k0VarG;
                } else {
                    j0 builder = k0Var2.toBuilder();
                    builder.f(k0Var);
                    builder.f(k0VarG);
                    this.f63982g = builder.buildPartial();
                }
                onChanged();
            } else {
                t9Var.g(k0VarG);
            }
            this.f63979d |= 4;
        }
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return h0.f63984i;
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return l0.f64028e;
    }

    @Override // com.google.protobuf.q5
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = l0.f64029f;
        j6Var.c(h0.class, g0.class);
        return j6Var;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.p8
    public final boolean isInitialized() {
        k0 k0Var;
        int i16 = this.f63979d;
        if (!((i16 & 1) != 0)) {
            return false;
        }
        if (!((i16 & 4) != 0)) {
            return false;
        }
        t9 t9Var = this.f63983h;
        if (t9Var == null) {
            k0Var = this.f63982g;
            if (k0Var == null) {
                k0Var = k0.f64014m;
            }
        } else {
            k0Var = (k0) t9Var.e();
        }
        return k0Var.isInitialized();
    }

    public final void maybeForceBuilderInitialization() {
        t9 t9Var;
        k0 k0Var;
        if (l6.alwaysUseFieldBuilders && (t9Var = this.f63983h) == null) {
            if (t9Var == null) {
                k0Var = this.f63982g;
                if (k0Var == null) {
                    k0Var = k0.f64014m;
                }
            } else {
                k0Var = (k0) t9Var.e();
            }
            this.f63983h = new t9(k0Var, getParentForChildren(), isClean());
            this.f63982g = null;
        }
    }

    @Override // com.google.protobuf.a, com.google.protobuf.e, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ com.google.protobuf.a mergeFrom(com.google.protobuf.d0 d0Var, t4 t4Var) throws Throwable {
        e(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a
    /* renamed from: mergeUnknownFields */
    public com.google.protobuf.a m98mergeUnknownFields(wa waVar) {
        return (g0) m98mergeUnknownFields(waVar);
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
        return h0.f63984i;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.e, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ com.google.protobuf.e mergeFrom(com.google.protobuf.d0 d0Var, t4 t4Var) throws Throwable {
        e(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.j8
    public j8 setUnknownFields(wa waVar) {
        super.setUnknownFields(waVar);
        return this;
    }

    public g0(r5 r5Var, g gVar) {
        super(r5Var);
        maybeForceBuilderInitialization();
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ j8 mergeFrom(com.google.protobuf.d0 d0Var, t4 t4Var) throws Throwable {
        e(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ n8 mergeFrom(com.google.protobuf.d0 d0Var, t4 t4Var) throws Throwable {
        e(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public com.google.protobuf.a mergeFrom(k8 k8Var) {
        if (k8Var instanceof h0) {
            f((h0) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public j8 mergeFrom(k8 k8Var) {
        if (k8Var instanceof h0) {
            f((h0) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }
}
