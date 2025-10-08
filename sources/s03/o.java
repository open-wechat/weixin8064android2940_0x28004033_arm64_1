package s03;

/* loaded from: classes.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f351352a;

    /* renamed from: b, reason: collision with root package name */
    public final String f351353b;

    public o(boolean z16, String missingFile) {
        kotlin.jvm.internal.o.g(missingFile, "missingFile");
        this.f351352a = z16;
        this.f351353b = missingFile;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f351352a == oVar.f351352a && kotlin.jvm.internal.o.b(this.f351353b, oVar.f351353b);
    }

    public int hashCode() {
        return (Boolean.hashCode(this.f351352a) * 31) + this.f351353b.hashCode();
    }

    public String toString() {
        return "LiteAppFileIntegrityResult(result=" + this.f351352a + ", missingFile=" + this.f351353b + ')';
    }
}
