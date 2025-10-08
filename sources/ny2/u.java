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
public final class u extends q5 implements r8 {

    /* renamed from: d, reason: collision with root package name */
    public int f315473d;

    /* renamed from: e, reason: collision with root package name */
    public Object f315474e;

    /* renamed from: f, reason: collision with root package name */
    public n0 f315475f;

    /* renamed from: g, reason: collision with root package name */
    public t9 f315476g;

    public u(a aVar) {
        super(null);
        this.f315474e = "";
        if (l6.alwaysUseFieldBuilders) {
            e();
        }
    }

    @Override // com.google.protobuf.j8
    public j8 addRepeatedField(b4 b4Var, Object obj) {
        addRepeatedField(b4Var, obj);
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public k8 build() {
        v vVarBuildPartial = buildPartial();
        if (vVarBuildPartial.isInitialized()) {
            return vVarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) vVarBuildPartial);
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public v buildPartial() {
        v vVar = new v(this, null);
        int i16 = this.f315473d;
        int i17 = (i16 & 1) != 0 ? 1 : 0;
        vVar.f315480e = this.f315474e;
        if ((i16 & 2) != 0) {
            t9 t9Var = this.f315476g;
            if (t9Var == null) {
                vVar.f315481f = this.f315475f;
            } else {
                vVar.f315481f = (n0) t9Var.b();
            }
            i17 |= 2;
        }
        vVar.f315479d = i17;
        onBuilt();
        return vVar;
    }

    public Object clone() {
        return (u) m81clone();
    }

    public m0 d() {
        this.f315473d |= 2;
        onChanged();
        return (m0) e().d();
    }

    public final t9 e() {
        n0 n0Var;
        t9 t9Var = this.f315476g;
        if (t9Var == null) {
            if (t9Var == null) {
                n0Var = this.f315475f;
                if (n0Var == null) {
                    n0Var = n0.f315421m;
                }
            } else {
                n0Var = (n0) t9Var.e();
            }
            this.f315476g = new t9(n0Var, getParentForChildren(), isClean());
            this.f315475f = null;
        }
        return this.f315476g;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public ny2.u f(com.google.protobuf.d0 r2, com.google.protobuf.t4 r3) throws java.lang.Throwable {
        /*
            r1 = this;
            com.google.protobuf.e9 r0 = ny2.v.f315478i     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            ny2.t r0 = (ny2.t) r0     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            java.lang.Object r2 = r0.parsePartialFrom(r2, r3)     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            ny2.v r2 = (ny2.v) r2     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            r1.g(r2)
            return r1
        Le:
            r2 = move-exception
            goto L1c
        L10:
            r2 = move-exception
            com.google.protobuf.o8 r3 = r2.f27355d     // Catch: java.lang.Throwable -> Le
            ny2.v r3 = (ny2.v) r3     // Catch: java.lang.Throwable -> Le
            java.io.IOException r2 = r2.j()     // Catch: java.lang.Throwable -> L1a
            throw r2     // Catch: java.lang.Throwable -> L1a
        L1a:
            r2 = move-exception
            goto L1d
        L1c:
            r3 = 0
        L1d:
            if (r3 == 0) goto L22
            r1.g(r3)
        L22:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ny2.u.f(com.google.protobuf.d0, com.google.protobuf.t4):ny2.u");
    }

    public u g(v vVar) {
        n0 n0Var;
        n0 n0Var2;
        if (vVar == v.f315477h) {
            return this;
        }
        if ((vVar.f315479d & 1) != 0) {
            this.f315473d |= 1;
            this.f315474e = vVar.f315480e;
            onChanged();
        }
        if ((vVar.f315479d & 2) != 0) {
            n0 n0VarH = vVar.h();
            t9 t9Var = this.f315476g;
            if (t9Var == null) {
                if ((this.f315473d & 2) == 0 || (n0Var = this.f315475f) == null || n0Var == (n0Var2 = n0.f315421m)) {
                    this.f315475f = n0VarH;
                } else {
                    m0 builder = n0Var2.toBuilder();
                    builder.f(n0Var);
                    builder.f(n0VarH);
                    this.f315475f = builder.buildPartial();
                }
                onChanged();
            } else {
                t9Var.g(n0VarH);
            }
            this.f315473d |= 2;
        }
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return v.f315477h;
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return o0.f315438g;
    }

    public u h(String str) {
        str.getClass();
        this.f315473d |= 1;
        this.f315474e = str;
        onChanged();
        return this;
    }

    public u i(m0 m0Var) {
        t9 t9Var = this.f315476g;
        if (t9Var == null) {
            this.f315475f = m0Var.build();
            onChanged();
        } else {
            t9Var.i(m0Var.build());
        }
        this.f315473d |= 2;
        return this;
    }

    @Override // com.google.protobuf.q5
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = o0.f315439h;
        j6Var.c(v.class, u.class);
        return j6Var;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.p8
    public final boolean isInitialized() {
        return true;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.e, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ com.google.protobuf.a mergeFrom(com.google.protobuf.d0 d0Var, t4 t4Var) throws Throwable {
        f(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a
    /* renamed from: mergeUnknownFields */
    public com.google.protobuf.a m82mergeUnknownFields(wa waVar) {
        return (u) m82mergeUnknownFields(waVar);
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
        return v.f315477h;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.e, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ com.google.protobuf.e mergeFrom(com.google.protobuf.d0 d0Var, t4 t4Var) throws Throwable {
        f(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.j8
    public j8 setUnknownFields(wa waVar) {
        super.setUnknownFields(waVar);
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ j8 mergeFrom(com.google.protobuf.d0 d0Var, t4 t4Var) throws Throwable {
        f(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public o8 build() {
        v vVarBuildPartial = buildPartial();
        if (vVarBuildPartial.isInitialized()) {
            return vVarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) vVarBuildPartial);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ n8 mergeFrom(com.google.protobuf.d0 d0Var, t4 t4Var) throws Throwable {
        f(d0Var, t4Var);
        return this;
    }

    public u(r5 r5Var, a aVar) {
        super(r5Var);
        this.f315474e = "";
        if (l6.alwaysUseFieldBuilders) {
            e();
        }
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public com.google.protobuf.a mergeFrom(k8 k8Var) {
        if (k8Var instanceof v) {
            g((v) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public j8 mergeFrom(k8 k8Var) {
        if (k8Var instanceof v) {
            g((v) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }
}
