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
public final class o0 extends q5 implements q0 {

    /* renamed from: d */
    public float f344796d;

    /* renamed from: e */
    public float f344797e;

    /* renamed from: f */
    public g2 f344798f;

    /* renamed from: g */
    public g2 f344799g;

    public o0(b bVar) {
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
        p0 p0VarBuildPartial = buildPartial();
        if (p0VarBuildPartial.isInitialized()) {
            return p0VarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) p0VarBuildPartial);
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    /* renamed from: c */
    public p0 buildPartial() {
        p0 p0Var = new p0(this);
        p0Var.scale_ = this.f344796d;
        p0Var.rotation_ = this.f344797e;
        p0Var.position_ = this.f344798f;
        p0Var.anchorPoint_ = this.f344799g;
        onBuilt();
        return p0Var;
    }

    public Object clone() {
        return (o0) m97clone();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public rf.o0 d(com.google.protobuf.d0 r3, com.google.protobuf.t4 r4) throws java.lang.Throwable {
        /*
            r2 = this;
            r0 = 0
            com.google.protobuf.e9 r1 = rf.p0.access$10400()     // Catch: java.lang.Throwable -> L11 com.google.protobuf.y6 -> L13
            java.lang.Object r3 = r1.parsePartialFrom(r3, r4)     // Catch: java.lang.Throwable -> L11 com.google.protobuf.y6 -> L13
            rf.p0 r3 = (rf.p0) r3     // Catch: java.lang.Throwable -> L11 com.google.protobuf.y6 -> L13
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
            rf.p0 r4 = (rf.p0) r4     // Catch: java.lang.Throwable -> L11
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
        throw new UnsupportedOperationException("Method not decompiled: rf.o0.d(com.google.protobuf.d0, com.google.protobuf.t4):rf.o0");
    }

    public o0 e(p0 p0Var) {
        if (p0Var == p0.getDefaultInstance()) {
            return this;
        }
        if (p0Var.getScale() != 0.0f) {
            this.f344796d = p0Var.getScale();
            onChanged();
        }
        if (p0Var.getRotation() != 0.0f) {
            this.f344797e = p0Var.getRotation();
            onChanged();
        }
        if (p0Var.hasPosition()) {
            g2 position = p0Var.getPosition();
            g2 g2Var = this.f344798f;
            if (g2Var != null) {
                f2 f2VarNewBuilder = g2.newBuilder(g2Var);
                f2VarNewBuilder.e(position);
                this.f344798f = f2VarNewBuilder.buildPartial();
            } else {
                this.f344798f = position;
            }
            onChanged();
        }
        if (p0Var.hasAnchorPoint()) {
            g2 anchorPoint = p0Var.getAnchorPoint();
            g2 g2Var2 = this.f344799g;
            if (g2Var2 != null) {
                f2 f2VarNewBuilder2 = g2.newBuilder(g2Var2);
                f2VarNewBuilder2.e(anchorPoint);
                this.f344799g = f2VarNewBuilder2.buildPartial();
            } else {
                this.f344799g = anchorPoint;
            }
            onChanged();
        }
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return p0.getDefaultInstance();
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return q2.f344817q;
    }

    @Override // com.google.protobuf.q5
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = q2.f344818r;
        j6Var.c(p0.class, o0.class);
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
        return (o0) m98mergeUnknownFields(waVar);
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
        return p0.getDefaultInstance();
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

    public o0(r5 r5Var, b bVar) {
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
        p0 p0VarBuildPartial = buildPartial();
        if (p0VarBuildPartial.isInitialized()) {
            return p0VarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) p0VarBuildPartial);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ n8 mergeFrom(com.google.protobuf.d0 d0Var, t4 t4Var) throws Throwable {
        d(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public com.google.protobuf.a mergeFrom(k8 k8Var) {
        if (k8Var instanceof p0) {
            e((p0) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public j8 mergeFrom(k8 k8Var) {
        if (k8Var instanceof p0) {
            e((p0) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }
}
