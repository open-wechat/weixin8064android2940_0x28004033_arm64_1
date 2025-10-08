package l23;

/* loaded from: classes5.dex */
public final class m0 extends n0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f295343a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(String wxaPath) {
        super(null);
        kotlin.jvm.internal.o.g(wxaPath, "wxaPath");
        this.f295343a = wxaPath;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m0) && kotlin.jvm.internal.o.b(this.f295343a, ((m0) obj).f295343a);
    }

    public int hashCode() {
        return this.f295343a.hashCode();
    }

    public String toString() {
        return "FilePkgFsDescriptor(wxaPath=" + this.f295343a + ')';
    }
}
