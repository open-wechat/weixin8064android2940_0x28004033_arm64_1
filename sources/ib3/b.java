package ib3;

import kotlin.jvm.internal.o;

/* loaded from: classes5.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final cc4.a f269190a;

    /* renamed from: b, reason: collision with root package name */
    public final long f269191b;

    public b(cc4.a track, long j16) {
        o.g(track, "track");
        this.f269190a = track;
        this.f269191b = j16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return o.b(this.f269190a, bVar.f269190a) && this.f269191b == bVar.f269191b;
    }

    public int hashCode() {
        return (this.f269190a.hashCode() * 31) + Long.hashCode(this.f269191b);
    }

    public String toString() {
        return "Key(track=" + this.f269190a + ", time=" + this.f269191b + ')';
    }
}
