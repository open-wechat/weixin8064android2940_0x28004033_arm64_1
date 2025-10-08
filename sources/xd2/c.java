package xd2;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f422637a;

    /* renamed from: b, reason: collision with root package name */
    public final String f422638b;

    /* renamed from: c, reason: collision with root package name */
    public final long f422639c;

    public c(String sessionId, String vrRoomId, long j16) {
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        kotlin.jvm.internal.o.g(vrRoomId, "vrRoomId");
        this.f422637a = sessionId;
        this.f422638b = vrRoomId;
        this.f422639c = j16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return kotlin.jvm.internal.o.b(this.f422637a, cVar.f422637a) && kotlin.jvm.internal.o.b(this.f422638b, cVar.f422638b) && this.f422639c == cVar.f422639c;
    }

    public int hashCode() {
        return (((this.f422637a.hashCode() * 31) + this.f422638b.hashCode()) * 31) + Long.hashCode(this.f422639c);
    }

    public String toString() {
        return "AnchorMicPkData(sessionId=" + this.f422637a + ", vrRoomId=" + this.f422638b + ", vrRoomIdVersion=" + this.f422639c + ')';
    }
}
