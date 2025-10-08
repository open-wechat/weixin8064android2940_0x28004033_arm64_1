package com.google.protobuf;

/* loaded from: classes10.dex */
public final class s4 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f27108a;

    /* renamed from: b, reason: collision with root package name */
    public final int f27109b;

    public s4(Object obj, int i16) {
        this.f27108a = obj;
        this.f27109b = i16;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof s4)) {
            return false;
        }
        s4 s4Var = (s4) obj;
        return this.f27108a == s4Var.f27108a && this.f27109b == s4Var.f27109b;
    }

    public int hashCode() {
        return (System.identityHashCode(this.f27108a) * 65535) + this.f27109b;
    }
}
