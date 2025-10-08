package ny2;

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
import com.google.protobuf.r8;
import com.google.protobuf.t4;
import com.google.protobuf.wa;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class i extends q5 implements r8 {

    /* renamed from: d, reason: collision with root package name */
    public int f315385d;

    /* renamed from: e, reason: collision with root package name */
    public List f315386e;

    /* renamed from: f, reason: collision with root package name */
    public p9 f315387f;

    public i(a aVar) {
        super(null);
        this.f315386e = Collections.emptyList();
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
        j jVarBuildPartial = buildPartial();
        if (jVarBuildPartial.isInitialized()) {
            return jVarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) jVarBuildPartial);
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public j buildPartial() {
        j jVar = new j(this, null);
        int i16 = this.f315385d;
        p9 p9Var = this.f315387f;
        if (p9Var == null) {
            if ((i16 & 1) != 0) {
                this.f315386e = Collections.unmodifiableList(this.f315386e);
                this.f315385d &= -2;
            }
            jVar.f315390d = this.f315386e;
        } else {
            jVar.f315390d = p9Var.g();
        }
        onBuilt();
        return jVar;
    }

    public Object clone() {
        return (i) m81clone();
    }

    public final p9 d() {
        if (this.f315387f == null) {
            this.f315387f = new p9(this.f315386e, (this.f315385d & 1) != 0, getParentForChildren(), isClean());
            this.f315386e = null;
        }
        return this.f315387f;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public ny2.i e(com.google.protobuf.d0 r2, com.google.protobuf.t4 r3) throws java.lang.Throwable {
        /*
            r1 = this;
            com.google.protobuf.e9 r0 = ny2.j.f315389g     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            ny2.h r0 = (ny2.h) r0     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            java.lang.Object r2 = r0.parsePartialFrom(r2, r3)     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            ny2.j r2 = (ny2.j) r2     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            r1.f(r2)
            return r1
        Le:
            r2 = move-exception
            goto L1c
        L10:
            r2 = move-exception
            com.google.protobuf.o8 r3 = r2.f27355d     // Catch: java.lang.Throwable -> Le
            ny2.j r3 = (ny2.j) r3     // Catch: java.lang.Throwable -> Le
            java.io.IOException r2 = r2.j()     // Catch: java.lang.Throwable -> L1a
            throw r2     // Catch: java.lang.Throwable -> L1a
        L1a:
            r2 = move-exception
            goto L1d
        L1c:
            r3 = 0
        L1d:
            if (r3 == 0) goto L22
            r1.f(r3)
        L22:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ny2.i.e(com.google.protobuf.d0, com.google.protobuf.t4):ny2.i");
    }

    public i f(j jVar) {
        if (jVar == j.f315388f) {
            return this;
        }
        if (this.f315387f == null) {
            if (!jVar.f315390d.isEmpty()) {
                if (this.f315386e.isEmpty()) {
                    this.f315386e = jVar.f315390d;
                    this.f315385d &= -2;
                } else {
                    if ((this.f315385d & 1) == 0) {
                        this.f315386e = new ArrayList(this.f315386e);
                        this.f315385d |= 1;
                    }
                    this.f315386e.addAll(jVar.f315390d);
                }
                onChanged();
            }
        } else if (!jVar.f315390d.isEmpty()) {
            if (this.f315387f.p()) {
                this.f315387f.f27025a = null;
                this.f315387f = null;
                this.f315386e = jVar.f315390d;
                this.f315385d &= -2;
                this.f315387f = l6.alwaysUseFieldBuilders ? d() : null;
            } else {
                this.f315387f.b(jVar.f315390d);
            }
        }
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return j.f315388f;
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return o0.f315442k;
    }

    @Override // com.google.protobuf.q5
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = o0.f315443l;
        j6Var.c(j.class, i.class);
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
    public com.google.protobuf.a m82mergeUnknownFields(wa waVar) {
        return (i) m82mergeUnknownFields(waVar);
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
        return j.f315388f;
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
        j jVarBuildPartial = buildPartial();
        if (jVarBuildPartial.isInitialized()) {
            return jVarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) jVarBuildPartial);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ n8 mergeFrom(com.google.protobuf.d0 d0Var, t4 t4Var) throws Throwable {
        e(d0Var, t4Var);
        return this;
    }

    public i(r5 r5Var, a aVar) {
        super(r5Var);
        this.f315386e = Collections.emptyList();
        if (l6.alwaysUseFieldBuilders) {
            d();
        }
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public com.google.protobuf.a mergeFrom(k8 k8Var) {
        if (k8Var instanceof j) {
            f((j) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public j8 mergeFrom(k8 k8Var) {
        if (k8Var instanceof j) {
            f((j) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }
}
