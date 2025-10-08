package h82;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f259809a;

    public a(String str) {
        this.f259809a = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && kotlin.jvm.internal.o.b(this.f259809a, ((a) obj).f259809a);
    }

    public int hashCode() {
        String str = this.f259809a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return "AnchorFileStatus(d_lua=" + this.f259809a + ')';
    }
}
