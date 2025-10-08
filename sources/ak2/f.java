package ak2;

/* loaded from: classes3.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final int f4096a;

    public f(int i16) {
        this.f4096a = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && this.f4096a == ((f) obj).f4096a;
    }

    public int hashCode() {
        return Integer.hashCode(this.f4096a);
    }

    public String toString() {
        return "LiveMsgOffsetProcessConfig,scene:" + this.f4096a;
    }
}
