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
public final class x extends q5 implements r8 {

    /* renamed from: d, reason: collision with root package name */
    public int f64106d;

    /* renamed from: e, reason: collision with root package name */
    public Object f64107e;

    /* renamed from: f, reason: collision with root package name */
    public v f64108f;

    /* renamed from: g, reason: collision with root package name */
    public t9 f64109g;

    public x(g gVar) {
        super(null);
        this.f64107e = "";
        maybeForceBuilderInitialization();
    }

    @Override // com.google.protobuf.j8
    public j8 addRepeatedField(b4 b4Var, Object obj) {
        addRepeatedField(b4Var, obj);
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public k8 build() {
        y yVarBuildPartial = buildPartial();
        if (yVarBuildPartial.isInitialized()) {
            return yVarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) yVarBuildPartial);
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public y buildPartial() {
        y yVar = new y(this, null);
        int i16 = this.f64106d;
        int i17 = (i16 & 1) != 0 ? 1 : 0;
        yVar.f64113e = this.f64107e;
        if ((i16 & 2) != 0) {
            t9 t9Var = this.f64109g;
            if (t9Var == null) {
                yVar.f64114f = this.f64108f;
            } else {
                yVar.f64114f = (v) t9Var.b();
            }
            i17 |= 2;
        }
        yVar.f64112d = i17;
        onBuilt();
        return yVar;
    }

    public Object clone() {
        return (x) m361clone();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.flutter.plugin.proto.x d(com.google.protobuf.d0 r2, com.google.protobuf.t4 r3) throws java.lang.Throwable {
        /*
            r1 = this;
            com.google.protobuf.e9 r0 = com.tencent.mm.flutter.plugin.proto.y.f64111i     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            com.tencent.mm.flutter.plugin.proto.w r0 = (com.tencent.mm.flutter.plugin.proto.w) r0     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            java.lang.Object r2 = r0.parsePartialFrom(r2, r3)     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            com.tencent.mm.flutter.plugin.proto.y r2 = (com.tencent.mm.flutter.plugin.proto.y) r2     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            r1.e(r2)
            return r1
        Le:
            r2 = move-exception
            goto L1c
        L10:
            r2 = move-exception
            com.google.protobuf.o8 r3 = r2.f27355d     // Catch: java.lang.Throwable -> Le
            com.tencent.mm.flutter.plugin.proto.y r3 = (com.tencent.mm.flutter.plugin.proto.y) r3     // Catch: java.lang.Throwable -> Le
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
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.flutter.plugin.proto.x.d(com.google.protobuf.d0, com.google.protobuf.t4):com.tencent.mm.flutter.plugin.proto.x");
    }

    public x e(y yVar) {
        v vVar;
        v vVar2;
        if (yVar == y.f64110h) {
            return this;
        }
        if (yVar.k()) {
            this.f64106d |= 1;
            this.f64107e = yVar.f64113e;
            onChanged();
        }
        if (yVar.j()) {
            v vVarH = yVar.h();
            t9 t9Var = this.f64109g;
            if (t9Var == null) {
                if ((this.f64106d & 2) == 0 || (vVar = this.f64108f) == null || vVar == (vVar2 = v.f64098m)) {
                    this.f64108f = vVarH;
                } else {
                    u builder = vVar2.toBuilder();
                    builder.e(vVar);
                    builder.e(vVarH);
                    this.f64108f = builder.buildPartial();
                }
                onChanged();
            } else {
                t9Var.g(vVarH);
            }
            this.f64106d |= 2;
        }
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return y.f64110h;
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return l0.f64040q;
    }

    @Override // com.google.protobuf.q5
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = l0.f64041r;
        j6Var.c(y.class, x.class);
        return j6Var;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.p8
    public final boolean isInitialized() {
        v vVar;
        int i16 = this.f64106d;
        if (!((i16 & 1) != 0)) {
            return false;
        }
        if (!((i16 & 2) != 0)) {
            return false;
        }
        t9 t9Var = this.f64109g;
        if (t9Var == null) {
            vVar = this.f64108f;
            if (vVar == null) {
                vVar = v.f64098m;
            }
        } else {
            vVar = (v) t9Var.e();
        }
        return vVar.isInitialized();
    }

    public final void maybeForceBuilderInitialization() {
        t9 t9Var;
        v vVar;
        if (l6.alwaysUseFieldBuilders && (t9Var = this.f64109g) == null) {
            if (t9Var == null) {
                vVar = this.f64108f;
                if (vVar == null) {
                    vVar = v.f64098m;
                }
            } else {
                vVar = (v) t9Var.e();
            }
            this.f64109g = new t9(vVar, getParentForChildren(), isClean());
            this.f64108f = null;
        }
    }

    @Override // com.google.protobuf.a, com.google.protobuf.e, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ com.google.protobuf.a mergeFrom(com.google.protobuf.d0 d0Var, t4 t4Var) throws Throwable {
        d(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a
    /* renamed from: mergeUnknownFields */
    public com.google.protobuf.a m362mergeUnknownFields(wa waVar) {
        return (x) m362mergeUnknownFields(waVar);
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
        return y.f64110h;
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

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ j8 mergeFrom(com.google.protobuf.d0 d0Var, t4 t4Var) throws Throwable {
        d(d0Var, t4Var);
        return this;
    }

    public x(r5 r5Var, g gVar) {
        super(r5Var);
        this.f64107e = "";
        maybeForceBuilderInitialization();
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public o8 build() {
        y yVarBuildPartial = buildPartial();
        if (yVarBuildPartial.isInitialized()) {
            return yVarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) yVarBuildPartial);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ n8 mergeFrom(com.google.protobuf.d0 d0Var, t4 t4Var) throws Throwable {
        d(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public com.google.protobuf.a mergeFrom(k8 k8Var) {
        if (k8Var instanceof y) {
            e((y) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public j8 mergeFrom(k8 k8Var) {
        if (k8Var instanceof y) {
            e((y) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }
}
