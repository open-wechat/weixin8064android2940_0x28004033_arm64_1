package rf;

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
import com.google.protobuf.t4;
import com.google.protobuf.wa;

/* loaded from: classes14.dex */
public final class s0 extends q5 implements u0 {

    /* renamed from: d */
    public float f344837d;

    /* renamed from: e */
    public t f344838e;

    /* renamed from: f */
    public float f344839f;

    /* renamed from: g */
    public t f344840g;

    /* renamed from: h */
    public k2 f344841h;

    public s0(b bVar) {
        super(null);
        boolean unused = l6.alwaysUseFieldBuilders;
    }

    @Override // com.google.protobuf.j8
    public j8 addRepeatedField(b4 b4Var, Object obj) {
        addRepeatedField(b4Var, obj);
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public k8 build() {
        t0 t0VarBuildPartial = buildPartial();
        if (t0VarBuildPartial.isInitialized()) {
            return t0VarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) t0VarBuildPartial);
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    /* renamed from: c */
    public t0 buildPartial() {
        t0 t0Var = new t0(this);
        t0Var.cornerRadius_ = this.f344837d;
        t0Var.borderColor_ = this.f344838e;
        t0Var.borderWidth_ = this.f344839f;
        t0Var.backgroundColor_ = this.f344840g;
        t0Var.edgeInsets_ = this.f344841h;
        onBuilt();
        return t0Var;
    }

    public Object clone() {
        return (s0) m97clone();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public rf.s0 d(com.google.protobuf.d0 r3, com.google.protobuf.t4 r4) throws java.lang.Throwable {
        /*
            r2 = this;
            r0 = 0
            com.google.protobuf.e9 r1 = rf.t0.access$21500()     // Catch: java.lang.Throwable -> L11 com.google.protobuf.y6 -> L13
            java.lang.Object r3 = r1.parsePartialFrom(r3, r4)     // Catch: java.lang.Throwable -> L11 com.google.protobuf.y6 -> L13
            rf.t0 r3 = (rf.t0) r3     // Catch: java.lang.Throwable -> L11 com.google.protobuf.y6 -> L13
            if (r3 == 0) goto L10
            r2.e(r3)
        L10:
            return r2
        L11:
            r3 = move-exception
            goto L1f
        L13:
            r3 = move-exception
            com.google.protobuf.o8 r4 = r3.f27355d     // Catch: java.lang.Throwable -> L11
            rf.t0 r4 = (rf.t0) r4     // Catch: java.lang.Throwable -> L11
            java.io.IOException r3 = r3.j()     // Catch: java.lang.Throwable -> L1d
            throw r3     // Catch: java.lang.Throwable -> L1d
        L1d:
            r3 = move-exception
            r0 = r4
        L1f:
            if (r0 == 0) goto L24
            r2.e(r0)
        L24:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: rf.s0.d(com.google.protobuf.d0, com.google.protobuf.t4):rf.s0");
    }

    public s0 e(t0 t0Var) {
        if (t0Var == t0.getDefaultInstance()) {
            return this;
        }
        if (t0Var.getCornerRadius() != 0.0f) {
            this.f344837d = t0Var.getCornerRadius();
            onChanged();
        }
        if (t0Var.hasBorderColor()) {
            t borderColor = t0Var.getBorderColor();
            t tVar = this.f344838e;
            if (tVar != null) {
                s sVarNewBuilder = t.newBuilder(tVar);
                sVarNewBuilder.e(borderColor);
                this.f344838e = sVarNewBuilder.buildPartial();
            } else {
                this.f344838e = borderColor;
            }
            onChanged();
        }
        if (t0Var.getBorderWidth() != 0.0f) {
            this.f344839f = t0Var.getBorderWidth();
            onChanged();
        }
        if (t0Var.hasBackgroundColor()) {
            t backgroundColor = t0Var.getBackgroundColor();
            t tVar2 = this.f344840g;
            if (tVar2 != null) {
                s sVarNewBuilder2 = t.newBuilder(tVar2);
                sVarNewBuilder2.e(backgroundColor);
                this.f344840g = sVarNewBuilder2.buildPartial();
            } else {
                this.f344840g = backgroundColor;
            }
            onChanged();
        }
        if (t0Var.hasEdgeInsets()) {
            k2 edgeInsets = t0Var.getEdgeInsets();
            k2 k2Var = this.f344841h;
            if (k2Var != null) {
                j2 j2VarNewBuilder = k2.newBuilder(k2Var);
                j2VarNewBuilder.f(edgeInsets);
                this.f344841h = j2VarNewBuilder.buildPartial();
            } else {
                this.f344841h = edgeInsets;
            }
            onChanged();
        }
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return t0.getDefaultInstance();
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return q2.G;
    }

    @Override // com.google.protobuf.q5
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = q2.H;
        j6Var.c(t0.class, s0.class);
        return j6Var;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.p8
    public final boolean isInitialized() {
        return true;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.e, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ com.google.protobuf.a mergeFrom(com.google.protobuf.d0 d0Var, t4 t4Var) throws Throwable {
        d(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a
    /* renamed from: mergeUnknownFields */
    public com.google.protobuf.a m98mergeUnknownFields(wa waVar) {
        return (s0) m98mergeUnknownFields(waVar);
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
        return t0.getDefaultInstance();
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

    public s0(r5 r5Var, b bVar) {
        super(r5Var);
        boolean unused = l6.alwaysUseFieldBuilders;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ j8 mergeFrom(com.google.protobuf.d0 d0Var, t4 t4Var) throws Throwable {
        d(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public o8 build() {
        t0 t0VarBuildPartial = buildPartial();
        if (t0VarBuildPartial.isInitialized()) {
            return t0VarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) t0VarBuildPartial);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ n8 mergeFrom(com.google.protobuf.d0 d0Var, t4 t4Var) throws Throwable {
        d(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public com.google.protobuf.a mergeFrom(k8 k8Var) {
        if (k8Var instanceof t0) {
            e((t0) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public j8 mergeFrom(k8 k8Var) {
        if (k8Var instanceof t0) {
            e((t0) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }
}
