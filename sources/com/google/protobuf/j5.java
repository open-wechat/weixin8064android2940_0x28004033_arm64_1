package com.google.protobuf;

/* loaded from: classes14.dex */
public final class j5 implements a5 {

    /* renamed from: d, reason: collision with root package name */
    public final q6 f26851d;

    /* renamed from: e, reason: collision with root package name */
    public final int f26852e;

    /* renamed from: f, reason: collision with root package name */
    public final ub f26853f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f26854g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f26855h;

    public j5(q6 q6Var, int i16, ub ubVar, boolean z16, boolean z17) {
        this.f26851d = q6Var;
        this.f26852e = i16;
        this.f26853f = ubVar;
        this.f26854g = z16;
        this.f26855h = z17;
    }

    @Override // com.google.protobuf.a5
    public boolean J1() {
        return this.f26855h;
    }

    @Override // com.google.protobuf.a5
    public ub K() {
        return this.f26853f;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        return this.f26852e - ((j5) obj).f26852e;
    }

    @Override // com.google.protobuf.a5
    public n8 f(n8 n8Var, o8 o8Var) {
        return ((h5) n8Var).mergeFrom((n5) o8Var);
    }

    @Override // com.google.protobuf.a5
    public int getNumber() {
        return this.f26852e;
    }

    @Override // com.google.protobuf.a5
    public boolean l1() {
        return this.f26854g;
    }

    @Override // com.google.protobuf.a5
    public vb s0() {
        return this.f26853f.f27213d;
    }
}
