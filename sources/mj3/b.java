package mj3;

import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes5.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public String f305618a;

    /* renamed from: b, reason: collision with root package name */
    public long f305619b;

    public b(String path, long j16, int i16, i iVar) {
        path = (i16 & 1) != 0 ? "" : path;
        j16 = (i16 & 2) != 0 ? 0L : j16;
        o.g(path, "path");
        this.f305618a = path;
        this.f305619b = j16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return o.b(this.f305618a, bVar.f305618a) && this.f305619b == bVar.f305619b;
    }

    public int hashCode() {
        return (this.f305618a.hashCode() * 31) + Long.hashCode(this.f305619b);
    }

    public String toString() {
        return "TTSInfo(path=" + this.f305618a + ", durationMs=" + this.f305619b + ')';
    }
}
