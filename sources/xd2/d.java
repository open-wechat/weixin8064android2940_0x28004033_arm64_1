package xd2;

import wq4.hp1;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final hp1 f422645a;

    /* renamed from: b, reason: collision with root package name */
    public final int f422646b;

    public d(hp1 info, int i16) {
        kotlin.jvm.internal.o.g(info, "info");
        this.f422645a = info;
        this.f422646b = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return kotlin.jvm.internal.o.b(this.f422645a, dVar.f422645a) && this.f422646b == dVar.f422646b;
    }

    public int hashCode() {
        return (this.f422645a.hashCode() * 31) + Integer.hashCode(this.f422646b);
    }

    public String toString() {
        return "CgiCover(info=" + this.f422645a + ", updateTime=" + this.f422646b + ')';
    }
}
