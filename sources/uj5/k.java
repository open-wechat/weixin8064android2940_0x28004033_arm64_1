package uj5;

/* loaded from: classes10.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final Object f373486a;

    /* renamed from: b, reason: collision with root package name */
    public final int f373487b;

    public k(Object obj, int i16) {
        this.f373486a = obj;
        this.f373487b = i16;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f373486a == kVar.f373486a && this.f373487b == kVar.f373487b;
    }

    public int hashCode() {
        return (System.identityHashCode(this.f373486a) * 65535) + this.f373487b;
    }
}
