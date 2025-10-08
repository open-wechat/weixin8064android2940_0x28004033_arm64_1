package a93;

/* loaded from: classes5.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final String f1796a;

    /* renamed from: b, reason: collision with root package name */
    public final int f1797b;

    public r(String multiTaskId, int i16) {
        kotlin.jvm.internal.o.g(multiTaskId, "multiTaskId");
        this.f1796a = multiTaskId;
        this.f1797b = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return kotlin.jvm.internal.o.b(this.f1796a, rVar.f1796a) && this.f1797b == rVar.f1797b;
    }

    public int hashCode() {
        return (this.f1796a.hashCode() * 31) + Integer.hashCode(this.f1797b);
    }

    public String toString() {
        return "MultiTaskKey(multiTaskId=" + this.f1796a + ", multiTaskType=" + this.f1797b + ')';
    }
}
