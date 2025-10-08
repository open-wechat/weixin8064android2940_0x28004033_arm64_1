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
public final class n extends q5 implements q {

    /* renamed from: d, reason: collision with root package name */
    public int f344778d;

    /* renamed from: e, reason: collision with root package name */
    public Object f344779e;

    public n(b bVar) {
        super(null);
        this.f344778d = 0;
        boolean unused = l6.alwaysUseFieldBuilders;
    }

    @Override // com.google.protobuf.j8
    public j8 addRepeatedField(b4 b4Var, Object obj) {
        addRepeatedField(b4Var, obj);
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public k8 build() {
        p pVarBuildPartial = buildPartial();
        if (pVarBuildPartial.isInitialized()) {
            return pVarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) pVarBuildPartial);
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public p buildPartial() {
        p pVar = new p(this);
        if (this.f344778d == 1) {
            pVar.clip_ = this.f344779e;
        }
        if (this.f344778d == 2) {
            pVar.clip_ = this.f344779e;
        }
        if (this.f344778d == 3) {
            pVar.clip_ = this.f344779e;
        }
        pVar.clipCase_ = this.f344778d;
        onBuilt();
        return pVar;
    }

    public Object clone() {
        return (n) m65clone();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public rf.n d(com.google.protobuf.d0 r3, com.google.protobuf.t4 r4) throws java.lang.Throwable {
        /*
            r2 = this;
            r0 = 0
            com.google.protobuf.e9 r1 = rf.p.access$15400()     // Catch: java.lang.Throwable -> L11 com.google.protobuf.y6 -> L13
            java.lang.Object r3 = r1.parsePartialFrom(r3, r4)     // Catch: java.lang.Throwable -> L11 com.google.protobuf.y6 -> L13
            rf.p r3 = (rf.p) r3     // Catch: java.lang.Throwable -> L11 com.google.protobuf.y6 -> L13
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
            rf.p r4 = (rf.p) r4     // Catch: java.lang.Throwable -> L11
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
        throw new UnsupportedOperationException("Method not decompiled: rf.n.d(com.google.protobuf.d0, com.google.protobuf.t4):rf.n");
    }

    public n e(p pVar) {
        if (pVar == p.getDefaultInstance()) {
            return this;
        }
        int iOrdinal = pVar.getClipCase().ordinal();
        if (iOrdinal == 0) {
            l0 imageClip = pVar.getImageClip();
            if (this.f344778d != 1 || this.f344779e == l0.getDefaultInstance()) {
                this.f344779e = imageClip;
            } else {
                k0 k0VarNewBuilder = l0.newBuilder((l0) this.f344779e);
                k0VarNewBuilder.e(imageClip);
                this.f344779e = k0VarNewBuilder.buildPartial();
            }
            onChanged();
            this.f344778d = 1;
        } else if (iOrdinal == 1) {
            o2 videoClip = pVar.getVideoClip();
            if (this.f344778d != 2 || this.f344779e == o2.getDefaultInstance()) {
                this.f344779e = videoClip;
            } else {
                n2 n2VarNewBuilder = o2.newBuilder((o2) this.f344779e);
                n2VarNewBuilder.e(videoClip);
                this.f344779e = n2VarNewBuilder.buildPartial();
            }
            onChanged();
            this.f344778d = 2;
        } else if (iOrdinal == 2) {
            j audioClip = pVar.getAudioClip();
            if (this.f344778d != 3 || this.f344779e == j.getDefaultInstance()) {
                this.f344779e = audioClip;
            } else {
                i iVarNewBuilder = j.newBuilder((j) this.f344779e);
                iVarNewBuilder.e(audioClip);
                this.f344779e = iVarNewBuilder.buildPartial();
            }
            onChanged();
            this.f344778d = 3;
        }
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return p.getDefaultInstance();
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return q2.f344825y;
    }

    @Override // com.google.protobuf.q5
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = q2.f344826z;
        j6Var.c(p.class, n.class);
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
        return (n) m66mergeUnknownFields(waVar);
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
        return p.getDefaultInstance();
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

    public n(r5 r5Var, b bVar) {
        super(r5Var);
        this.f344778d = 0;
        boolean unused = l6.alwaysUseFieldBuilders;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public o8 build() {
        p pVarBuildPartial = buildPartial();
        if (pVarBuildPartial.isInitialized()) {
            return pVarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) pVarBuildPartial);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ n8 mergeFrom(com.google.protobuf.d0 d0Var, t4 t4Var) throws Throwable {
        d(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public com.google.protobuf.a mergeFrom(k8 k8Var) {
        if (k8Var instanceof p) {
            e((p) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public j8 mergeFrom(k8 k8Var) {
        if (k8Var instanceof p) {
            e((p) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }
}
