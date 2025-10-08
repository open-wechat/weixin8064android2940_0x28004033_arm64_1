package j11;

/* loaded from: classes3.dex */
public final class s0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f275943a;

    /* renamed from: b, reason: collision with root package name */
    public final int f275944b;

    public s0(String snapshotPath, int i16) {
        kotlin.jvm.internal.o.g(snapshotPath, "snapshotPath");
        this.f275943a = snapshotPath;
        this.f275944b = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s0)) {
            return false;
        }
        s0 s0Var = (s0) obj;
        return kotlin.jvm.internal.o.b(this.f275943a, s0Var.f275943a) && this.f275944b == s0Var.f275944b;
    }

    public int hashCode() {
        return (this.f275943a.hashCode() * 31) + Integer.hashCode(this.f275944b);
    }

    public String toString() {
        return "NodeOnlySnapshotInfo(snapshotPath='" + this.f275943a + "', mainContextSnapshotIndex=" + this.f275944b + ')';
    }
}
