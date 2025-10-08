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
public final class i extends q5 implements k {

    /* renamed from: d */
    public f f344756d;

    /* renamed from: e */
    public a2 f344757e;

    /* renamed from: f */
    public float f344758f;

    /* renamed from: g */
    public boolean f344759g;

    public i(b bVar) {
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
        j jVarBuildPartial = buildPartial();
        if (jVarBuildPartial.isInitialized()) {
            return jVarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) jVarBuildPartial);
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    /* renamed from: c */
    public j buildPartial() {
        j jVar = new j(this);
        jVar.asset_ = this.f344756d;
        jVar.timeRange_ = this.f344757e;
        jVar.volume_ = this.f344758f;
        jVar.looping_ = this.f344759g;
        onBuilt();
        return jVar;
    }

    public Object clone() {
        return (i) m97clone();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public rf.i d(com.google.protobuf.d0 r3, com.google.protobuf.t4 r4) throws java.lang.Throwable {
        /*
            r2 = this;
            r0 = 0
            com.google.protobuf.e9 r1 = rf.j.access$14300()     // Catch: java.lang.Throwable -> L11 com.google.protobuf.y6 -> L13
            java.lang.Object r3 = r1.parsePartialFrom(r3, r4)     // Catch: java.lang.Throwable -> L11 com.google.protobuf.y6 -> L13
            rf.j r3 = (rf.j) r3     // Catch: java.lang.Throwable -> L11 com.google.protobuf.y6 -> L13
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
            rf.j r4 = (rf.j) r4     // Catch: java.lang.Throwable -> L11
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
        throw new UnsupportedOperationException("Method not decompiled: rf.i.d(com.google.protobuf.d0, com.google.protobuf.t4):rf.i");
    }

    public i e(j jVar) {
        if (jVar == j.getDefaultInstance()) {
            return this;
        }
        if (jVar.hasAsset()) {
            f asset = jVar.getAsset();
            f fVar = this.f344756d;
            if (fVar != null) {
                d dVarNewBuilder = f.newBuilder(fVar);
                dVarNewBuilder.e(asset);
                this.f344756d = dVarNewBuilder.buildPartial();
            } else {
                this.f344756d = asset;
            }
            onChanged();
        }
        if (jVar.hasTimeRange()) {
            a2 timeRange = jVar.getTimeRange();
            a2 a2Var = this.f344757e;
            if (a2Var != null) {
                z1 z1VarNewBuilder = a2.newBuilder(a2Var);
                z1VarNewBuilder.e(timeRange);
                this.f344757e = z1VarNewBuilder.buildPartial();
            } else {
                this.f344757e = timeRange;
            }
            onChanged();
        }
        if (jVar.getVolume() != 0.0f) {
            this.f344758f = jVar.getVolume();
            onChanged();
        }
        if (jVar.getLooping()) {
            this.f344759g = jVar.getLooping();
            onChanged();
        }
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return j.getDefaultInstance();
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return q2.f344823w;
    }

    @Override // com.google.protobuf.q5
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = q2.f344824x;
        j6Var.c(j.class, i.class);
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
        return (i) m98mergeUnknownFields(waVar);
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
        return j.getDefaultInstance();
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

    public i(r5 r5Var, b bVar) {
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
        j jVarBuildPartial = buildPartial();
        if (jVarBuildPartial.isInitialized()) {
            return jVarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) jVarBuildPartial);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ n8 mergeFrom(com.google.protobuf.d0 d0Var, t4 t4Var) throws Throwable {
        d(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public com.google.protobuf.a mergeFrom(k8 k8Var) {
        if (k8Var instanceof j) {
            e((j) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public j8 mergeFrom(k8 k8Var) {
        if (k8Var instanceof j) {
            e((j) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }
}
