package u75;

/* loaded from: classes5.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public int f370852a;

    public b(int i16, int i17, kotlin.jvm.internal.i iVar) {
        this.f370852a = (i17 & 1) != 0 ? 0 : i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.f370852a == ((b) obj).f370852a;
    }

    public int hashCode() {
        return Integer.hashCode(this.f370852a);
    }

    public String toString() {
        return "CodecErrorInfo(errorNum=" + this.f370852a + ')';
    }
}
