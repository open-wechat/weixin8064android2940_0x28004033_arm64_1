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
public final class p0 extends q5 implements r8 {

    /* renamed from: d, reason: collision with root package name */
    public Object f301031d;

    /* renamed from: e, reason: collision with root package name */
    public long f301032e;

    /* renamed from: f, reason: collision with root package name */
    public long f301033f;

    public p0(r5 r5Var, o0 o0Var) {
        super(r5Var);
        this.f301031d = "";
        q0 q0Var = q0.f301034h;
    }

    @Override // com.google.protobuf.j8
    public j8 addRepeatedField(b4 b4Var, Object obj) {
        addRepeatedField(b4Var, obj);
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public k8 build() {
        q0 q0VarBuildPartial = buildPartial();
        if (q0VarBuildPartial.isInitialized()) {
            return q0VarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) q0VarBuildPartial);
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public q0 buildPartial() {
        q0 q0Var = new q0(this, null);
        q0Var.f301036d = this.f301031d;
        q0Var.f301037e = this.f301032e;
        q0Var.f301038f = this.f301033f;
        onBuilt();
        return q0Var;
    }

    public Object clone() {
        return (p0) m81clone();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public lv4.p0 d(com.google.protobuf.d0 r2, com.google.protobuf.t4 r3) throws java.lang.Throwable {
        /*
            r1 = this;
            com.google.protobuf.e9 r0 = lv4.q0.f301035i     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            lv4.o0 r0 = (lv4.o0) r0     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            java.lang.Object r2 = r0.parsePartialFrom(r2, r3)     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            lv4.q0 r2 = (lv4.q0) r2     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            r1.e(r2)
            return r1
        Le:
            r2 = move-exception
            goto L1c
        L10:
            r2 = move-exception
            com.google.protobuf.o8 r3 = r2.f27355d     // Catch: java.lang.Throwable -> Le
            lv4.q0 r3 = (lv4.q0) r3     // Catch: java.lang.Throwable -> Le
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
        throw new UnsupportedOperationException("Method not decompiled: lv4.p0.d(com.google.protobuf.d0, com.google.protobuf.t4):lv4.p0");
    }

    public p0 e(q0 q0Var) {
        if (q0Var == q0.f301034h) {
            return this;
        }
        if (!q0Var.g().isEmpty()) {
            this.f301031d = q0Var.f301036d;
            onChanged();
        }
        long j16 = q0Var.f301037e;
        if (j16 != 0) {
            this.f301032e = j16;
            onChanged();
        }
        long j17 = q0Var.f301038f;
        if (j17 != 0) {
            this.f301033f = j17;
            onChanged();
        }
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return q0.f301034h;
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return r0.f301047e;
    }

    @Override // com.google.protobuf.q5
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = r0.f301048f;
        j6Var.c(q0.class, p0.class);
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
    public com.google.protobuf.a m82mergeUnknownFields(wa waVar) {
        return (p0) m82mergeUnknownFields(waVar);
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
        return q0.f301034h;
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

    public p0(o0 o0Var) {
        super(null);
        this.f301031d = "";
        q0 q0Var = q0.f301034h;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public o8 build() {
        q0 q0VarBuildPartial = buildPartial();
        if (q0VarBuildPartial.isInitialized()) {
            return q0VarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) q0VarBuildPartial);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ n8 mergeFrom(com.google.protobuf.d0 d0Var, t4 t4Var) throws Throwable {
        d(d0Var, t4Var);
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public com.google.protobuf.a mergeFrom(k8 k8Var) {
        if (k8Var instanceof q0) {
            e((q0) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public j8 mergeFrom(k8 k8Var) {
        if (k8Var instanceof q0) {
            e((q0) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }
}
