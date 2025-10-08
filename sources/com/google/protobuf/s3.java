package com.google.protobuf;

/* loaded from: classes14.dex */
public final class s3 {

    /* renamed from: a, reason: collision with root package name */
    public final e4 f27106a;

    /* renamed from: b, reason: collision with root package name */
    public final int f27107b;

    public s3(e4 e4Var, int i16) {
        this.f27106a = e4Var;
        this.f27107b = i16;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof s3)) {
            return false;
        }
        s3 s3Var = (s3) obj;
        return this.f27106a == s3Var.f27106a && this.f27107b == s3Var.f27107b;
    }

    public int hashCode() {
        return (this.f27106a.hashCode() * 65535) + this.f27107b;
    }
}
