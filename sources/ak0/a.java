package ak0;

import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f4076a;

    public a(String apiName) {
        o.g(apiName, "apiName");
        this.f4076a = apiName;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && o.b(this.f4076a, ((a) obj).f4076a);
    }

    public int hashCode() {
        return this.f4076a.hashCode();
    }

    public String toString() {
        return "FlutterCoverViewAttribute(apiName=" + this.f4076a + ')';
    }
}
