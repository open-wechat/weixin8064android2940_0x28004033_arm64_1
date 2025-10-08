package ny2;

import com.google.protobuf.b4;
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

/* loaded from: classes14.dex */
public final class m0 extends q5 implements r8 {

    /* renamed from: d */
    public int f315416d;

    /* renamed from: e */
    public long f315417e;

    /* renamed from: f */
    public double f315418f;

    /* renamed from: g */
    public Object f315419g;

    /* renamed from: h */
    public long f315420h;

    public m0(a aVar) {
        super(null);
        this.f315419g = "";
        n0 n0Var = n0.f315421m;
    }

    @Override // com.google.protobuf.j8
    public j8 addRepeatedField(b4 b4Var, Object obj) {
        addRepeatedField(b4Var, obj);
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    /* renamed from: c */
    public n0 build() {
        n0 n0VarBuildPartial = buildPartial();
        if (n0VarBuildPartial.isInitialized()) {
            return n0VarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) n0VarBuildPartial);
    }

    public Object clone() {
        return (m0) m97clone();
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    /* renamed from: d */
    public n0 buildPartial() {
        int i16;
        n0 n0Var = new n0(this, null);
        int i17 = this.f315416d;
        if ((i17 & 1) != 0) {
            n0Var.f315424e = this.f315417e;
            i16 = 1;
        } else {
            i16 = 0;
        }
        if ((i17 & 2) != 0) {
            n0Var.f315425f = this.f315418f;
            i16 |= 2;
        }
        if ((i17 & 4) != 0) {
            i16 |= 4;
        }
        n0Var.f315426g = this.f315419g;
        if ((i17 & 8) != 0) {
            n0Var.f315427h = this.f315420h;
            i16 |= 8;
        }
        n0Var.f315423d = i16;
        onBuilt();
        return n0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public ny2.m0 e(com.google.protobuf.d0 r2, com.google.protobuf.t4 r3) throws java.lang.Throwable {
        /*
            r1 = this;
            com.google.protobuf.e9 r0 = ny2.n0.f315422n     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            ny2.l0 r0 = (ny2.l0) r0     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            java.lang.Object r2 = r0.parsePartialFrom(r2, r3)     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            ny2.n0 r2 = (ny2.n0) r2     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            r1.f(r2)
            return r1
        Le:
            r2 = move-exception
            goto L1c
        L10:
            r2 = move-exception
            com.google.protobuf.o8 r3 = r2.f27355d     // Catch: java.lang.Throwable -> Le
            ny2.n0 r3 = (ny2.n0) r3     // Catch: java.lang.Throwable -> Le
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
        throw new UnsupportedOperationException("Method not decompiled: ny2.m0.e(com.google.protobuf.d0, com.google.protobuf.t4):ny2.m0");
    }

    public m0 f(n0 n0Var) {
        if (n0Var == n0.f315421m) {
            return this;
        }
        if ((n0Var.f315423d & 1) != 0) {
            long j16 = n0Var.f315424e;
            this.f315416d |= 1;
            this.f315417e = j16;
            onChanged();
        }
        if ((n0Var.f315423d & 2) != 0) {
            double d16 = n0Var.f315425f;
            this.f315416d |= 2;
            this.f315418f = d16;
            onChanged();
        }
        if ((n0Var.f315423d & 4) != 0) {
            this.f315416d |= 4;
            this.f315419g = n0Var.f315426g;
            onChanged();
        }
        if ((n0Var.f315423d & 8) != 0) {
            long j17 = n0Var.f315427h;
            this.f315416d |= 8;
            this.f315420h = j17;
            onChanged();
        }
        onChanged();
        return this;
    }

    public m0 g(String str) {
        str.getClass();
        this.f315416d |= 4;
        this.f315419g = str;
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return n0.f315421m;
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return o0.f315436e;
    }

    @Override // com.google.protobuf.q5
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = o0.f315437f;
        j6Var.c(n0.class, m0.class);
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
        return (m0) m98mergeUnknownFields(waVar);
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
        return n0.f315421m;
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

    public m0(r5 r5Var, a aVar) {
        super(r5Var);
        this.f315419g = "";
        n0 n0Var = n0.f315421m;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ n8 mergeFrom(com.google.protobuf.d0 d0Var, t4 t4Var) throws Throwable {
        e(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public com.google.protobuf.a mergeFrom(k8 k8Var) {
        if (k8Var instanceof n0) {
            f((n0) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public j8 mergeFrom(k8 k8Var) {
        if (k8Var instanceof n0) {
            f((n0) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }
}
