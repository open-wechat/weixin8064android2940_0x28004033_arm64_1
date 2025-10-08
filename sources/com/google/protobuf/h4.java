package com.google.protobuf;

/* loaded from: classes14.dex */
public final class h4 extends e4 {

    /* renamed from: d, reason: collision with root package name */
    public final z2 f26776d;

    /* renamed from: e, reason: collision with root package name */
    public final String f26777e;

    /* renamed from: f, reason: collision with root package name */
    public final d4 f26778f;

    /* renamed from: g, reason: collision with root package name */
    public final f4[] f26779g;

    public h4(z2 z2Var, d4 d4Var, int i16, q3 q3Var) {
        super(null);
        this.f26776d = z2Var;
        this.f26777e = i4.a(d4Var, null, z2Var.getName());
        this.f26778f = d4Var;
        this.f26779g = new f4[z2Var.f27389f.size()];
        for (int i17 = 0; i17 < z2Var.f27389f.size(); i17++) {
            this.f26779g[i17] = new f4((m2) z2Var.f27389f.get(i17), d4Var, this, i17, null);
        }
        d4Var.f26626m.b(this);
    }

    @Override // com.google.protobuf.e4
    public String getName() {
        return this.f26776d.getName();
    }

    @Override // com.google.protobuf.e4
    public d4 h() {
        return this.f26778f;
    }

    @Override // com.google.protobuf.e4
    public String i() {
        return this.f26777e;
    }

    @Override // com.google.protobuf.e4
    public k8 j() {
        return this.f26776d;
    }
}
