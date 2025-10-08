package com.google.protobuf;

/* loaded from: classes14.dex */
public final class g4 extends e4 {

    /* renamed from: d */
    public final int f26743d;

    /* renamed from: e */
    public final t2 f26744e;

    /* renamed from: f */
    public final String f26745f;

    /* renamed from: g */
    public final d4 f26746g;

    /* renamed from: h */
    public final r3 f26747h;

    /* renamed from: i */
    public int f26748i;

    /* renamed from: m */
    public b4[] f26749m;

    public g4(t2 t2Var, d4 d4Var, r3 r3Var, int i16, q3 q3Var) {
        super(null);
        this.f26744e = t2Var;
        this.f26745f = i4.a(d4Var, r3Var, t2Var.getName());
        this.f26746g = d4Var;
        this.f26743d = i16;
        this.f26747h = r3Var;
        this.f26748i = 0;
    }

    @Override // com.google.protobuf.e4
    public String getName() {
        return this.f26744e.getName();
    }

    @Override // com.google.protobuf.e4
    public d4 h() {
        return this.f26746g;
    }

    @Override // com.google.protobuf.e4
    public String i() {
        return this.f26745f;
    }

    @Override // com.google.protobuf.e4
    public k8 j() {
        return this.f26744e;
    }
}
