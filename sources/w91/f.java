package w91;

/* loaded from: classes5.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final String f389871a;

    /* renamed from: b, reason: collision with root package name */
    public final String f389872b;

    /* renamed from: c, reason: collision with root package name */
    public final bk0.j f389873c;

    public f(String frameSetName, String frameSetRootPath, bk0.j coverViewNormalData) {
        kotlin.jvm.internal.o.g(frameSetName, "frameSetName");
        kotlin.jvm.internal.o.g(frameSetRootPath, "frameSetRootPath");
        kotlin.jvm.internal.o.g(coverViewNormalData, "coverViewNormalData");
        this.f389871a = frameSetName;
        this.f389872b = frameSetRootPath;
        this.f389873c = coverViewNormalData;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return kotlin.jvm.internal.o.b(this.f389871a, fVar.f389871a) && kotlin.jvm.internal.o.b(this.f389872b, fVar.f389872b) && kotlin.jvm.internal.o.b(this.f389873c, fVar.f389873c);
    }

    public int hashCode() {
        return (((this.f389871a.hashCode() * 31) + this.f389872b.hashCode()) * 31) + this.f389873c.hashCode();
    }

    public String toString() {
        return "CoverViewExtendedFrameSetData(frameSetName=" + this.f389871a + ", frameSetRootPath=" + this.f389872b + ", coverViewNormalData=" + this.f389873c + ')';
    }
}
