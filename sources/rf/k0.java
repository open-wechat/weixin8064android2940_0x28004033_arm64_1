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
public final class k0 extends q5 implements m0 {

    /* renamed from: d */
    public f f344769d;

    /* renamed from: e */
    public w1 f344770e;

    /* renamed from: f */
    public d0 f344771f;

    /* renamed from: g */
    public f1 f344772g;

    public k0(b bVar) {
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
        l0 l0VarBuildPartial = buildPartial();
        if (l0VarBuildPartial.isInitialized()) {
            return l0VarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) l0VarBuildPartial);
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    /* renamed from: c */
    public l0 buildPartial() {
        l0 l0Var = new l0(this);
        l0Var.asset_ = this.f344769d;
        l0Var.duration_ = this.f344770e;
        l0Var.contentSpatialDesc_ = this.f344771f;
        l0Var.contentCropRect_ = this.f344772g;
        onBuilt();
        return l0Var;
    }

    public Object clone() {
        return (k0) m97clone();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public rf.k0 d(com.google.protobuf.d0 r3, com.google.protobuf.t4 r4) throws java.lang.Throwable {
        /*
            r2 = this;
            r0 = 0
            com.google.protobuf.e9 r1 = rf.l0.access$11700()     // Catch: java.lang.Throwable -> L11 com.google.protobuf.y6 -> L13
            java.lang.Object r3 = r1.parsePartialFrom(r3, r4)     // Catch: java.lang.Throwable -> L11 com.google.protobuf.y6 -> L13
            rf.l0 r3 = (rf.l0) r3     // Catch: java.lang.Throwable -> L11 com.google.protobuf.y6 -> L13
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
            rf.l0 r4 = (rf.l0) r4     // Catch: java.lang.Throwable -> L11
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
        throw new UnsupportedOperationException("Method not decompiled: rf.k0.d(com.google.protobuf.d0, com.google.protobuf.t4):rf.k0");
    }

    public k0 e(l0 l0Var) {
        if (l0Var == l0.getDefaultInstance()) {
            return this;
        }
        if (l0Var.hasAsset()) {
            f asset = l0Var.getAsset();
            f fVar = this.f344769d;
            if (fVar != null) {
                d dVarNewBuilder = f.newBuilder(fVar);
                dVarNewBuilder.e(asset);
                this.f344769d = dVarNewBuilder.buildPartial();
            } else {
                this.f344769d = asset;
            }
            onChanged();
        }
        if (l0Var.hasDuration()) {
            w1 duration = l0Var.getDuration();
            w1 w1Var = this.f344770e;
            if (w1Var != null) {
                v1 v1VarNewBuilder = w1.newBuilder(w1Var);
                v1VarNewBuilder.e(duration);
                this.f344770e = v1VarNewBuilder.buildPartial();
            } else {
                this.f344770e = duration;
            }
            onChanged();
        }
        if (l0Var.hasContentSpatialDesc()) {
            d0 contentSpatialDesc = l0Var.getContentSpatialDesc();
            d0 d0Var = this.f344771f;
            if (d0Var != null) {
                c0 c0VarNewBuilder = d0.newBuilder(d0Var);
                c0VarNewBuilder.e(contentSpatialDesc);
                this.f344771f = c0VarNewBuilder.buildPartial();
            } else {
                this.f344771f = contentSpatialDesc;
            }
            onChanged();
        }
        if (l0Var.hasContentCropRect()) {
            f1 contentCropRect = l0Var.getContentCropRect();
            f1 f1Var = this.f344772g;
            if (f1Var != null) {
                e1 e1VarNewBuilder = f1.newBuilder(f1Var);
                e1VarNewBuilder.e(contentCropRect);
                this.f344772g = e1VarNewBuilder.buildPartial();
            } else {
                this.f344772g = contentCropRect;
            }
            onChanged();
        }
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return l0.getDefaultInstance();
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return q2.f344819s;
    }

    @Override // com.google.protobuf.q5
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = q2.f344820t;
        j6Var.c(l0.class, k0.class);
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
        return (k0) m98mergeUnknownFields(waVar);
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
        return l0.getDefaultInstance();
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

    public k0(r5 r5Var, b bVar) {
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
        l0 l0VarBuildPartial = buildPartial();
        if (l0VarBuildPartial.isInitialized()) {
            return l0VarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) l0VarBuildPartial);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ n8 mergeFrom(com.google.protobuf.d0 d0Var, t4 t4Var) throws Throwable {
        d(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public com.google.protobuf.a mergeFrom(k8 k8Var) {
        if (k8Var instanceof l0) {
            e((l0) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public j8 mergeFrom(k8 k8Var) {
        if (k8Var instanceof l0) {
            e((l0) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }
}
