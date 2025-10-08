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
public final class d0 extends q5 implements r8 {

    /* renamed from: d */
    public float f300891d;

    /* renamed from: e */
    public boolean f300892e;

    /* renamed from: f */
    public boolean f300893f;

    /* renamed from: g */
    public int f300894g;

    /* renamed from: h */
    public int f300895h;

    /* renamed from: i */
    public float f300896i;

    /* renamed from: m */
    public float f300897m;

    /* renamed from: n */
    public int f300898n;

    /* renamed from: o */
    public int f300899o;

    /* renamed from: p */
    public boolean f300900p;

    /* renamed from: q */
    public long f300901q;

    public d0(c0 c0Var) {
        super(null);
        this.f300894g = 0;
        this.f300895h = 0;
        e0 e0Var = e0.f300908s;
    }

    @Override // com.google.protobuf.j8
    public j8 addRepeatedField(b4 b4Var, Object obj) {
        addRepeatedField(b4Var, obj);
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public k8 build() {
        e0 e0VarBuildPartial = buildPartial();
        if (e0VarBuildPartial.isInitialized()) {
            return e0VarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) e0VarBuildPartial);
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    /* renamed from: c */
    public e0 buildPartial() {
        e0 e0Var = new e0(this, null);
        e0Var.f300910d = this.f300891d;
        e0Var.f300911e = this.f300892e;
        e0Var.f300912f = this.f300893f;
        e0Var.f300913g = this.f300894g;
        e0Var.f300914h = this.f300895h;
        e0Var.f300915i = this.f300896i;
        e0Var.f300916m = this.f300897m;
        e0Var.f300917n = this.f300898n;
        e0Var.f300918o = this.f300899o;
        e0Var.f300919p = this.f300900p;
        e0Var.f300920q = this.f300901q;
        onBuilt();
        return e0Var;
    }

    public Object clone() {
        return (d0) m97clone();
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public lv4.d0 d(com.google.protobuf.d0 r2, com.google.protobuf.t4 r3) throws java.lang.Throwable {
        /*
            r1 = this;
            com.google.protobuf.e9 r0 = lv4.e0.f300909t     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            lv4.c0 r0 = (lv4.c0) r0     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            java.lang.Object r2 = r0.parsePartialFrom(r2, r3)     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            lv4.e0 r2 = (lv4.e0) r2     // Catch: java.lang.Throwable -> Le com.google.protobuf.y6 -> L10
            r1.e(r2)
            return r1
        Le:
            r2 = move-exception
            goto L1c
        L10:
            r2 = move-exception
            com.google.protobuf.o8 r3 = r2.f27355d     // Catch: java.lang.Throwable -> Le
            lv4.e0 r3 = (lv4.e0) r3     // Catch: java.lang.Throwable -> Le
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
        throw new UnsupportedOperationException("Method not decompiled: lv4.d0.d(com.google.protobuf.d0, com.google.protobuf.t4):lv4.d0");
    }

    public d0 e(e0 e0Var) {
        if (e0Var == e0.f300908s) {
            return this;
        }
        float f16 = e0Var.f300910d;
        if (f16 != 0.0f) {
            this.f300891d = f16;
            onChanged();
        }
        boolean z16 = e0Var.f300911e;
        if (z16) {
            this.f300892e = z16;
            onChanged();
        }
        boolean z17 = e0Var.f300912f;
        if (z17) {
            this.f300893f = z17;
            onChanged();
        }
        int i16 = e0Var.f300913g;
        if (i16 != 0) {
            this.f300894g = i16;
            onChanged();
        }
        int i17 = e0Var.f300914h;
        if (i17 != 0) {
            this.f300895h = i17;
            onChanged();
        }
        float f17 = e0Var.f300915i;
        if (f17 != 0.0f) {
            this.f300896i = f17;
            onChanged();
        }
        float f18 = e0Var.f300916m;
        if (f18 != 0.0f) {
            this.f300897m = f18;
            onChanged();
        }
        int i18 = e0Var.f300917n;
        if (i18 != 0) {
            this.f300898n = i18;
            onChanged();
        }
        int i19 = e0Var.f300918o;
        if (i19 != 0) {
            this.f300899o = i19;
            onChanged();
        }
        boolean z18 = e0Var.f300919p;
        if (z18) {
            this.f300900p = z18;
            onChanged();
        }
        long j16 = e0Var.f300920q;
        if (j16 != 0) {
            this.f300901q = j16;
            onChanged();
        }
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        return e0.f300908s;
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return r0.f301067y;
    }

    @Override // com.google.protobuf.q5
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = r0.f301068z;
        j6Var.c(e0.class, d0.class);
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
        return (d0) m98mergeUnknownFields(waVar);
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
        return e0.f300908s;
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
        e0 e0VarBuildPartial = buildPartial();
        if (e0VarBuildPartial.isInitialized()) {
            return e0VarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) e0VarBuildPartial);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.n8
    public /* bridge */ /* synthetic */ n8 mergeFrom(com.google.protobuf.d0 d0Var, t4 t4Var) throws Throwable {
        d(d0Var, t4Var);
        return this;
    }

    public d0(r5 r5Var, c0 c0Var) {
        super(r5Var);
        this.f300894g = 0;
        this.f300895h = 0;
        e0 e0Var = e0.f300908s;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public com.google.protobuf.a mergeFrom(k8 k8Var) {
        if (k8Var instanceof e0) {
            e((e0) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.j8
    public j8 mergeFrom(k8 k8Var) {
        if (k8Var instanceof e0) {
            e((e0) k8Var);
        } else {
            super.mergeFrom(k8Var);
        }
        return this;
    }
}
