package he2;

/* loaded from: classes3.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public int f260788a;

    public e(int i16, int i17, kotlin.jvm.internal.i iVar) {
        this.f260788a = (i17 & 1) != 0 ? -1 : i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && this.f260788a == ((e) obj).f260788a;
    }

    public int hashCode() {
        return Integer.hashCode(this.f260788a);
    }

    public String toString() {
        return "Extra(level=" + this.f260788a + ')';
    }
}
