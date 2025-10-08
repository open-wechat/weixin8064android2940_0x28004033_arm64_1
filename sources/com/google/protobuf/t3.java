package com.google.protobuf;

/* loaded from: classes14.dex */
public final class t3 extends e4 {

    /* renamed from: d, reason: collision with root package name */
    public final String f27156d;

    /* renamed from: e, reason: collision with root package name */
    public final String f27157e;

    /* renamed from: f, reason: collision with root package name */
    public final d4 f27158f;

    public t3(String str, String str2, d4 d4Var) {
        super(null);
        this.f27158f = d4Var;
        this.f27157e = str2;
        this.f27156d = str;
    }

    @Override // com.google.protobuf.e4
    public String getName() {
        return this.f27156d;
    }

    @Override // com.google.protobuf.e4
    public d4 h() {
        return this.f27158f;
    }

    @Override // com.google.protobuf.e4
    public String i() {
        return this.f27157e;
    }

    @Override // com.google.protobuf.e4
    public k8 j() {
        return this.f27158f.f26620d;
    }
}
