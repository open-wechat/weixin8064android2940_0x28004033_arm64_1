package ae2;

/* loaded from: classes9.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public final String f2684a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2685b;

    /* renamed from: c, reason: collision with root package name */
    public final com.tencent.mm.protobuf.g f2686c;

    public u(String version, int i16, com.tencent.mm.protobuf.g noteContent) {
        kotlin.jvm.internal.o.g(version, "version");
        kotlin.jvm.internal.o.g(noteContent, "noteContent");
        this.f2684a = version;
        this.f2685b = i16;
        this.f2686c = noteContent;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return kotlin.jvm.internal.o.b(this.f2684a, uVar.f2684a) && this.f2685b == uVar.f2685b && kotlin.jvm.internal.o.b(this.f2686c, uVar.f2686c);
    }

    public int hashCode() {
        return (((this.f2684a.hashCode() * 31) + Integer.hashCode(this.f2685b)) * 31) + this.f2686c.hashCode();
    }

    public String toString() {
        return "version " + this.f2684a + " compressType: " + this.f2685b + " noteContent: " + this.f2686c.f181696a.length;
    }
}
