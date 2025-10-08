package ny2;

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
import com.google.protobuf.r8;
import com.google.protobuf.t4;
import com.google.protobuf.t9;
import com.google.protobuf.wa;

/* loaded from: classes14.dex */
public final class e extends q5 implements r8 {

    /* renamed from: d, reason: collision with root package name */
    public int f315356d;

    /* renamed from: e, reason: collision with root package name */
    public Object f315357e;

    /* renamed from: f, reason: collision with root package name */
    public int f315358f;

    /* renamed from: g, reason: collision with root package name */
    public e0 f315359g;

    /* renamed from: h, reason: collision with root package name */
    public t9 f315360h;

    public e(a aVar) {
        super(null);
        this.f315357e = "";
        maybeForceBuilderInitialization();
    }

    @Override // com.google.protobuf.j8
    public j8 addRepeatedField(b4 b4Var, Object obj) {
        addRepeatedField(b4Var, obj);
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public k8 build() {
        f fVarBuildPartial = buildPartial();
        if (fVarBuildPartial.isInitialized()) {
            return fVarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) fVarBuildPartial);
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public f buildPartial() {
        f fVar = new f(this, null);
        int i16 = this.f315356d;
        int i17 = (i16 & 1) != 0 ? 1 : 0;
        fVar.f315368e = this.f315357e;
        if ((i16 & 2) != 0) {
            fVar.f315369f = this.f315358f;
            i17 |= 2;
        }
        if ((i16 & 4) != 0) {
            t9 t9Var = this.f315360h;
            if (t9Var == null) {
                fVar.f315370g = this.f315359g;
            } else {
                fVar.f315370g = (e0) t9Var.b();
            }
            i17 |= 4;
        }
        fVar.f315367d = i17;
        onBuilt();
        return fVar;
    }

    public Object clone() {
        return (e) m81clone();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public ny2.e d(com.google.protobuf.d0 r2, com.google.protobuf.t4 r3) throws java.lang.Throwable {
        /*
            r1 = this;
            com.google.protobuf.e9 r0 = ny2.f.f315366m     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            ny2.d r0 = (ny2.d) r0     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            java.lang.Object r2 = r0.parsePartialFrom(r2, r3)     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            ny2.f r2 = (ny2.f) r2     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            r1.e(r2)
            return r1
        Le:
            r2 = move-exception
            goto L1c
        L10:
            r2 = move-exception
            com.google.protobuf.o8 r3 = r2.f27355d     // Catch: java.lang.Throwable -> Le
            ny2.f r3 = (ny2.f) r3     // Catch: java.lang.Throwable -> Le
            java.io.IOException r2 = r2.j()     // Catch: java.lang.Throwable -> L1a
            throw r2     // Catch: java.lang.Throwable -> L1a
        L1a:
            r2 = move-exception
            goto L1d
        L1c:
            r3 = 0
        L1d:
            if (r3 == 0) goto L22
            r1.e(r3)
        L22:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ny2.e.d(com.google.protobuf.d0, com.google.protobuf.t4):ny2.e");
    }

    public e e(f fVar) {
        e0 e0Var;
        e0 e0Var2;
        if (fVar == f.f315365i) {
            return this;
        }
        if ((fVar.f315367d & 1) != 0) {
            this.f315356d |= 1;
            this.f315357e = fVar.f315368e;
            onChanged();
        }
        if ((fVar.f315367d & 2) != 0) {
            int i16 = fVar.f315369f;
            this.f315356d |= 2;
            this.f315358f = i16;
            onChanged();
        }
        if ((fVar.f315367d & 4) != 0) {
            e0 e0VarI = fVar.i();
            t9 t9Var = this.f315360h;
            if (t9Var == null) {
                if ((this.f315356d & 4) == 0 || (e0Var = this.f315359g) == null || e0Var == (e0Var2 = e0.f315361f)) {
                    this.f315359g = e0VarI;
                } else {
                    d0 builder = e0Var2.toBuilder();
                    builder.f(e0Var);
                    builder.f(e0VarI);
                    this.f315359g = builder.buildPartial();
                }
                onChanged();
            } else {
                t9Var.g(e0VarI);
            }
            this.f315356d |= 4;
        }
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return f.f315365i;
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return o0.f315450s;
    }

    @Override // com.google.protobuf.q5
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = o0.f315451t;
        j6Var.c(f.class, e.class);
        return j6Var;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.p8
    public final boolean isInitialized() {
        return true;
    }

    public final void maybeForceBuilderInitialization() {
        t9 t9Var;
        e0 e0Var;
        if (l6.alwaysUseFieldBuilders && (t9Var = this.f315360h) == null) {
            if (t9Var == null) {
                e0Var = this.f315359g;
                if (e0Var == null) {
                    e0Var = e0.f315361f;
                }
            } else {
                e0Var = (e0) t9Var.e();
            }
            this.f315360h = new t9(e0Var, getParentForChildren(), isClean());
            this.f315359g = null;
        }
    }

    @Override // com.google.protobuf.a, com.google.protobuf.e, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ com.google.protobuf.a mergeFrom(com.google.protobuf.d0 d0Var, t4 t4Var) throws Throwable {
        d(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a
    /* renamed from: mergeUnknownFields */
    public com.google.protobuf.a m82mergeUnknownFields(wa waVar) {
        return (e) m82mergeUnknownFields(waVar);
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
        return f.f315365i;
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

    public e(r5 r5Var, a aVar) {
        super(r5Var);
        this.f315357e = "";
        maybeForceBuilderInitialization();
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public o8 build() {
        f fVarBuildPartial = buildPartial();
        if (fVarBuildPartial.isInitialized()) {
            return fVarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) fVarBuildPartial);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ n8 mergeFrom(com.google.protobuf.d0 d0Var, t4 t4Var) throws Throwable {
        d(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public com.google.protobuf.a mergeFrom(k8 k8Var) {
        if (k8Var instanceof f) {
            e((f) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public j8 mergeFrom(k8 k8Var) {
        if (k8Var instanceof f) {
            e((f) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }
}
