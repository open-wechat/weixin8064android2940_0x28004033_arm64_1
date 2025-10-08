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
public final class u extends q5 implements r8 {

    /* renamed from: d, reason: collision with root package name */
    public int f64093d;

    /* renamed from: e, reason: collision with root package name */
    public double f64094e;

    /* renamed from: f, reason: collision with root package name */
    public double f64095f;

    /* renamed from: g, reason: collision with root package name */
    public double f64096g;

    /* renamed from: h, reason: collision with root package name */
    public double f64097h;

    public u(g gVar) {
        super(null);
        v vVar = v.f64098m;
    }

    @Override // com.google.protobuf.j8
    public j8 addRepeatedField(b4 b4Var, Object obj) {
        addRepeatedField(b4Var, obj);
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public k8 build() {
        v vVarBuildPartial = buildPartial();
        if (vVarBuildPartial.isInitialized()) {
            return vVarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) vVarBuildPartial);
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public v buildPartial() {
        int i16;
        v vVar = new v(this, null);
        int i17 = this.f64093d;
        if ((i17 & 1) != 0) {
            vVar.f64101e = this.f64094e;
            i16 = 1;
        } else {
            i16 = 0;
        }
        if ((i17 & 2) != 0) {
            vVar.f64102f = this.f64095f;
            i16 |= 2;
        }
        if ((i17 & 4) != 0) {
            vVar.f64103g = this.f64096g;
            i16 |= 4;
        }
        if ((i17 & 8) != 0) {
            vVar.f64104h = this.f64097h;
            i16 |= 8;
        }
        vVar.f64100d = i16;
        onBuilt();
        return vVar;
    }

    public Object clone() {
        return (u) m361clone();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.flutter.plugin.proto.u d(com.google.protobuf.d0 r2, com.google.protobuf.t4 r3) throws java.lang.Throwable {
        /*
            r1 = this;
            com.google.protobuf.e9 r0 = com.tencent.mm.flutter.plugin.proto.v.f64099n     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            com.tencent.mm.flutter.plugin.proto.t r0 = (com.tencent.mm.flutter.plugin.proto.t) r0     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            java.lang.Object r2 = r0.parsePartialFrom(r2, r3)     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            com.tencent.mm.flutter.plugin.proto.v r2 = (com.tencent.mm.flutter.plugin.proto.v) r2     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            r1.e(r2)
            return r1
        Le:
            r2 = move-exception
            goto L1c
        L10:
            r2 = move-exception
            com.google.protobuf.o8 r3 = r2.f27355d     // Catch: java.lang.Throwable -> Le
            com.tencent.mm.flutter.plugin.proto.v r3 = (com.tencent.mm.flutter.plugin.proto.v) r3     // Catch: java.lang.Throwable -> Le
            java.io.IOException r2 = r2.j()     // Catch: java.lang.Throwable -> L1a
            throw r2     // Catch: java.lang.Throwable -> L1a
        L1a:
            r2 = move-exception
            goto L1d
        L1c:
            r3 = 0
        L1d:
            if (r3 == 0) goto L22
            r1.e(r3)
        L22:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.flutter.plugin.proto.u.d(com.google.protobuf.d0, com.google.protobuf.t4):com.tencent.mm.flutter.plugin.proto.u");
    }

    public u e(v vVar) {
        if (vVar == v.f64098m) {
            return this;
        }
        if (vVar.i()) {
            double d16 = vVar.f64101e;
            this.f64093d |= 1;
            this.f64094e = d16;
            onChanged();
        }
        if (vVar.j()) {
            double d17 = vVar.f64102f;
            this.f64093d |= 2;
            this.f64095f = d17;
            onChanged();
        }
        if (vVar.h()) {
            double d18 = vVar.f64103g;
            this.f64093d |= 4;
            this.f64096g = d18;
            onChanged();
        }
        if (vVar.g()) {
            double d19 = vVar.f64104h;
            this.f64093d |= 8;
            this.f64097h = d19;
            onChanged();
        }
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return v.f64098m;
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return l0.f64038o;
    }

    @Override // com.google.protobuf.q5
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = l0.f64039p;
        j6Var.c(v.class, u.class);
        return j6Var;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.p8
    public final boolean isInitialized() {
        int i16 = this.f64093d;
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

    @Override // com.google.protobuf.a, com.google.protobuf.e, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ com.google.protobuf.a mergeFrom(com.google.protobuf.d0 d0Var, t4 t4Var) throws Throwable {
        d(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a
    /* renamed from: mergeUnknownFields */
    public com.google.protobuf.a m362mergeUnknownFields(wa waVar) {
        return (u) m362mergeUnknownFields(waVar);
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
        return v.f64098m;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.e, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ com.google.protobuf.e mergeFrom(com.google.protobuf.d0 d0Var, t4 t4Var) throws Throwable {
        d(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.j8
    public j8 setUnknownFields(wa waVar) {
        super.setUnknownFields(waVar);
        return this;
    }

    public u(r5 r5Var, g gVar) {
        super(r5Var);
        v vVar = v.f64098m;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ j8 mergeFrom(com.google.protobuf.d0 d0Var, t4 t4Var) throws Throwable {
        d(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public o8 build() {
        v vVarBuildPartial = buildPartial();
        if (vVarBuildPartial.isInitialized()) {
            return vVarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) vVarBuildPartial);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ n8 mergeFrom(com.google.protobuf.d0 d0Var, t4 t4Var) throws Throwable {
        d(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public com.google.protobuf.a mergeFrom(k8 k8Var) {
        if (k8Var instanceof v) {
            e((v) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public j8 mergeFrom(k8 k8Var) {
        if (k8Var instanceof v) {
            e((v) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }
}
