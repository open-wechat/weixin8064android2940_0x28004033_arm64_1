package b95;

/* loaded from: classes5.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public int f13545a;

    public b(int i16, int i17, kotlin.jvm.internal.i iVar) {
        this.f13545a = (i17 & 1) != 0 ? 0 : i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.f13545a == ((b) obj).f13545a;
    }

    public int hashCode() {
        return Integer.hashCode(this.f13545a);
    }

    public String toString() {
        return "CodecErrorInfo(errorNum=" + this.f13545a + ')';
    }
}
