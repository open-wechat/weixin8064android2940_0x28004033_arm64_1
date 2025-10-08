package fh1;

/* loaded from: classes5.dex */
public final class o extends r {

    /* renamed from: a, reason: collision with root package name */
    public final String f229280a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(String message) {
        super(null);
        kotlin.jvm.internal.o.g(message, "message");
        this.f229280a = message;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o) && kotlin.jvm.internal.o.b(this.f229280a, ((o) obj).f229280a);
    }

    public int hashCode() {
        return this.f229280a.hashCode();
    }

    public String toString() {
        return "Error(message=" + this.f229280a + ')';
    }
}
