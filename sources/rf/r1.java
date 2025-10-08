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
public final class r1 extends q5 implements t1 {

    /* renamed from: d */
    public t f344827d;

    /* renamed from: e */
    public t f344828e;

    /* renamed from: f */
    public float f344829f;

    /* renamed from: g */
    public float f344830g;

    /* renamed from: h */
    public Object f344831h;

    /* renamed from: i */
    public Object f344832i;

    /* renamed from: m */
    public g2 f344833m;

    /* renamed from: n */
    public t f344834n;

    /* renamed from: o */
    public float f344835o;

    public r1(b bVar) {
        super(null);
        this.f344831h = "";
        this.f344832i = "";
        boolean unused = l6.alwaysUseFieldBuilders;
    }

    @Override // com.google.protobuf.j8
    public j8 addRepeatedField(b4 b4Var, Object obj) {
        addRepeatedField(b4Var, obj);
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public k8 build() {
        s1 s1VarBuildPartial = buildPartial();
        if (s1VarBuildPartial.isInitialized()) {
            return s1VarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) s1VarBuildPartial);
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    /* renamed from: c */
    public s1 buildPartial() {
        s1 s1Var = new s1(this);
        s1Var.fillColor_ = this.f344827d;
        s1Var.strokeColor_ = this.f344828e;
        s1Var.strokeWidth_ = this.f344829f;
        s1Var.fontSize_ = this.f344830g;
        s1Var.fontName_ = this.f344831h;
        s1Var.fontFilePath_ = this.f344832i;
        s1Var.shadowOffset_ = this.f344833m;
        s1Var.shadowColor_ = this.f344834n;
        s1Var.shadowRadius_ = this.f344835o;
        onBuilt();
        return s1Var;
    }

    public Object clone() {
        return (r1) m97clone();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public rf.r1 d(com.google.protobuf.d0 r3, com.google.protobuf.t4 r4) throws java.lang.Throwable {
        /*
            r2 = this;
            r0 = 0
            com.google.protobuf.e9 r1 = rf.s1.access$19900()     // Catch: java.lang.Throwable -> L11 com.google.protobuf.y6 -> L13
            java.lang.Object r3 = r1.parsePartialFrom(r3, r4)     // Catch: java.lang.Throwable -> L11 com.google.protobuf.y6 -> L13
            rf.s1 r3 = (rf.s1) r3     // Catch: java.lang.Throwable -> L11 com.google.protobuf.y6 -> L13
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
            rf.s1 r4 = (rf.s1) r4     // Catch: java.lang.Throwable -> L11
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
        throw new UnsupportedOperationException("Method not decompiled: rf.r1.d(com.google.protobuf.d0, com.google.protobuf.t4):rf.r1");
    }

    public r1 e(s1 s1Var) {
        if (s1Var == s1.getDefaultInstance()) {
            return this;
        }
        if (s1Var.hasFillColor()) {
            t fillColor = s1Var.getFillColor();
            t tVar = this.f344827d;
            if (tVar != null) {
                s sVarNewBuilder = t.newBuilder(tVar);
                sVarNewBuilder.e(fillColor);
                this.f344827d = sVarNewBuilder.buildPartial();
            } else {
                this.f344827d = fillColor;
            }
            onChanged();
        }
        if (s1Var.hasStrokeColor()) {
            t strokeColor = s1Var.getStrokeColor();
            t tVar2 = this.f344828e;
            if (tVar2 != null) {
                s sVarNewBuilder2 = t.newBuilder(tVar2);
                sVarNewBuilder2.e(strokeColor);
                this.f344828e = sVarNewBuilder2.buildPartial();
            } else {
                this.f344828e = strokeColor;
            }
            onChanged();
        }
        if (s1Var.getStrokeWidth() != 0.0f) {
            this.f344829f = s1Var.getStrokeWidth();
            onChanged();
        }
        if (s1Var.getFontSize() != 0.0f) {
            this.f344830g = s1Var.getFontSize();
            onChanged();
        }
        if (!s1Var.getFontName().isEmpty()) {
            this.f344831h = s1Var.fontName_;
            onChanged();
        }
        if (!s1Var.getFontFilePath().isEmpty()) {
            this.f344832i = s1Var.fontFilePath_;
            onChanged();
        }
        if (s1Var.hasShadowOffset()) {
            g2 shadowOffset = s1Var.getShadowOffset();
            g2 g2Var = this.f344833m;
            if (g2Var != null) {
                f2 f2VarNewBuilder = g2.newBuilder(g2Var);
                f2VarNewBuilder.e(shadowOffset);
                this.f344833m = f2VarNewBuilder.buildPartial();
            } else {
                this.f344833m = shadowOffset;
            }
            onChanged();
        }
        if (s1Var.hasShadowColor()) {
            t shadowColor = s1Var.getShadowColor();
            t tVar3 = this.f344834n;
            if (tVar3 != null) {
                s sVarNewBuilder3 = t.newBuilder(tVar3);
                sVarNewBuilder3.e(shadowColor);
                this.f344834n = sVarNewBuilder3.buildPartial();
            } else {
                this.f344834n = shadowColor;
            }
            onChanged();
        }
        if (s1Var.getShadowRadius() != 0.0f) {
            this.f344835o = s1Var.getShadowRadius();
            onChanged();
        }
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return s1.getDefaultInstance();
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return q2.E;
    }

    @Override // com.google.protobuf.q5
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = q2.F;
        j6Var.c(s1.class, r1.class);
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
        return (r1) m98mergeUnknownFields(waVar);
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
        return s1.getDefaultInstance();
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
        s1 s1VarBuildPartial = buildPartial();
        if (s1VarBuildPartial.isInitialized()) {
            return s1VarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) s1VarBuildPartial);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ n8 mergeFrom(com.google.protobuf.d0 d0Var, t4 t4Var) throws Throwable {
        d(d0Var, t4Var);
        return this;
    }

    public r1(r5 r5Var, b bVar) {
        super(r5Var);
        this.f344831h = "";
        this.f344832i = "";
        boolean unused = l6.alwaysUseFieldBuilders;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public com.google.protobuf.a mergeFrom(k8 k8Var) {
        if (k8Var instanceof s1) {
            e((s1) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public j8 mergeFrom(k8 k8Var) {
        if (k8Var instanceof s1) {
            e((s1) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }
}
