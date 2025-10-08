package xo0;

import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final com.tencent.maas.moviecomposing.c f425691a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f425692b;

    public b(com.tencent.maas.moviecomposing.c type, boolean z16) {
        o.g(type, "type");
        this.f425691a = type;
        this.f425692b = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f425691a == bVar.f425691a && this.f425692b == bVar.f425692b;
    }

    public int hashCode() {
        return (this.f425691a.hashCode() * 31) + Boolean.hashCode(this.f425692b);
    }

    public String toString() {
        return "CanvasAspectRatioType(type=" + this.f425691a + ", isOriginal=" + this.f425692b + ')';
    }
}
