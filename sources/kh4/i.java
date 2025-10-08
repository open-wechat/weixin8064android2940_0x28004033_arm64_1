package kh4;

/* loaded from: classes3.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final String f289527a;

    /* renamed from: b, reason: collision with root package name */
    public final long f289528b;

    public i(String appId, long j16) {
        kotlin.jvm.internal.o.g(appId, "appId");
        this.f289527a = appId;
        this.f289528b = j16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return kotlin.jvm.internal.o.b(this.f289527a, iVar.f289527a) && this.f289528b == iVar.f289528b;
    }

    public int hashCode() {
        return (this.f289527a.hashCode() * 31) + Long.hashCode(this.f289528b);
    }

    public String toString() {
        return "ClientInfo(appId=" + this.f289527a + ", idKey=" + this.f289528b + ')';
    }
}
