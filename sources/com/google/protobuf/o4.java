package com.google.protobuf;

/* loaded from: classes14.dex */
public final class o4 {

    /* renamed from: a, reason: collision with root package name */
    public final r3 f26979a;

    /* renamed from: b, reason: collision with root package name */
    public final int f26980b;

    public o4(r3 r3Var, int i16) {
        this.f26979a = r3Var;
        this.f26980b = i16;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof o4)) {
            return false;
        }
        o4 o4Var = (o4) obj;
        return this.f26979a == o4Var.f26979a && this.f26980b == o4Var.f26980b;
    }

    public int hashCode() {
        return (this.f26979a.hashCode() * 65535) + this.f26980b;
    }
}
