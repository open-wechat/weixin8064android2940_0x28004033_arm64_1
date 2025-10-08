package f3;

import kotlin.jvm.internal.o;

/* loaded from: classes5.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final Object f225743a;

    /* renamed from: b, reason: collision with root package name */
    public final int f225744b;

    /* renamed from: c, reason: collision with root package name */
    public final int f225745c;

    public c(Object span, int i16, int i17) {
        o.g(span, "span");
        this.f225743a = span;
        this.f225744b = i16;
        this.f225745c = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return o.b(this.f225743a, cVar.f225743a) && this.f225744b == cVar.f225744b && this.f225745c == cVar.f225745c;
    }

    public int hashCode() {
        return (((this.f225743a.hashCode() * 31) + Integer.hashCode(this.f225744b)) * 31) + Integer.hashCode(this.f225745c);
    }

    public String toString() {
        return "SpanRange(span=" + this.f225743a + ", start=" + this.f225744b + ", end=" + this.f225745c + ')';
    }
}
