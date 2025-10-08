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
public final class n1 extends q5 implements p1 {

    /* renamed from: d, reason: collision with root package name */
    public Object f344780d;

    /* renamed from: e, reason: collision with root package name */
    public s1 f344781e;

    /* renamed from: f, reason: collision with root package name */
    public t0 f344782f;

    /* renamed from: g, reason: collision with root package name */
    public p0 f344783g;

    /* renamed from: h, reason: collision with root package name */
    public float f344784h;

    /* renamed from: i, reason: collision with root package name */
    public int f344785i;

    public n1(b bVar) {
        super(null);
        this.f344780d = "";
        boolean unused = l6.alwaysUseFieldBuilders;
    }

    @Override // com.google.protobuf.j8
    public j8 addRepeatedField(b4 b4Var, Object obj) {
        addRepeatedField(b4Var, obj);
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public k8 build() {
        o1 o1VarBuildPartial = buildPartial();
        if (o1VarBuildPartial.isInitialized()) {
            return o1VarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) o1VarBuildPartial);
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public o1 buildPartial() {
        o1 o1Var = new o1(this);
        o1Var.text_ = this.f344780d;
        o1Var.textStyle_ = this.f344781e;
        o1Var.layerStyle_ = this.f344782f;
        o1Var.layerSpatialDesc_ = this.f344783g;
        o1Var.maximumWidth_ = this.f344784h;
        o1Var.layerIndex_ = this.f344785i;
        onBuilt();
        return o1Var;
    }

    public Object clone() {
        return (n1) m65clone();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public rf.n1 d(com.google.protobuf.d0 r3, com.google.protobuf.t4 r4) throws java.lang.Throwable {
        /*
            r2 = this;
            r0 = 0
            com.google.protobuf.e9 r1 = rf.o1.access$23000()     // Catch: java.lang.Throwable -> L11 com.google.protobuf.y6 -> L13
            java.lang.Object r3 = r1.parsePartialFrom(r3, r4)     // Catch: java.lang.Throwable -> L11 com.google.protobuf.y6 -> L13
            rf.o1 r3 = (rf.o1) r3     // Catch: java.lang.Throwable -> L11 com.google.protobuf.y6 -> L13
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
            rf.o1 r4 = (rf.o1) r4     // Catch: java.lang.Throwable -> L11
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
        throw new UnsupportedOperationException("Method not decompiled: rf.n1.d(com.google.protobuf.d0, com.google.protobuf.t4):rf.n1");
    }

    public n1 e(o1 o1Var) {
        if (o1Var == o1.getDefaultInstance()) {
            return this;
        }
        if (!o1Var.getText().isEmpty()) {
            this.f344780d = o1Var.text_;
            onChanged();
        }
        if (o1Var.hasTextStyle()) {
            s1 textStyle = o1Var.getTextStyle();
            s1 s1Var = this.f344781e;
            if (s1Var != null) {
                r1 r1VarNewBuilder = s1.newBuilder(s1Var);
                r1VarNewBuilder.e(textStyle);
                this.f344781e = r1VarNewBuilder.buildPartial();
            } else {
                this.f344781e = textStyle;
            }
            onChanged();
        }
        if (o1Var.hasLayerStyle()) {
            t0 layerStyle = o1Var.getLayerStyle();
            t0 t0Var = this.f344782f;
            if (t0Var != null) {
                s0 s0VarNewBuilder = t0.newBuilder(t0Var);
                s0VarNewBuilder.e(layerStyle);
                this.f344782f = s0VarNewBuilder.buildPartial();
            } else {
                this.f344782f = layerStyle;
            }
            onChanged();
        }
        if (o1Var.hasLayerSpatialDesc()) {
            p0 layerSpatialDesc = o1Var.getLayerSpatialDesc();
            p0 p0Var = this.f344783g;
            if (p0Var != null) {
                o0 o0VarNewBuilder = p0.newBuilder(p0Var);
                o0VarNewBuilder.e(layerSpatialDesc);
                this.f344783g = o0VarNewBuilder.buildPartial();
            } else {
                this.f344783g = layerSpatialDesc;
            }
            onChanged();
        }
        if (o1Var.getMaximumWidth() != 0.0f) {
            this.f344784h = o1Var.getMaximumWidth();
            onChanged();
        }
        if (o1Var.getLayerIndex() != 0) {
            this.f344785i = o1Var.getLayerIndex();
            onChanged();
        }
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return o1.getDefaultInstance();
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return q2.I;
    }

    @Override // com.google.protobuf.q5
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = q2.f344800J;
        j6Var.c(o1.class, n1.class);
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
    public com.google.protobuf.a m66mergeUnknownFields(wa waVar) {
        return (n1) m66mergeUnknownFields(waVar);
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
        return o1.getDefaultInstance();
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

    public n1(r5 r5Var, b bVar) {
        super(r5Var);
        this.f344780d = "";
        boolean unused = l6.alwaysUseFieldBuilders;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public o8 build() {
        o1 o1VarBuildPartial = buildPartial();
        if (o1VarBuildPartial.isInitialized()) {
            return o1VarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) o1VarBuildPartial);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ n8 mergeFrom(com.google.protobuf.d0 d0Var, t4 t4Var) throws Throwable {
        d(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public com.google.protobuf.a mergeFrom(k8 k8Var) {
        if (k8Var instanceof o1) {
            e((o1) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public j8 mergeFrom(k8 k8Var) {
        if (k8Var instanceof o1) {
            e((o1) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }
}
