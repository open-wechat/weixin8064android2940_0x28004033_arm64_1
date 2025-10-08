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
public final class n2 extends q5 implements p2 {

    /* renamed from: d */
    public f f344786d;

    /* renamed from: e */
    public a2 f344787e;

    /* renamed from: f */
    public d0 f344788f;

    /* renamed from: g */
    public f1 f344789g;

    public n2(b bVar) {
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
        o2 o2VarBuildPartial = buildPartial();
        if (o2VarBuildPartial.isInitialized()) {
            return o2VarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) o2VarBuildPartial);
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    /* renamed from: c */
    public o2 buildPartial() {
        o2 o2Var = new o2(this);
        o2Var.asset_ = this.f344786d;
        o2Var.timeRange_ = this.f344787e;
        o2Var.contentSpatialDesc_ = this.f344788f;
        o2Var.contentCropRect_ = this.f344789g;
        onBuilt();
        return o2Var;
    }

    public Object clone() {
        return (n2) m97clone();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public rf.n2 d(com.google.protobuf.d0 r3, com.google.protobuf.t4 r4) throws java.lang.Throwable {
        /*
            r2 = this;
            r0 = 0
            com.google.protobuf.e9 r1 = rf.o2.access$13000()     // Catch: java.lang.Throwable -> L11 com.google.protobuf.y6 -> L13
            java.lang.Object r3 = r1.parsePartialFrom(r3, r4)     // Catch: java.lang.Throwable -> L11 com.google.protobuf.y6 -> L13
            rf.o2 r3 = (rf.o2) r3     // Catch: java.lang.Throwable -> L11 com.google.protobuf.y6 -> L13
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
            rf.o2 r4 = (rf.o2) r4     // Catch: java.lang.Throwable -> L11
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
        throw new UnsupportedOperationException("Method not decompiled: rf.n2.d(com.google.protobuf.d0, com.google.protobuf.t4):rf.n2");
    }

    public n2 e(o2 o2Var) {
        if (o2Var == o2.getDefaultInstance()) {
            return this;
        }
        if (o2Var.hasAsset()) {
            f asset = o2Var.getAsset();
            f fVar = this.f344786d;
            if (fVar != null) {
                d dVarNewBuilder = f.newBuilder(fVar);
                dVarNewBuilder.e(asset);
                this.f344786d = dVarNewBuilder.buildPartial();
            } else {
                this.f344786d = asset;
            }
            onChanged();
        }
        if (o2Var.hasTimeRange()) {
            a2 timeRange = o2Var.getTimeRange();
            a2 a2Var = this.f344787e;
            if (a2Var != null) {
                z1 z1VarNewBuilder = a2.newBuilder(a2Var);
                z1VarNewBuilder.e(timeRange);
                this.f344787e = z1VarNewBuilder.buildPartial();
            } else {
                this.f344787e = timeRange;
            }
            onChanged();
        }
        if (o2Var.hasContentSpatialDesc()) {
            d0 contentSpatialDesc = o2Var.getContentSpatialDesc();
            d0 d0Var = this.f344788f;
            if (d0Var != null) {
                c0 c0VarNewBuilder = d0.newBuilder(d0Var);
                c0VarNewBuilder.e(contentSpatialDesc);
                this.f344788f = c0VarNewBuilder.buildPartial();
            } else {
                this.f344788f = contentSpatialDesc;
            }
            onChanged();
        }
        if (o2Var.hasContentCropRect()) {
            f1 contentCropRect = o2Var.getContentCropRect();
            f1 f1Var = this.f344789g;
            if (f1Var != null) {
                e1 e1VarNewBuilder = f1.newBuilder(f1Var);
                e1VarNewBuilder.e(contentCropRect);
                this.f344789g = e1VarNewBuilder.buildPartial();
            } else {
                this.f344789g = contentCropRect;
            }
            onChanged();
        }
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return o2.getDefaultInstance();
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return q2.f344821u;
    }

    @Override // com.google.protobuf.q5
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = q2.f344822v;
        j6Var.c(o2.class, n2.class);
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
        return (n2) m98mergeUnknownFields(waVar);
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
        return o2.getDefaultInstance();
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

    public n2(r5 r5Var, b bVar) {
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
        o2 o2VarBuildPartial = buildPartial();
        if (o2VarBuildPartial.isInitialized()) {
            return o2VarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) o2VarBuildPartial);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ n8 mergeFrom(com.google.protobuf.d0 d0Var, t4 t4Var) throws Throwable {
        d(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public com.google.protobuf.a mergeFrom(k8 k8Var) {
        if (k8Var instanceof o2) {
            e((o2) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public j8 mergeFrom(k8 k8Var) {
        if (k8Var instanceof o2) {
            e((o2) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }
}
