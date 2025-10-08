package com.tencent.mm.flutter.plugin.proto;

import com.google.protobuf.b4;
import com.google.protobuf.j6;
import com.google.protobuf.j8;
import com.google.protobuf.k8;
import com.google.protobuf.n8;
import com.google.protobuf.o8;
import com.google.protobuf.q5;
import com.google.protobuf.r3;
import com.google.protobuf.r5;
import com.google.protobuf.r8;
import com.google.protobuf.t4;
import com.google.protobuf.wa;

/* loaded from: classes14.dex */
public final class j0 extends q5 implements r8 {

    /* renamed from: d */
    public int f64009d;

    /* renamed from: e */
    public int f64010e;

    /* renamed from: f */
    public int f64011f;

    /* renamed from: g */
    public int f64012g;

    /* renamed from: h */
    public int f64013h;

    public j0(r5 r5Var, g gVar) {
        super(r5Var);
        k0 k0Var = k0.f64014m;
    }

    @Override // com.google.protobuf.j8
    public j8 addRepeatedField(b4 b4Var, Object obj) {
        addRepeatedField(b4Var, obj);
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    /* renamed from: c */
    public k0 build() {
        k0 k0VarBuildPartial = buildPartial();
        if (k0VarBuildPartial.isInitialized()) {
            return k0VarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) k0VarBuildPartial);
    }

    public Object clone() {
        return (j0) m97clone();
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    /* renamed from: d */
    public k0 buildPartial() {
        int i16;
        k0 k0Var = new k0(this, null);
        int i17 = this.f64009d;
        if ((i17 & 1) != 0) {
            k0Var.f64017e = this.f64010e;
            i16 = 1;
        } else {
            i16 = 0;
        }
        if ((i17 & 2) != 0) {
            k0Var.f64018f = this.f64011f;
            i16 |= 2;
        }
        if ((i17 & 4) != 0) {
            k0Var.f64019g = this.f64012g;
            i16 |= 4;
        }
        if ((i17 & 8) != 0) {
            k0Var.f64020h = this.f64013h;
            i16 |= 8;
        }
        k0Var.f64016d = i16;
        onBuilt();
        return k0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.flutter.plugin.proto.j0 e(com.google.protobuf.d0 r2, com.google.protobuf.t4 r3) throws java.lang.Throwable {
        /*
            r1 = this;
            com.google.protobuf.e9 r0 = com.tencent.mm.flutter.plugin.proto.k0.f64015n     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            com.tencent.mm.flutter.plugin.proto.i0 r0 = (com.tencent.mm.flutter.plugin.proto.i0) r0     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            java.lang.Object r2 = r0.parsePartialFrom(r2, r3)     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            com.tencent.mm.flutter.plugin.proto.k0 r2 = (com.tencent.mm.flutter.plugin.proto.k0) r2     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            r1.f(r2)
            return r1
        Le:
            r2 = move-exception
            goto L1c
        L10:
            r2 = move-exception
            com.google.protobuf.o8 r3 = r2.f27355d     // Catch: java.lang.Throwable -> Le
            com.tencent.mm.flutter.plugin.proto.k0 r3 = (com.tencent.mm.flutter.plugin.proto.k0) r3     // Catch: java.lang.Throwable -> Le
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
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.flutter.plugin.proto.j0.e(com.google.protobuf.d0, com.google.protobuf.t4):com.tencent.mm.flutter.plugin.proto.j0");
    }

    public j0 f(k0 k0Var) {
        if (k0Var == k0.f64014m) {
            return this;
        }
        if (k0Var.g()) {
            h(k0Var.f64017e);
        }
        if (k0Var.h()) {
            i(k0Var.f64018f);
        }
        if (k0Var.hasWidth()) {
            j(k0Var.f64019g);
        }
        if (k0Var.hasHeight()) {
            g(k0Var.f64020h);
        }
        onChanged();
        return this;
    }

    public j0 g(int i16) {
        this.f64009d |= 8;
        this.f64013h = i16;
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return k0.f64014m;
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return l0.f64024a;
    }

    public j0 h(int i16) {
        this.f64009d |= 1;
        this.f64010e = i16;
        onChanged();
        return this;
    }

    public j0 i(int i16) {
        this.f64009d |= 2;
        this.f64011f = i16;
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.q5
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = l0.f64025b;
        j6Var.c(k0.class, j0.class);
        return j6Var;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.p8
    public final boolean isInitialized() {
        int i16 = this.f64009d;
        if (!((i16 & 1) != 0)) {
            return false;
        }
        if (!((i16 & 2) != 0)) {
            return false;
        }
        if ((i16 & 4) != 0) {
            return (i16 & 8) != 0;
        }
        return false;
    }

    public j0 j(int i16) {
        this.f64009d |= 4;
        this.f64012g = i16;
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.e, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ com.google.protobuf.a mergeFrom(com.google.protobuf.d0 d0Var, t4 t4Var) throws Throwable {
        e(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a
    /* renamed from: mergeUnknownFields */
    public com.google.protobuf.a m98mergeUnknownFields(wa waVar) {
        return (j0) m98mergeUnknownFields(waVar);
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
        return k0.f64014m;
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

    public j0(g gVar) {
        super(null);
        k0 k0Var = k0.f64014m;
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
        if (k8Var instanceof k0) {
            f((k0) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public j8 mergeFrom(k8 k8Var) {
        if (k8Var instanceof k0) {
            f((k0) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }
}
