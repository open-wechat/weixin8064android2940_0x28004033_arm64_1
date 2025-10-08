package rf;

import com.google.protobuf.b4;
import com.google.protobuf.j6;
import com.google.protobuf.j8;
import com.google.protobuf.k8;
import com.google.protobuf.l6;
import com.google.protobuf.n8;
import com.google.protobuf.o8;
import com.google.protobuf.p9;
import com.google.protobuf.q5;
import com.google.protobuf.r3;
import com.google.protobuf.r5;
import com.google.protobuf.t4;
import com.google.protobuf.wa;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class a1 extends q5 implements c1 {

    /* renamed from: d */
    public int f344714d;

    /* renamed from: e */
    public List f344715e;

    /* renamed from: f */
    public p9 f344716f;

    /* renamed from: g */
    public p0 f344717g;

    /* renamed from: h */
    public s1 f344718h;

    /* renamed from: i */
    public t0 f344719i;

    /* renamed from: m */
    public float f344720m;

    /* renamed from: n */
    public int f344721n;

    public a1(b bVar) {
        super(null);
        this.f344715e = Collections.emptyList();
        if (l6.alwaysUseFieldBuilders) {
            d();
        }
    }

    @Override // com.google.protobuf.j8
    public j8 addRepeatedField(b4 b4Var, Object obj) {
        addRepeatedField(b4Var, obj);
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public k8 build() {
        b1 b1VarBuildPartial = buildPartial();
        if (b1VarBuildPartial.isInitialized()) {
            return b1VarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) b1VarBuildPartial);
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    /* renamed from: c */
    public b1 buildPartial() {
        b1 b1Var = new b1(this);
        int i16 = this.f344714d;
        p9 p9Var = this.f344716f;
        if (p9Var == null) {
            if ((i16 & 1) != 0) {
                this.f344715e = Collections.unmodifiableList(this.f344715e);
                this.f344714d &= -2;
            }
            b1Var.lyricInfos_ = this.f344715e;
        } else {
            b1Var.lyricInfos_ = p9Var.g();
        }
        b1Var.layerSpatialDesc_ = this.f344717g;
        b1Var.textStyle_ = this.f344718h;
        b1Var.layerStyle_ = this.f344719i;
        b1Var.maximumWidth_ = this.f344720m;
        b1Var.layerIndex_ = this.f344721n;
        onBuilt();
        return b1Var;
    }

    public Object clone() {
        return (a1) m97clone();
    }

    public final p9 d() {
        if (this.f344716f == null) {
            this.f344716f = new p9(this.f344715e, (this.f344714d & 1) != 0, getParentForChildren(), isClean());
            this.f344715e = null;
        }
        return this.f344716f;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public rf.a1 e(com.google.protobuf.d0 r3, com.google.protobuf.t4 r4) throws java.lang.Throwable {
        /*
            r2 = this;
            r0 = 0
            com.google.protobuf.e9 r1 = rf.b1.access$24700()     // Catch: java.lang.Throwable -> L11 com.google.protobuf.y6 -> L13
            java.lang.Object r3 = r1.parsePartialFrom(r3, r4)     // Catch: java.lang.Throwable -> L11 com.google.protobuf.y6 -> L13
            rf.b1 r3 = (rf.b1) r3     // Catch: java.lang.Throwable -> L11 com.google.protobuf.y6 -> L13
            if (r3 == 0) goto L10
            r2.f(r3)
        L10:
            return r2
        L11:
            r3 = move-exception
            goto L1f
        L13:
            r3 = move-exception
            com.google.protobuf.o8 r4 = r3.f27355d     // Catch: java.lang.Throwable -> L11
            rf.b1 r4 = (rf.b1) r4     // Catch: java.lang.Throwable -> L11
            java.io.IOException r3 = r3.j()     // Catch: java.lang.Throwable -> L1d
            throw r3     // Catch: java.lang.Throwable -> L1d
        L1d:
            r3 = move-exception
            r0 = r4
        L1f:
            if (r0 == 0) goto L24
            r2.f(r0)
        L24:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: rf.a1.e(com.google.protobuf.d0, com.google.protobuf.t4):rf.a1");
    }

    public a1 f(b1 b1Var) {
        if (b1Var == b1.getDefaultInstance()) {
            return this;
        }
        if (this.f344716f == null) {
            if (!b1Var.lyricInfos_.isEmpty()) {
                if (this.f344715e.isEmpty()) {
                    this.f344715e = b1Var.lyricInfos_;
                    this.f344714d &= -2;
                } else {
                    if ((this.f344714d & 1) == 0) {
                        this.f344715e = new ArrayList(this.f344715e);
                        this.f344714d |= 1;
                    }
                    this.f344715e.addAll(b1Var.lyricInfos_);
                }
                onChanged();
            }
        } else if (!b1Var.lyricInfos_.isEmpty()) {
            if (this.f344716f.p()) {
                this.f344716f.f27025a = null;
                this.f344716f = null;
                this.f344715e = b1Var.lyricInfos_;
                this.f344714d &= -2;
                this.f344716f = l6.alwaysUseFieldBuilders ? d() : null;
            } else {
                this.f344716f.b(b1Var.lyricInfos_);
            }
        }
        if (b1Var.hasLayerSpatialDesc()) {
            p0 layerSpatialDesc = b1Var.getLayerSpatialDesc();
            p0 p0Var = this.f344717g;
            if (p0Var != null) {
                o0 o0VarNewBuilder = p0.newBuilder(p0Var);
                o0VarNewBuilder.e(layerSpatialDesc);
                this.f344717g = o0VarNewBuilder.buildPartial();
            } else {
                this.f344717g = layerSpatialDesc;
            }
            onChanged();
        }
        if (b1Var.hasTextStyle()) {
            s1 textStyle = b1Var.getTextStyle();
            s1 s1Var = this.f344718h;
            if (s1Var != null) {
                r1 r1VarNewBuilder = s1.newBuilder(s1Var);
                r1VarNewBuilder.e(textStyle);
                this.f344718h = r1VarNewBuilder.buildPartial();
            } else {
                this.f344718h = textStyle;
            }
            onChanged();
        }
        if (b1Var.hasLayerStyle()) {
            t0 layerStyle = b1Var.getLayerStyle();
            t0 t0Var = this.f344719i;
            if (t0Var != null) {
                s0 s0VarNewBuilder = t0.newBuilder(t0Var);
                s0VarNewBuilder.e(layerStyle);
                this.f344719i = s0VarNewBuilder.buildPartial();
            } else {
                this.f344719i = layerStyle;
            }
            onChanged();
        }
        if (b1Var.getMaximumWidth() != 0.0f) {
            this.f344720m = b1Var.getMaximumWidth();
            onChanged();
        }
        if (b1Var.getLayerIndex() != 0) {
            this.f344721n = b1Var.getLayerIndex();
            onChanged();
        }
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return b1.getDefaultInstance();
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return q2.K;
    }

    @Override // com.google.protobuf.q5
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = q2.L;
        j6Var.c(b1.class, a1.class);
        return j6Var;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.p8
    public final boolean isInitialized() {
        return true;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.e, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ com.google.protobuf.a mergeFrom(com.google.protobuf.d0 d0Var, t4 t4Var) throws Throwable {
        e(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a
    /* renamed from: mergeUnknownFields */
    public com.google.protobuf.a m98mergeUnknownFields(wa waVar) {
        return (a1) m98mergeUnknownFields(waVar);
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
        return b1.getDefaultInstance();
    }

    @Override // com.google.protobuf.a, com.google.protobuf.e, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ com.google.protobuf.e mergeFrom(com.google.protobuf.d0 d0Var, t4 t4Var) throws Throwable {
        e(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.j8
    public j8 setUnknownFields(wa waVar) {
        super.setUnknownFields(waVar);
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ j8 mergeFrom(com.google.protobuf.d0 d0Var, t4 t4Var) throws Throwable {
        e(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public o8 build() {
        b1 b1VarBuildPartial = buildPartial();
        if (b1VarBuildPartial.isInitialized()) {
            return b1VarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) b1VarBuildPartial);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ n8 mergeFrom(com.google.protobuf.d0 d0Var, t4 t4Var) throws Throwable {
        e(d0Var, t4Var);
        return this;
    }

    public a1(r5 r5Var, b bVar) {
        super(r5Var);
        this.f344715e = Collections.emptyList();
        if (l6.alwaysUseFieldBuilders) {
            d();
        }
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public com.google.protobuf.a mergeFrom(k8 k8Var) {
        if (k8Var instanceof b1) {
            f((b1) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public j8 mergeFrom(k8 k8Var) {
        if (k8Var instanceof b1) {
            f((b1) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }
}
