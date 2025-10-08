package pk4;

/* loaded from: classes5.dex */
public final class e extends g {

    /* renamed from: a, reason: collision with root package name */
    public final String f328011a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(String str, int i16, kotlin.jvm.internal.i iVar) {
        super(null);
        str = (i16 & 1) != 0 ? null : str;
        this.f328011a = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && kotlin.jvm.internal.o.b(this.f328011a, ((e) obj).f328011a);
    }

    public int hashCode() {
        String str = this.f328011a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return "Failed(errMsg=" + this.f328011a + ')';
    }
}
