package lv4;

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
public final class t0 extends q5 implements r8 {

    /* renamed from: d */
    public Object f301079d;

    /* renamed from: e */
    public Object f301080e;

    /* renamed from: f */
    public long f301081f;

    /* renamed from: g */
    public boolean f301082g;

    public t0(r5 r5Var, s0 s0Var) {
        super(r5Var);
        this.f301079d = "";
        this.f301080e = "";
        u0 u0Var = u0.f301090i;
    }

    @Override // com.google.protobuf.j8
    public j8 addRepeatedField(b4 b4Var, Object obj) {
        addRepeatedField(b4Var, obj);
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public k8 build() {
        u0 u0VarBuildPartial = buildPartial();
        if (u0VarBuildPartial.isInitialized()) {
            return u0VarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) u0VarBuildPartial);
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    /* renamed from: c */
    public u0 buildPartial() {
        u0 u0Var = new u0(this, null);
        u0Var.f301092d = this.f301079d;
        u0Var.f301093e = this.f301080e;
        u0Var.f301094f = this.f301081f;
        u0Var.f301095g = this.f301082g;
        onBuilt();
        return u0Var;
    }

    public Object clone() {
        return (t0) m97clone();
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public lv4.t0 d(com.google.protobuf.d0 r2, com.google.protobuf.t4 r3) throws java.lang.Throwable {
        /*
            r1 = this;
            com.google.protobuf.e9 r0 = lv4.u0.f301091m     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            lv4.s0 r0 = (lv4.s0) r0     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            java.lang.Object r2 = r0.parsePartialFrom(r2, r3)     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            lv4.u0 r2 = (lv4.u0) r2     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            r1.e(r2)
            return r1
        Le:
            r2 = move-exception
            goto L1c
        L10:
            r2 = move-exception
            com.google.protobuf.o8 r3 = r2.f27355d     // Catch: java.lang.Throwable -> Le
            lv4.u0 r3 = (lv4.u0) r3     // Catch: java.lang.Throwable -> Le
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
        throw new UnsupportedOperationException("Method not decompiled: lv4.t0.d(com.google.protobuf.d0, com.google.protobuf.t4):lv4.t0");
    }

    public t0 e(u0 u0Var) {
        if (u0Var == u0.f301090i) {
            return this;
        }
        if (!u0Var.h().isEmpty()) {
            this.f301079d = u0Var.f301092d;
            onChanged();
        }
        if (!u0Var.g().isEmpty()) {
            this.f301080e = u0Var.f301093e;
            onChanged();
        }
        long j16 = u0Var.f301094f;
        if (j16 != 0) {
            this.f301081f = j16;
            onChanged();
        }
        boolean z16 = u0Var.f301095g;
        if (z16) {
            this.f301082g = z16;
            onChanged();
        }
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return u0.f301090i;
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return r0.f301061s;
    }

    @Override // com.google.protobuf.q5
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = r0.f301062t;
        j6Var.c(u0.class, t0.class);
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
        return (t0) m98mergeUnknownFields(waVar);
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
        return u0.f301090i;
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
        u0 u0VarBuildPartial = buildPartial();
        if (u0VarBuildPartial.isInitialized()) {
            return u0VarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) u0VarBuildPartial);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ n8 mergeFrom(com.google.protobuf.d0 d0Var, t4 t4Var) throws Throwable {
        d(d0Var, t4Var);
        return this;
    }

    public t0(s0 s0Var) {
        super(null);
        this.f301079d = "";
        this.f301080e = "";
        u0 u0Var = u0.f301090i;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public com.google.protobuf.a mergeFrom(k8 k8Var) {
        if (k8Var instanceof u0) {
            e((u0) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public j8 mergeFrom(k8 k8Var) {
        if (k8Var instanceof u0) {
            e((u0) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }
}
