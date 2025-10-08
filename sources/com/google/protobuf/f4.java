package com.google.protobuf;

/* loaded from: classes14.dex */
public final class f4 extends e4 {

    /* renamed from: d */
    public final m2 f26690d;

    /* renamed from: e */
    public final String f26691e;

    /* renamed from: f */
    public final d4 f26692f;

    public f4(m2 m2Var, d4 d4Var, h4 h4Var, int i16, q3 q3Var) {
        super(null);
        this.f26690d = m2Var;
        this.f26692f = d4Var;
        String str = h4Var.f26777e;
        String name = m2Var.getName();
        StringBuilder sb6 = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(name).length());
        sb6.append(str);
        sb6.append('.');
        sb6.append(name);
        this.f26691e = sb6.toString();
        d4Var.f26626m.b(this);
    }

    @Override // com.google.protobuf.e4
    public String getName() {
        return this.f26690d.getName();
    }

    @Override // com.google.protobuf.e4
    public d4 h() {
        return this.f26692f;
    }

    @Override // com.google.protobuf.e4
    public String i() {
        return this.f26691e;
    }

    @Override // com.google.protobuf.e4
    public k8 j() {
        return this.f26690d;
    }
}
