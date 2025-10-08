package jt;

/* loaded from: classes5.dex */
public final class q0 {

    /* renamed from: a, reason: collision with root package name */
    public final f4.a f284101a;

    /* renamed from: b, reason: collision with root package name */
    public final int f284102b;

    public q0(f4.a aVar, int i16) {
        this.f284101a = aVar;
        this.f284102b = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q0)) {
            return false;
        }
        q0 q0Var = (q0) obj;
        return kotlin.jvm.internal.o.b(this.f284101a, q0Var.f284101a) && this.f284102b == q0Var.f284102b;
    }

    public int hashCode() {
        f4.a aVar = this.f284101a;
        return ((aVar == null ? 0 : aVar.hashCode()) * 31) + Integer.hashCode(this.f284102b);
    }

    public String toString() {
        return "AudioRouteConsumer(consumer=" + this.f284101a + ", usage=" + this.f284102b + ')';
    }
}
