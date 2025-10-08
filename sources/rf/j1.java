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
public final class j1 extends q5 implements l1 {

    /* renamed from: d, reason: collision with root package name */
    public int f344760d;

    /* renamed from: e, reason: collision with root package name */
    public int f344761e;

    /* renamed from: f, reason: collision with root package name */
    public Object f344762f;

    /* renamed from: g, reason: collision with root package name */
    public p0 f344763g;

    /* renamed from: h, reason: collision with root package name */
    public int f344764h;

    public j1(b bVar) {
        super(null);
        this.f344760d = 0;
        this.f344761e = 0;
        this.f344762f = "";
        boolean unused = l6.alwaysUseFieldBuilders;
    }

    @Override // com.google.protobuf.j8
    public j8 addRepeatedField(b4 b4Var, Object obj) {
        addRepeatedField(b4Var, obj);
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public k8 build() {
        k1 k1VarBuildPartial = buildPartial();
        if (k1VarBuildPartial.isInitialized()) {
            return k1VarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) k1VarBuildPartial);
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public k1 buildPartial() {
        k1 k1Var = new k1(this);
        k1Var.decoderType_ = this.f344760d;
        k1Var.timingFillMode_ = this.f344761e;
        k1Var.filePath_ = this.f344762f;
        k1Var.layerSpatialDesc_ = this.f344763g;
        k1Var.layerIndex_ = this.f344764h;
        onBuilt();
        return k1Var;
    }

    public Object clone() {
        return (j1) m81clone();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public rf.j1 d(com.google.protobuf.d0 r3, com.google.protobuf.t4 r4) throws java.lang.Throwable {
        /*
            r2 = this;
            r0 = 0
            com.google.protobuf.e9 r1 = rf.k1.access$18000()     // Catch: java.lang.Throwable -> L11 com.google.protobuf.y6 -> L13
            java.lang.Object r3 = r1.parsePartialFrom(r3, r4)     // Catch: java.lang.Throwable -> L11 com.google.protobuf.y6 -> L13
            rf.k1 r3 = (rf.k1) r3     // Catch: java.lang.Throwable -> L11 com.google.protobuf.y6 -> L13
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
            rf.k1 r4 = (rf.k1) r4     // Catch: java.lang.Throwable -> L11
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
        throw new UnsupportedOperationException("Method not decompiled: rf.j1.d(com.google.protobuf.d0, com.google.protobuf.t4):rf.j1");
    }

    public j1 e(k1 k1Var) {
        if (k1Var == k1.getDefaultInstance()) {
            return this;
        }
        if (k1Var.decoderType_ != 0) {
            this.f344760d = k1Var.getDecoderTypeValue();
            onChanged();
        }
        if (k1Var.timingFillMode_ != 0) {
            this.f344761e = k1Var.getTimingFillModeValue();
            onChanged();
        }
        if (!k1Var.getFilePath().isEmpty()) {
            this.f344762f = k1Var.filePath_;
            onChanged();
        }
        if (k1Var.hasLayerSpatialDesc()) {
            p0 layerSpatialDesc = k1Var.getLayerSpatialDesc();
            p0 p0Var = this.f344763g;
            if (p0Var != null) {
                o0 o0VarNewBuilder = p0.newBuilder(p0Var);
                o0VarNewBuilder.e(layerSpatialDesc);
                this.f344763g = o0VarNewBuilder.buildPartial();
            } else {
                this.f344763g = layerSpatialDesc;
            }
            onChanged();
        }
        if (k1Var.getLayerIndex() != 0) {
            this.f344764h = k1Var.getLayerIndex();
            onChanged();
        }
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return k1.getDefaultInstance();
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return q2.C;
    }

    @Override // com.google.protobuf.q5
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = q2.D;
        j6Var.c(k1.class, j1.class);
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
    public com.google.protobuf.a m82mergeUnknownFields(wa waVar) {
        return (j1) m82mergeUnknownFields(waVar);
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
        return k1.getDefaultInstance();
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

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public o8 build() {
        k1 k1VarBuildPartial = buildPartial();
        if (k1VarBuildPartial.isInitialized()) {
            return k1VarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) k1VarBuildPartial);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ n8 mergeFrom(com.google.protobuf.d0 d0Var, t4 t4Var) throws Throwable {
        d(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public com.google.protobuf.a mergeFrom(k8 k8Var) {
        if (k8Var instanceof k1) {
            e((k1) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }

    public j1(r5 r5Var, b bVar) {
        super(r5Var);
        this.f344760d = 0;
        this.f344761e = 0;
        this.f344762f = "";
        boolean unused = l6.alwaysUseFieldBuilders;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public j8 mergeFrom(k8 k8Var) {
        if (k8Var instanceof k1) {
            e((k1) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }
}
