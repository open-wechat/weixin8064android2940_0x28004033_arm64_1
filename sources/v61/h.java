package v61;

/* loaded from: classes5.dex */
public final class h extends j {

    /* renamed from: a, reason: collision with root package name */
    public final String f379238a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(String str, int i16, kotlin.jvm.internal.i iVar) {
        super(null);
        str = (i16 & 1) != 0 ? null : str;
        this.f379238a = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && kotlin.jvm.internal.o.b(this.f379238a, ((h) obj).f379238a);
    }

    public int hashCode() {
        String str = this.f379238a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return "Failed(errMsg=" + this.f379238a + ')';
    }
}
