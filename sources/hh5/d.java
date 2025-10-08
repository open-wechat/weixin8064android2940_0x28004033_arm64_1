package hh5;

import com.google.protobuf.b4;
import com.google.protobuf.b8;
import com.google.protobuf.c8;
import com.google.protobuf.d0;
import com.google.protobuf.d8;
import com.google.protobuf.e8;
import com.google.protobuf.j6;
import com.google.protobuf.j8;
import com.google.protobuf.k8;
import com.google.protobuf.n8;
import com.google.protobuf.o8;
import com.google.protobuf.q5;
import com.google.protobuf.r3;
import com.google.protobuf.r5;
import com.google.protobuf.r8;
import com.google.protobuf.t4;
import com.google.protobuf.wa;
import java.util.Collections;
import java.util.LinkedHashMap;

/* loaded from: classes14.dex */
public final class d extends q5 implements r8 {

    /* renamed from: d, reason: collision with root package name */
    public long f261725d;

    /* renamed from: e, reason: collision with root package name */
    public long f261726e;

    /* renamed from: f, reason: collision with root package name */
    public Object f261727f;

    /* renamed from: g, reason: collision with root package name */
    public d8 f261728g;

    /* renamed from: h, reason: collision with root package name */
    public int f261729h;

    /* renamed from: i, reason: collision with root package name */
    public int f261730i;

    public d(b bVar) {
        super(null);
        this.f261727f = "";
        f fVar = f.f261732n;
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
        fVar.f261734d = this.f261725d;
        fVar.f261735e = this.f261726e;
        fVar.f261736f = this.f261727f;
        d8 d8Var = this.f261728g;
        if (d8Var == null) {
            d8Var = new d8(e.f261731a, c8.MAP, Collections.emptyMap());
        }
        fVar.f261737g = d8Var;
        d8Var.f26641a = false;
        fVar.f261738h = this.f261729h;
        fVar.f261739i = this.f261730i;
        onBuilt();
        return fVar;
    }

    public Object clone() {
        return (d) m81clone();
    }

    public final d8 d() {
        onChanged();
        d8 d8Var = this.f261728g;
        c8 c8Var = c8.MAP;
        if (d8Var == null) {
            this.f261728g = new d8(e.f261731a, c8Var, new LinkedHashMap());
        }
        if (!this.f261728g.f26641a) {
            d8 d8Var2 = this.f261728g;
            this.f261728g = new d8(d8Var2.f26645e, c8Var, e8.c(d8Var2.e()));
        }
        return this.f261728g;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public hh5.d e(com.google.protobuf.d0 r2, com.google.protobuf.t4 r3) throws java.lang.Throwable {
        /*
            r1 = this;
            com.google.protobuf.e9 r0 = hh5.f.f261733o     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            hh5.c r0 = (hh5.c) r0     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            java.lang.Object r2 = r0.parsePartialFrom(r2, r3)     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            hh5.f r2 = (hh5.f) r2     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            r1.f(r2)
            return r1
        Le:
            r2 = move-exception
            goto L1c
        L10:
            r2 = move-exception
            com.google.protobuf.o8 r3 = r2.f27355d     // Catch: java.lang.Throwable -> Le
            hh5.f r3 = (hh5.f) r3     // Catch: java.lang.Throwable -> Le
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
        throw new UnsupportedOperationException("Method not decompiled: hh5.d.e(com.google.protobuf.d0, com.google.protobuf.t4):hh5.d");
    }

    public d f(f fVar) {
        if (fVar == f.f261732n) {
            return this;
        }
        long j16 = fVar.f261734d;
        if (j16 != 0) {
            this.f261725d = j16;
            onChanged();
        }
        long j17 = fVar.f261735e;
        if (j17 != 0) {
            this.f261726e = j17;
            onChanged();
        }
        if (!fVar.getName().isEmpty()) {
            this.f261727f = fVar.f261736f;
            onChanged();
        }
        d8 d8VarD = d();
        d8 d8VarG = fVar.g();
        ((b8) d8VarD.g()).putAll(e8.c(d8VarG.e()));
        int i16 = fVar.f261738h;
        if (i16 != 0) {
            this.f261729h = i16;
            onChanged();
        }
        int i17 = fVar.f261739i;
        if (i17 != 0) {
            this.f261730i = i17;
            onChanged();
        }
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return f.f261732n;
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return g.f261741a;
    }

    @Override // com.google.protobuf.q5
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = g.f261742b;
        j6Var.c(f.class, d.class);
        return j6Var;
    }

    @Override // com.google.protobuf.q5
    public d8 internalGetMapField(int i16) {
        if (i16 == 4) {
            d8 d8Var = this.f261728g;
            return d8Var == null ? new d8(e.f261731a, c8.MAP, Collections.emptyMap()) : d8Var;
        }
        throw new RuntimeException("Invalid map field number: " + i16);
    }

    @Override // com.google.protobuf.q5
    public d8 internalGetMutableMapField(int i16) {
        if (i16 == 4) {
            return d();
        }
        throw new RuntimeException("Invalid map field number: " + i16);
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.p8
    public final boolean isInitialized() {
        return true;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.e, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ com.google.protobuf.a mergeFrom(d0 d0Var, t4 t4Var) throws Throwable {
        e(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a
    /* renamed from: mergeUnknownFields */
    public com.google.protobuf.a m82mergeUnknownFields(wa waVar) {
        return (d) m82mergeUnknownFields(waVar);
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
        return f.f261732n;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.e, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ com.google.protobuf.e mergeFrom(d0 d0Var, t4 t4Var) throws Throwable {
        e(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.j8
    public j8 setUnknownFields(wa waVar) {
        super.setUnknownFields(waVar);
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ j8 mergeFrom(d0 d0Var, t4 t4Var) throws Throwable {
        e(d0Var, t4Var);
        return this;
    }

    public d(r5 r5Var, b bVar) {
        super(r5Var);
        this.f261727f = "";
        f fVar = f.f261732n;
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
    public /* bridge */ /* synthetic */ n8 mergeFrom(d0 d0Var, t4 t4Var) throws Throwable {
        e(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public com.google.protobuf.a mergeFrom(k8 k8Var) {
        if (k8Var instanceof f) {
            f((f) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public j8 mergeFrom(k8 k8Var) {
        if (k8Var instanceof f) {
            f((f) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }
}
